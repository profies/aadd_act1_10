package es.palomafp.aadd.inm;

import java.io.File;
import java.util.Scanner;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

/**
 *
 * GestorInstitutoXML: Clase que procesa un fichero XML de un instituto utilizando DOM (org.w3c.dom)
 * 
 * @author Isidoro Nevares Martín - IES Virgen de la Paloma
 * @date 26 sept 2025
 */

public class GestorInstitutoXML {
	private static final String RUTA_FICHERO_XML = "informacion-IES.xml";

	public static void main(String[] args) {
		GestorInstitutoXML gestor = new GestorInstitutoXML();

		Scanner scanner = new Scanner(System.in); // Crear el scanner

		System.out.print("Introduce una opción de procesamiento XML: \n");
		String opcion = scanner.nextLine(); // Leer una opción introducida.

		switch (opcion) {
		case "1":
			System.out.println("Imprimir instituto");
			gestor.imprimirInstituto();
			break;
		case "2":
			System.out.println("Imprimir ciclos");
			gestor.imprimirCiclos();
			break;
		case "3":
			System.out.println("Imprimir módulos que empiezan por 'Programa'");
			gestor.imprimirModulosPrograma();
			break;
		}

		scanner.close();
	}

	private void imprimirInstituto() {
		Document documento = obtenerDocumentDeFichero();
		NodeList listaNodosInstituto = documento.getElementsByTagName("instituto");
		for (int temp = 0; temp < listaNodosInstituto.getLength(); temp++) {
			Node nodoInstituto = listaNodosInstituto.item(temp);
			if (nodoInstituto.getNodeType() == Node.ELEMENT_NODE) {
				Element instituto = (Element) nodoInstituto;

				// Obtener atributos nombre y tipo
				String nombre = instituto.getAttribute("nombre");
				String tipo = instituto.getAttribute("tipo");

				String mensajeInstituto = String.format(
						"Instituto (Nombre: %s - Tipo: %s)", nombre, tipo);
				System.out.println(mensajeInstituto);
			}
		}
	}

	private void imprimirCiclos() {
		Document documento = obtenerDocumentDeFichero();
		NodeList listaNodosCiclo = documento.getElementsByTagName("ciclo");
		for (int temp = 0; temp < listaNodosCiclo.getLength(); temp++) {
			Node nodoCiclo = listaNodosCiclo.item(temp);
			if (nodoCiclo.getNodeType() == Node.ELEMENT_NODE) {
				Element ciclo = (Element) nodoCiclo;

				// Obtener atributo codigo
				String codigo = ciclo.getAttribute("codigo");

				// Obtener texto nombre_corto
				String nombreCorto = ciclo.getElementsByTagName("nombre_corto").item(0).getTextContent();

				String mensajeCiclo = String.format(
						"Ciclo (Código: %s - Nombre corto: %s)", codigo, nombreCorto);
				System.out.println(mensajeCiclo);
			}
		}
	}

	private void imprimirModulosPrograma() {
		Document documento = obtenerDocumentDeFichero();
		NodeList listaNodosModulo = documento.getElementsByTagName("modulo");
		for (int temp = 0; temp < listaNodosModulo.getLength(); temp++) {
			Node nodoModulo = listaNodosModulo.item(temp);
			if (nodoModulo.getNodeType() == Node.ELEMENT_NODE) {
				Element modulo = (Element) nodoModulo;

				// Obtener texto del Título
				String titulo = modulo.getElementsByTagName("titulo").item(0).getTextContent();
				if (titulo.startsWith("Programa")) {

					// Obtener atributos id y referencia
					String id = modulo.getAttribute("id");
					String referencia = modulo.getAttribute("ref");

					// Obtener Número de horas
					String numeroHoras = modulo.getElementsByTagName("numerohoras").item(0).getTextContent();

					String mensajeModulo = String.format(
							"Modelo (Id: %s - Referencia: %s - Título: %s - Número de horas: %s)", id, referencia,
							titulo, numeroHoras);
					System.out.println(mensajeModulo);

				}
			}
		}

	}

	private Document obtenerDocumentDeFichero() {
		Document domDeXML = null;
		File file = new File(RUTA_FICHERO_XML);
		try {
			DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();
			DocumentBuilder dBuilder = dbFactory.newDocumentBuilder();
			domDeXML = dBuilder.parse(file);
			// Normalizar el archivo XML (Elimina nodos vacíos y combina adyacentes en caso
			// de que los hubiera)
			domDeXML.getDocumentElement().normalize();

		} catch (Exception e) {
			e.printStackTrace();
		}
		return domDeXML;
	}
}
