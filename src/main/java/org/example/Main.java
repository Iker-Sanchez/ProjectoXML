package org.example;

import java.io.File;
import java.io.IOException;
import java.util.Scanner;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.SAXException;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n**** MENÚ ****");
            System.out.println("1. Leer XML");
            System.out.println("2. Crear XML");
            System.out.println("3. Salir del programa");
            System.out.print("Seleccione una opción: ");
            opcion = sc.nextInt();
            sc.nextLine(); // limpiar buffer

            switch (opcion) {
                case 1:
                    leerXML("seguridad_social.xml");
                    break;
                case 2:
                    crearXML("seguridad_social.xml");
                    break;
                case 3:
                    System.out.println("Saliendo del programa...");
                    break;
                default:
                    System.out.println("Opción no válida.");
            }

        } while (opcion != 3);

        sc.close();
    }

    // Método para leer un fichero XML usando DOM
    public static void leerXML(String ruta) {
        try {
            File archivo = new File(ruta);
            if (!archivo.exists()) {
                System.out.println("El archivo no existe. Crea uno primero con la opción 2.");
                return;
            }

            DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();
            DocumentBuilder dBuilder = dbFactory.newDocumentBuilder();
            Document doc = dBuilder.parse(archivo);

            doc.getDocumentElement().normalize();
            System.out.println("Elemento raíz: " + doc.getDocumentElement().getNodeName());

            NodeList listaAfiliados = doc.getElementsByTagName("afiliado");

            for (int i = 0; i < listaAfiliados.getLength(); i++) {
                Node nodo = listaAfiliados.item(i);

                if (nodo.getNodeType() == Node.ELEMENT_NODE) {
                    Element elemento = (Element) nodo;
                    System.out.println("\nAfiliado " + (i + 1) + ":");
                    System.out.println("Nombre: " + elemento.getElementsByTagName("nombre").item(0).getTextContent());
                    System.out.println("DNI: " + elemento.getElementsByTagName("dni").item(0).getTextContent());
                    System.out.println("Cotización: " + elemento.getElementsByTagName("cotizacion").item(0).getTextContent());
                }
            }

        } catch (ParserConfigurationException | SAXException | IOException e) {
            System.out.println("Error al leer el XML: " + e.getMessage());
        }
    }

    // Método para crear un XML nuevo con datos de ejemplo
    public static void crearXML(String ruta) {
        try {
            DocumentBuilderFactory docFactory = DocumentBuilderFactory.newInstance();
            DocumentBuilder docBuilder = docFactory.newDocumentBuilder();

            // Crear el documento XML en memoria
            Document doc = docBuilder.newDocument();

            // Nodo raíz
            Element rootElement = doc.createElement("seguridad_social");
            doc.appendChild(rootElement);

            // Crear afiliado 1
            Element afiliado1 = doc.createElement("afiliado");
            rootElement.appendChild(afiliado1);

            Element nombre1 = doc.createElement("nombre");
            nombre1.appendChild(doc.createTextNode("Ana García"));
            afiliado1.appendChild(nombre1);

            Element dni1 = doc.createElement("dni");
            dni1.appendChild(doc.createTextNode("12345678A"));
            afiliado1.appendChild(dni1);

            Element cot1 = doc.createElement("cotizacion");
            cot1.appendChild(doc.createTextNode("1200"));
            afiliado1.appendChild(cot1);

            // Crear afiliado 2
            Element afiliado2 = doc.createElement("afiliado");
            rootElement.appendChild(afiliado2);

            Element nombre2 = doc.createElement("nombre");
            nombre2.appendChild(doc.createTextNode("Luis Pérez"));
            afiliado2.appendChild(nombre2);

            Element dni2 = doc.createElement("dni");
            dni2.appendChild(doc.createTextNode("87654321B"));
            afiliado2.appendChild(dni2);

            Element cot2 = doc.createElement("cotizacion");
            cot2.appendChild(doc.createTextNode("1500"));
            afiliado2.appendChild(cot2);

            // Guardar el XML en un archivo
            TransformerFactory transformerFactory = TransformerFactory.newInstance();
            Transformer transformer = transformerFactory.newTransformer();
            transformer.setOutputProperty(OutputKeys.INDENT, "yes");

            DOMSource source = new DOMSource(doc);
            StreamResult result = new StreamResult(new File(ruta));

            transformer.transform(source, result);

            System.out.println("Archivo XML creado correctamente en: " + ruta);

        } catch (ParserConfigurationException | TransformerException e) {
            System.out.println("Error al crear el XML: " + e.getMessage());
        }
    }
}
