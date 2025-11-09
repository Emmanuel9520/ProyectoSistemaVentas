package com.mycompany.proyectosistemaventas.resources;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Path("jakartaee10")
public class JakartaEE10Resource {

    @GET
    @Produces(MediaType.TEXT_PLAIN)
    public String getText() {
        return "Hello, Jakarta EE 10!";
    }
}
