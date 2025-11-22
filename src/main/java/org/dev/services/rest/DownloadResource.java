package org.dev.services.rest;

import org.dev.services.NodeApiClient;

import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Path("/baixar")
public class DownloadResource {

    @Inject
    NodeApiClient client;

    @GET
    @Produces(MediaType.TEXT_PLAIN)
    public String baixar() {
        return client.downloadArquivo();
    }
}
