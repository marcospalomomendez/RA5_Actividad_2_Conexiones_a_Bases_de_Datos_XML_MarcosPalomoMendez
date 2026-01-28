package com.datos.xmldb;

import org.xmldb.api.DatabaseManager;
import org.xmldb.api.base.Collection;
import org.xmldb.api.base.ErrorCodes;
import org.xmldb.api.base.XMLDBException;

import java.net.ConnectException;

public class ConexionSegura {
    private static final String URI = "xmldb:exist://localhost:8080/exist/xmlrpc";
    private static final String USER = "admin";
    private static final String PASSWORD = "password";

    public static Collection conectar(String coleccion)
            throws XMLDBConnectionException {
        try {
            ConexionXMLDB.registrarDriver();

            String fullUri = URI + coleccion;
            Collection col = DatabaseManager.getCollection(
                    fullUri, USER, PASSWORD);

            if (col == null) {
                throw new XMLDBNotFoundException(coleccion);
            }

            return col;

        } catch (XMLDBException e) {
            if (e.errorCode == ErrorCodes.PERMISSION_DENIED) {
                throw new XMLDBAuthException(
                        "Credenciales invalidas");
            }
            throw new XMLDBConnectionException(
                    "Error de conexion", e);

        } catch (ConnectException e) {
            throw new XMLDBConnectionException(
                    "Servidor no disponible", e);

        } catch (Exception e) {
            throw new XMLDBConnectionException(
                    "Error inesperado", e);
        }
    }
}