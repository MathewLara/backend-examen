package com.examen.config;

import jakarta.ws.rs.ApplicationPath;
import jakarta.ws.rs.core.Application;

/*
 * autor: Mathew Lara
 * fecha y version: 07/12/2025 version: 1.0
 * descripcion: Clase de configuración principal para Jakarta REST (JAX-RS).
 * Define la ruta base "/api" para todos los servicios web RESTful.
 * Equivale a la configuración que antes se hacía en web.xml.
 */
@ApplicationPath("/api")
public class JakartaRestConfiguration extends Application {
    // No requiere métodos, solo la anotación configura el contexto.
}