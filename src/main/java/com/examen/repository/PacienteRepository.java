package com.examen.repository;

import com.examen.models.Paciente;
import com.examen.util.ConexionBDD;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/*
 * autor: Mathew Lara
 * fecha y version: 07/12/2025 version: 1.0
 * descripcion: Clase Repositorio encargada de la persistencia de datos (CRUD).
 * Utiliza JDBC puro para interactuar con la tabla 'pacientes'.
 * Se encarga de mapear ResultSets a objetos Paciente y viceversa.
 */
public class PacienteRepository {

    /*
     * Metodo listar:
     * Recupera todos los registros de la tabla 'pacientes'.
     * Utiliza try-with-resources para asegurar el cierre de la conexión.
     */
    public List<Paciente> listar() {
        List<Paciente> pacientes = new ArrayList<>();
        String sql = "SELECT * FROM pacientes";

        // 1. Abrir conexión y preparar statement
        try (Connection conn = ConexionBDD.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            // 2. Recorrer el cursor de resultados
            while (rs.next()) {
                // 3. Convertir fila SQL a objeto Java y agregarlo a la lista
                pacientes.add(mapResultSet(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return pacientes;
    }

    /*
     * Metodo buscarPorId:
     * Busca un paciente específico mediante su ID (Primary Key).
     */
    public Paciente buscarPorId(int id) {
        String sql = "SELECT * FROM pacientes WHERE id = ?";
        try (Connection conn = ConexionBDD.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            // 1. Asignar el parámetro ID a la consulta
            stmt.setInt(1, id);

            // 2. Ejecutar y verificar si hay resultados
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapResultSet(rs);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null; // Retorna null si no existe
    }

    /*
     * Metodo guardar (INSERT):
     * Inserta un nuevo registro en la base de datos.
     * El estado se guarda por defecto en 1 (Activo).
     */
    public void guardar(Paciente p) {
        String sql = "INSERT INTO pacientes (cedula, nombres, correo, edad, direccion, estado) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = ConexionBDD.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            // 1. Asignar valores del objeto al PreparedStatement
            stmt.setString(1, p.getCedula());
            stmt.setString(2, p.getNombres());
            stmt.setString(3, p.getCorreo());
            stmt.setInt(4, p.getEdad());
            stmt.setString(5, p.getDireccion());
            stmt.setInt(6, 1); // Por defecto activo

            // 2. Ejecutar la inserción
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /*
     * Metodo actualizar (UPDATE):
     * Modifica los datos de un paciente existente.
     * También se usa para la "Baja Lógica" (cambiar estado a 0).
     */
    public void actualizar(Paciente p) {
        String sql = "UPDATE pacientes SET cedula=?, nombres=?, correo=?, edad=?, direccion=?, estado=? WHERE id=?";
        try (Connection conn = ConexionBDD.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, p.getCedula());
            stmt.setString(2, p.getNombres());
            stmt.setString(3, p.getCorreo());
            stmt.setInt(4, p.getEdad());
            stmt.setString(5, p.getDireccion());
            stmt.setInt(6, p.getEstado()); // Actualiza estado (Activo/Inactivo)
            stmt.setInt(7, p.getId());     // Condición WHERE

            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /*
     * Metodo auxiliar mapResultSet:
     * Convierte una fila del ResultSet (SQL) a un objeto Paciente (Java).
     * Evita duplicidad de código en los métodos de lectura.
     */
    private Paciente mapResultSet(ResultSet rs) throws SQLException {
        return new Paciente(
                rs.getInt("id"),
                rs.getString("cedula"),
                rs.getString("nombres"),
                rs.getString("correo"),
                rs.getInt("edad"),
                rs.getString("direccion"),
                rs.getInt("estado")
        );
    }
}