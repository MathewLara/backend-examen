package com.examen.models;

/*
 * autor: Mathew Lara
 * fecha y version: 07/12/2025 version: 1.0
 * descripcion: Clase Modelo (Entidad) que representa a un Paciente en el sistema.
 * Implementa el patrón JavaBeans:
 * - Atributos privados encapsulados.
 * - Constructor vacío y constructor lleno.
 * - Métodos Getters y Setters para el acceso a datos.
 */
public class Paciente {

    // Atributos mapeados a las columnas de la tabla 'pacientes' en MySQL
    private int id;
    private String cedula;
    private String nombres;
    private String correo;
    private int edad;
    private String direccion;
    private int estado; // 1: Activo, 0: Inactivo

    /*
     * Constructor vacío:
     * Necesario para la serialización JSON y para que frameworks (como JAX-RS)
     * puedan instanciar la clase automáticamente.
     */
    public Paciente() {
    }

    /*
     * Constructor con parámetros:
     * Facilita la creación de objetos completos en una sola línea.
     */
    public Paciente(int id, String cedula, String nombres, String correo, int edad, String direccion, int estado) {
        this.id = id;
        this.cedula = cedula;
        this.nombres = nombres;
        this.correo = correo;
        this.edad = edad;
        this.direccion = direccion;
        this.estado = estado;
    }

    // --- Métodos Getters y Setters ---

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getCedula() { return cedula; }
    public void setCedula(String cedula) { this.cedula = cedula; }

    public String getNombres() { return nombres; }
    public void setNombres(String nombres) { this.nombres = nombres; }

    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }

    public int getEdad() { return edad; }
    public void setEdad(int edad) { this.edad = edad; }

    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }

    public int getEstado() { return estado; }
    public void setEstado(int estado) { this.estado = estado; }
}
