package com.fstt.rest;


import com.fstt.entity.Carburant;
import com.fstt.service.CarburantService;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;


@Path("/carburants")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class CarburantRest {

    @Inject
    private CarburantService carburantService;

    @GET
    public List<Carburant> getAllCarburants() {
        return carburantService.getAllCarburants();
    }

    @GET
    @Path("/{id}")
    public Response getCarburantById(@PathParam("id") Long id) {
        Carburant carburant = carburantService.getCarburantById(id);
        if (carburant != null) {
            return Response.ok(carburant).build();
        } else {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
    }

    @POST
    public Response createCarburant(Carburant carburant) {
        try {
            carburantService.createCarburant(carburant);
            return Response.status(Response.Status.CREATED).entity(carburant).build();
        } catch (Exception e) {
            return Response.status(Response.Status.BAD_REQUEST).build();
        }
    }

    @PUT
    @Path("/{id}")
    public Response updateCarburant(@PathParam("id") Long id, Carburant carburant) {
        try {
            carburant.setId(id);
            carburantService.updateCarburant(carburant);
            return Response.ok(carburant).build();
        } catch (Exception e) {
            return Response.status(Response.Status.BAD_REQUEST).build();
        }
    }

    @DELETE
    @Path("/{id}")
    public Response deleteCarburant(@PathParam("id") Long id) {
        try {
            carburantService.deleteCarburant(id);
            return Response.noContent().build();
        } catch (Exception e) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
    }
}