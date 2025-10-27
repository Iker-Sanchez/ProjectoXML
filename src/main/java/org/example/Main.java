package org.example;// Importamos las librerías necesarias para trabajar con XML y entrada/salida de datos
import java.io.File;
import java.io.IOException;
import java.util.Scanner;

// Librerías para crear y leer documentos XML con DOM
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;

// Librerías para transformar y guardar XML en disco
import javax.xml.transform.OutputKeys;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;

// Librerías para manejar los nodos del documento
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.SAXException;

public class Main {

    public static void main(String[] args) {
        // Creamos un objeto Scanner para leer la entrada del usuario
        Scanner sc = new Scanner(System.in);
        int opcion; // variable para almacenar la opción elegida del menú

        // Bucle principal del menú
        do {
            System.out.println("\n**** MENÚ ****");
            System.out.println("1. Leer XML");
            System.out.println("2. Crear XML");
            System.out.println("3. Salir del programa");
            System.out.print("Seleccione una opción: ");
            opcion = sc.nextInt();     // leemos la opción
            sc.nextLine();             // limpiamos el buffer

            // Usamos un switch para ejecutar la opción elegida
            switch (opcion) {
                case 1:
                    // Llamamos al método que lee un archivo XML
                    leerXML("seguridad_social.xml");
                    break;

                case 2:
                    // Llamamos al método que crea un nuevo archivo XML
                    crearXML("seguridad_social.xml");
                    break;

                case 3:
                    // Mensaje de salida del programa
                    System.out.println("Saliendo del programa...");
                    break;

                default:
                    // En caso de que el usuario escriba una opción inválida
                    System.out.println("Opción no válida.");
            }

            // Repetimos el menú hasta que el usuario elija salir (opción 3)
        } while (opcion != 3);

        // Cerramos el scanner para liberar recursos
        sc.close();
    }

    // ------------------------------------------------------------
    // MÉTODO leerXML
    // ------------------------------------------------------------
    // Este método lee un fichero XML usando el parser DOM
    public static void leerXML(String ruta) {
        try {
            // Creamos un objeto File con la ruta del archivo
            File archivo = new File(ruta);

            // Comprobamos si el archivo existe
            if (!archivo.exists()) {
                System.out.println("El archivo no existe. Crea uno primero con la opción 2.");
                return;
            }

            // Obtenemos una instancia del parser DOM
            DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();
            DocumentBuilder dBuilder = dbFactory.newDocumentBuilder();

            // Parseamos el archivo XML y lo convertimos a un objeto Document
            Document doc = dBuilder.parse(archivo);

            // Normalizamos el documento (opcional pero recomendado)
            doc.getDocumentElement().normalize();

            // Mostramos el nombre del elemento raíz del XML
            System.out.println("Elemento raíz: " + doc.getDocumentElement().getNodeName());

            // Obtenemos todos los nodos que se llaman "afiliado"
            NodeList listaAfiliados = doc.getElementsByTagName("afiliado");

            // Recorremos la lista de afiliados uno por uno
            for (int i = 0; i < listaAfiliados.getLength(); i++) {
                Node nodo = listaAfiliados.item(i);

                // Comprobamos que el nodo sea de tipo ELEMENT_NODE
                if (nodo.getNodeType() == Node.ELEMENT_NODE) {
                    // Convertimos el nodo a un elemento
                    Element elemento = (Element) nodo;

                    // Mostramos los datos del afiliado por pantalla
                    System.out.println("\nAfiliado " + (i + 1) + ":");
                    System.out.println("Nombre: " +
                            elemento.getElementsByTagName("nombre").item(0).getTextContent());
                    System.out.println("DNI: " +
                            elemento.getElementsByTagName("dni").item(0).getTextContent());
                    System.out.println("Cotización: " +
                            elemento.getElementsByTagName("cotizacion").item(0).getTextContent());
                }
            }

        } catch (ParserConfigurationException | SAXException | IOException e) {
            // Capturamos cualquier error durante la lectura o parsing del XML
            System.out.println("Error al leer el XML: " + e.getMessage());
        }
    }

    // ------------------------------------------------------------
    // MÉTODO crearXML
    // ------------------------------------------------------------
    // Este método crea un nuevo XML con datos de ejemplo de afiliados
    public static void crearXML(String ruta) {
        try {
            // Obtenemos una instancia del constructor de documentos DOM
            DocumentBuilderFactory docFactory = DocumentBuilderFactory.newInstance();
            DocumentBuilder docBuilder = docFactory.newDocumentBuilder();

            // Creamos un documento XML vacío en memoria
            Document doc = docBuilder.newDocument();

            // Creamos el elemento raíz <seguridad_social>
            Element rootElement = doc.createElement("seguridad_social");
            doc.appendChild(rootElement); // añadimos el nodo raíz al documento

            // ---------- Afiliado 1 ----------
            // Creamos un elemento <afiliado>
            Element afiliado1 = doc.createElement("afiliado");
            rootElement.appendChild(afiliado1);

            // Sub-elemento <nombre>
            Element nombre1 = doc.createElement("nombre");
            nombre1.appendChild(doc.createTextNode("Ana García")); // contenido de texto
            afiliado1.appendChild(nombre1);

            // Sub-elemento <dni>
            Element dni1 = doc.createElement("dni");
            dni1.appendChild(doc.createTextNode("12345678A"));
            afiliado1.appendChild(dni1);

            // Sub-elemento <cotizacion>
            Element cot1 = doc.createElement("cotizacion");
            cot1.appendChild(doc.createTextNode("1200"));
            afiliado1.appendChild(cot1);

            // ---------- Afiliado 2 ----------
            // Creamos otro afiliado con sus datos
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

            // ------------------------------------------------------------
            // GUARDAR EL DOCUMENTO XML EN UN ARCHIVO FÍSICO
            // ------------------------------------------------------------
            TransformerFactory transformerFactory = TransformerFactory.newInstance();
            Transformer transformer = transformerFactory.newTransformer();

            // Propiedad para dar formato bonito al XML (con sangría)
            transformer.setOutputProperty(OutputKeys.INDENT, "yes");

            // Fuente: el documento DOM que hemos creado
            DOMSource source = new DOMSource(doc);

            // Resultado: un archivo en disco con la ruta indicada
            StreamResult result = new StreamResult(new File(ruta));

            // Transformamos (guardamos) el documento
            transformer.transform(source, result);

            System.out.println("Archivo XML creado correctamente en: " + ruta);

        } catch (ParserConfigurationException | TransformerException e) {
            // Capturamos errores de creación o transformación del XML
            System.out.println("Error al crear el XML: " + e.getMessage());
        }
    }
}
