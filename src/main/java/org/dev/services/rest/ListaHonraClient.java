package org.dev.services.rest;

import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.List;
import org.dev.model.SolicitacoesHonra;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;

import io.smallrye.mutiny.Uni;

@Path("/honra/reactive") // Path base do microsserviço lista-honra
@RegisterRestClient(configKey = "lista-honra")
public interface ListaHonraClient {

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    @Path("/lista") // Endpoint do microsservico lista-honra
    Uni<List<SolicitacoesHonra>> getLista();

    @DELETE
    @Produces(MediaType.APPLICATION_JSON)
    @Path("/{idOperacaoCreditoLivre}") // Endpoint do microsservico lista-honra
    Uni<Response> excluiOperacao(@PathParam("idOperacaoCreditoLivre") String idOperacaoCreditoLivre);
}
