package org.example;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;

// Endpoints REST para Endereço, sempre relacionado a um cliente
@Path("/clients/{clientId}/addresses")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class AddressResource {

    private final AddressRepository repository;

    public AddressResource(AddressRepository repository) {
        this.repository = repository;
    }

    @GET
    public List<Address> list(@PathParam("clientId") Long clientId) {
        return repository.listByClient(clientId);
    }

    @POST
    public Response create(@PathParam("clientId") Long clientId, Address address) {
        address.clientId = clientId;
        repository.insert(address);
        return Response.status(Response.Status.CREATED).entity(address).build();
    }

    @DELETE
    @Path("/{id}")
    public Response delete(@PathParam("id") Long id) {
        repository.delete(id);
        return Response.noContent().build();
    }
}
