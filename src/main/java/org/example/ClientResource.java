package org.example;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;

// Endpoints REST para Cliente
@Path("/clients")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ClientResource {

    private final ClientRepository repository;

    public ClientResource(ClientRepository repository) {
        this.repository = repository;
    }

    @GET
    public List<Client> listAll() {
        return repository.listAll();
    }

    @GET
    @Path("/{id}")
    public Response getById(@PathParam("id") Long id) {
        Client c = repository.findById(id);
        if (c == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(c).build();
    }

    @POST
    public Response create(Client client) {
        repository.insert(client);
        return Response.status(Response.Status.CREATED).entity(client).build();
    }
}
