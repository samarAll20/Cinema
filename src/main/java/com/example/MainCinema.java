package com.example.cinema;

import javax.xml.XMLConstants;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.stream.StreamSource;
import javax.xml.validation.*;
import javax.xml.xpath.*;
import org.w3c.dom.Document;
import org.w3c.dom.NodeList;
import java.io.File;

public class MainCinema {

    public static void main(String[] args) {
        try {
            String xmlPath = "src/main/resources/cinema.xml";
            String xsdPath = "src/main/resources/cinema.xsd";

            // 1️⃣ Validation XML/XSD
            System.out.println("=== Validation ===");
            if (validateXMLSchema(xsdPath, xmlPath)) {
                System.out.println("✅ XML valide !");
            } else {
                System.out.println("❌ XML invalide.");
                return;
            }

            // 2️⃣ Charger document XML pour XPath
            DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
            dbf.setNamespaceAware(true);
            DocumentBuilder db = dbf.newDocumentBuilder();
            Document doc = db.parse(new File(xmlPath));

            XPathFactory xpf = XPathFactory.newInstance();
            XPath xpath = xpf.newXPath();

            // 🔹 Requête 1 : Titres des films
            System.out.println("\n--- Titres des films ---");
            NodeList titres = (NodeList) xpath.compile("/cinema/film/titre/text()")
                    .evaluate(doc, XPathConstants.NODESET);
            for (int i = 0; i < titres.getLength(); i++) {
                System.out.println("- " + titres.item(i).getNodeValue());
            }

            // 🔹 Requête 2 : Producteurs et films
            System.out.println("\n--- Producteurs et films ---");
            NodeList producteurs = (NodeList) xpath.compile("/cinema/producteur/nom/text()")
                    .evaluate(doc, XPathConstants.NODESET);
            NodeList filmsProd = (NodeList) xpath.compile("/cinema/producteur/film/text()")
                    .evaluate(doc, XPathConstants.NODESET);

            for (int i = 0; i < producteurs.getLength(); i++) {
                System.out.println(producteurs.item(i).getNodeValue()
                        + " produit film id = " + filmsProd.item(i).getNodeValue());
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Méthode de validation XML/XSD
    public static boolean validateXMLSchema(String xsdPath, String xmlPath) {
        try {
            SchemaFactory factory = SchemaFactory.newInstance(XMLConstants.W3C_XML_SCHEMA_NS_URI);
            Schema schema = factory.newSchema(new File(xsdPath));
            Validator validator = schema.newValidator();
            validator.validate(new StreamSource(new File(xmlPath)));
        } catch (Exception e) {
            System.out.println("Erreur validation : " + e.getMessage());
            return false;
        }
        return true;
    }
}
