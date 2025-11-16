package service;

import jakarta.jws.WebMethod;
import jakarta.jws.WebParam;
import jakarta.jws.WebService;

@WebService(serviceName = "CalculatriceWS") // Nom du service dans le WSDL
public class Calculatrice implements ICalculatrice {

    @Override
    @WebMethod(operationName = "sommer") // Nom de l'opération dans le WSDL
    public double somme(@WebParam(name = "valeur1") double a,
                        @WebParam(name = "valeur2") double b) {
        return a + b;
    }

    @Override
    @WebMethod(operationName = "multiplier")
    public double multiplication(@WebParam(name = "valeur1") double a,
                                 @WebParam(name = "valeur2") double b) {
        return a * b;
    }

    @Override
    @WebMethod(operationName = "soustraire")
    public double soustraction(@WebParam(name = "valeur1") double a,
                               @WebParam(name = "valeur2") double b) {
        return a - b;
    }

    @Override
    @WebMethod(operationName = "diviser")
    public double division(@WebParam(name = "valeur1") double a,
                           @WebParam(name = "valeur2") double b) {
        if (b == 0) {
            // Dans un vrai service, on jetterait une exception SOAP, mais pour la simplicité :
            System.err.println("Erreur: Division par zéro.");
            return Double.NaN;
        }
        return a / b;
    }
}