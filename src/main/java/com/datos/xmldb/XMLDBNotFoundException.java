package com.datos.xmldb;

public class XMLDBNotFoundException extends XMLDBConnectionException {
    public XMLDBNotFoundException(String path) {
        super("Coleccion no encontrada: " + path, null);
    }
}
