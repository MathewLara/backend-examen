package com.examen.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/*
 * autor: Mathew Lara
 * fecha y version: 07/12/2025 version: 1.0
 * descripcion: Clase utilitaria para gestionar la conexión a la Base de Datos (Docker).
 * Provee un metodo estático getConnection() que retorna una conexión JDBC activa.
 * Configurada para conectar al contenedor MySQL en el puerto 3307.
 */
public class ConexionBDD {

    // URL de conexión: Apunta a localhost:3307 donde está expuesto el Docker
    private static final String URL = "jdbc:mysql://localhost:3307/hospital_db?serverTimezone=UTC";
    // Credenciales de acceso (definidas en docker-compose.yml)
    private static final String USER = "user_examen";
    private static final String PASS = "password123";

    /*
     * Metodo estático getConnection:
     * 1. Carga el driver JDBC de MySQL en memoria.
     * 2. Intenta establecer conexión con el DriverManager.
     * Retorna: Objeto Connection listo para usar.
     */
    public static Connection getConnection() throws SQLException {
        try {
            // 1. Registrar el driver de MySQL
            Class.forName("com.mysql.cj.jdbc.Driver");
            // 2. Retornar la conexión activa
            return DriverManager.getConnection(URL, USER, PASS);
        } catch (ClassNotFoundException e) {
            throw new SQLException("No se encontró el driver MySQL", e);
        }
    }

    /*
     * Metodo main:
     * Pequeño test para verificar rápidamente si la conexión con Docker funciona
     * sin necesidad de levantar tod el servidor WildFly.
     */
    public static void main(String[] args) {
        try {
            getConnection();
            System.out.println("Conexion Exitosa con Docker");
        } catch (SQLException e) {
            System.err.println("Error: " + e.getMessage());
        }
    }
}