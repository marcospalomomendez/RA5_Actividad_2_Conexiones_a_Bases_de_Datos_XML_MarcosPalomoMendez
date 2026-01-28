package com.datos.xmldb;

import org.xmldb.api.base.Collection;

public class TestConexion {
    public static void main(String[] args) {
        try {
            Collection col = ConexionSegura.conectar("/db/noexiste");
        } catch (XMLDBNotFoundException e) {
            System.err.println("No encontrado: " + e.getMessage());
        } catch (XMLDBAuthException e) {
            System.err.println("Autenticacion: " + e.getMessage());
        } catch (XMLDBConnectionException e) {
            System.err.println("Conexion: " + e.getMessage());
        }
    }
}
