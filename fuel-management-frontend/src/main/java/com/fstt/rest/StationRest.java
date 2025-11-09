package com.fstt.rest;

import com.fstt.entity.Station;
import com.fstt.service.StationService;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;


@Path("/stations")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class StationRest {

    @Inject
    private StationService stationService;

    @GET
    public List<Station> getAllStations() {
        return stationService.getAllStations();
    }

    @GET
    @Path("/{id}")
    public Response getStationById(@PathParam("id") Long id) {
        Station station = stationService.getStationById(id);
        if (station != null) {
            return Response.ok(station).build();
        } else {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
    }

    @POST
    public Response createStation(Station station) {
        try {
            stationService.createStation(station);
            return Response.status(Response.Status.CREATED).entity(station).build();
        } catch (Exception e) {
            return Response.status(Response.Status.BAD_REQUEST).build();
        }
    }

    @PUT
    @Path("/{id}")
    public Response updateStation(@PathParam("id") Long id, Station station) {
        try {
            station.setId(id);
            stationService.updateStation(station);
            return Response.ok(station).build();
        } catch (Exception e) {
            return Response.status(Response.Status.BAD_REQUEST).build();
        }
    }

    @DELETE
    @Path("/{id}")
    public Response deleteStation(@PathParam("id") Long id) {
        try {
            stationService.deleteStation(id);
            return Response.noContent().build();
        } catch (Exception e) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
    }
}