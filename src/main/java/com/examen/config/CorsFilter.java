package com.examen.config;

import jakarta.ws.rs.container.ContainerRequestContext;
import jakarta.ws.rs.container.ContainerResponseContext;
import jakarta.ws.rs.container.ContainerResponseFilter;
import jakarta.ws.rs.ext.Provider;
import java.io.IOException;

/*
 * autor: Mathew Lara
 * fecha y version: 07/12/2025 version: 1.0
 * descripcion: Filtro de respuesta para habilitar CORS (Cross-Origin Resource Sharing).
 * Necesario porque el Frontend (HTML/JS) y el Backend (WildFly) pueden ejecutarse
 * en contextos diferentes, y el navegador bloquearía las peticiones sin estas cabeceras.
 */
@Provider // Registra el filtro automáticamente en JAX-RS
public class CorsFilter implements ContainerResponseFilter {

    @Override
    public void filter(ContainerRequestContext requestContext, ContainerResponseContext responseContext) throws IOException {
        // 1. Permitir acceso desde cualquier origen (comodín *)
        responseContext.getHeaders().add("Access-Control-Allow-Origin", "*");

        // 2. Definir cabeceras permitidas
        responseContext.getHeaders().add("Access-Control-Allow-Headers", "origin, content-type, accept, authorization");

        // 3. Permitir credenciales
        responseContext.getHeaders().add("Access-Control-Allow-Credentials", "true");

        // 4. Definir verbos HTTP permitidos (GET, POST, PUT, DELETE, etc.)
        responseContext.getHeaders().add("Access-Control-Allow-Methods", "GET, POST, PUT, DELETE, OPTIONS, HEAD");
    }
}