package serveur;

import jakarta.xml.ws.Endpoint;
import service.Calculatrice;

public class ServeurJWS {

    static void main() {
        String url = "http://localhost:8084/CalculatriceWS";

        Calculatrice serviceImplementation = new Calculatrice();

        Endpoint.publish(url, serviceImplementation);

        System.out.println("Service web SOAP 'CalculatriceWS' publié à l'adresse:");
        System.out.println(url);
        System.out.println("Pour consulter le WSDL (Contrat), utilisez l'URL:");
        System.out.println(url + "?wsdl");
        System.out.println("Serveur en cours d'exécution. Appuyez sur Ctrl+C pour arrêter.");
    }
}