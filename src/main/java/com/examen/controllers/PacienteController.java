package com.examen.controllers;

import com.examen.models.Paciente;
import com.examen.repository.PacienteRepository;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;

/*
 * autor: Mathew Lara
 * fecha y version: 07/12/2025 version: 1.0
 * descripcion: Controlador REST (Resource) para la gestión de pacientes.
 * Expone los endpoints HTTP para que el Frontend (Vue.js) pueda consumir la API.
 * Ruta base: /api/pacientes
 */
@Path("/pacientes")
public class PacienteController {

    // Instancia del repositorio para acceder a la capa de datos
    private PacienteRepository repository = new PacienteRepository();

    /*
     * Metodo GET (Listar):
     * Retorna la lista completa de pacientes en formato JSON.
     */
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public List<Paciente> listar() {
        return repository.listar();
    }

    /*
     * Metodo GET /{id} (Buscar):
     * Retorna un solo paciente según su ID.
     * Devuelve 404 Not Found si no existe.
     */
    @GET
    @Path("/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response buscarPorId(@PathParam("id") int id) {
        Paciente p = repository.buscarPorId(id);
        if (p != null) {
            return Response.ok(p).build();
        }
        return Response.status(Response.Status.NOT_FOUND).build();
    }

    /*
     * Metodo POST (Crear):
     * Recibe un objeto JSON, lo convierte a Paciente y lo guarda.
     * Incluye VALIDACIÓN de la cédula ecuatoriana antes de insertar.
     */
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response crear(Paciente paciente) {
        // 1. Validar regla de negocio (Cédula)
        if (!esCedulaValida(paciente.getCedula())) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("Error: La cédula ingresada no es válida (Formato, provincia o dígito).").build();
        }

        // 2. Guardar en repositorio
        try {
            repository.guardar(paciente);
            return Response.ok(paciente).build();
        } catch (Exception e) {
            return Response.serverError().entity(e.getMessage()).build();
        }
    }

    /*
     * Metodo PUT /{id} (Actualizar):
     * Actualiza los datos de un paciente existente.
     * También valida la cédula en la edición.
     */
    @PUT
    @Path("/{id}")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response actualizar(@PathParam("id") int id, Paciente paciente) {
        // 1. Validar cédula
        if (!esCedulaValida(paciente.getCedula())) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("Error: La cédula ingresada no es válida.").build();
        }

        // 2. Verificar existencia antes de actualizar
        Paciente existente = repository.buscarPorId(id);
        if (existente != null) {
            paciente.setId(id); // Asegurar ID correcto
            repository.actualizar(paciente);
            return Response.ok(paciente).build();
        }
        return Response.status(Response.Status.NOT_FOUND).build();
    }

    // --- MÉTODOS PRIVADOS (Lógica de Negocio) ---

    /*
     * Metodo esCedulaValida:
     * Algoritmo de validación para cédulas de identidad de Ecuador.
     * Verifica longitud (10), provincia (01-24) y tercer dígito (<6).
     */
    private boolean esCedulaValida(String cedula) {
        // 1. Validación de formato y longitud
        if (cedula == null || !cedula.matches("\\d{10}")) {
            return false;
        }

        // 2. Validación de provincia
        int provincia = Integer.parseInt(cedula.substring(0, 2));
        if (provincia < 1 || provincia > 24) {
            return false;
        }

        // 3. Validación de tercer dígito (Persona natural)
        int tercerDigito = Character.getNumericValue(cedula.charAt(2));
        if (tercerDigito >= 6) {
            return false;
        }

        return true;
    }
}