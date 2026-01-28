package com.datos.xmldb;

public class XMLDBAuthException extends XMLDBConnectionException {
    public XMLDBAuthException(String message) {
        super(message, null);
    }
}
