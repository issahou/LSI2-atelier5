package com.fstt.rest;

import com.fstt.entity.HistoCarb;
import com.fstt.service.HistoCarbService;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;


@Path("/histocarb")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class HistoCarbRest {

    @Inject
    private HistoCarbService histoCarbService;

    @GET
    public List<HistoCarb> getAllHistoCarb() {
        return histoCarbService.getAllHistoCarb();
    }

    @GET
    @Path("/{id}")
    public Response getHistoCarbById(@PathParam("id") Long id) {
        HistoCarb histoCarb = histoCarbService.getHistoCarbById(id);
        if (histoCarb != null) {
            return Response.ok(histoCarb).build();
        } else {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
    }

    @POST
    public Response createHistoCarb(HistoCarb histoCarb) {
        try {
            histoCarbService.createHistoCarb(histoCarb);
            return Response.status(Response.Status.CREATED).entity(histoCarb).build();
        } catch (Exception e) {
            return Response.status(Response.Status.BAD_REQUEST).build();
        }
    }

    @PUT
    @Path("/{id}")
    public Response updateHistoCarb(@PathParam("id") Long id, HistoCarb histoCarb) {
        try {
            histoCarb.setId(id);
            histoCarbService.updateHistoCarb(histoCarb);
            return Response.ok(histoCarb).build();
        } catch (Exception e) {
            return Response.status(Response.Status.BAD_REQUEST).build();
        }
    }

    @DELETE
    @Path("/{id}")
    public Response deleteHistoCarb(@PathParam("id") Long id) {
        try {
            histoCarbService.deleteHistoCarb(id);
            return Response.noContent().build();
        } catch (Exception e) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
    }

    // Endpoint supplémentaire pour récupérer l'historique des prix d'une station spécifique
    @GET
    @Path("/station/{stationId}")
    public List<HistoCarb> getHistoCarbByStation(@PathParam("stationId") Long stationId) {
        return histoCarbService.getHistoCarbByStation(stationId);
    }
}