package org.dev.services.rest;

import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import java.util.Map;

@RegisterRestClient(configKey = "api-node")
@Path("/")
public interface ApiNodeService {

    @POST
    @Path("login")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    Map<String, Object> login(Map<String, Object> body);

    @GET
    @Path("dados")
    @Produces(MediaType.TEXT_PLAIN)
    String getDados(@HeaderParam("Authorization") String bearerToken);
}