package org.dev.services.rest;

import jakarta.inject.Inject;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.List;
import org.dev.model.SolicitacoesHonra;
import org.eclipse.microprofile.rest.client.inject.RestClient;
import io.smallrye.mutiny.Uni;

@Path("/solicitacao")
public class ListaHonraResource {

    @Inject
    @RestClient
    ListaHonraClient listaHonraClient;

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Uni<List<SolicitacoesHonra>> chamaServicoRedisHonra() {
        // Usa o cliente REST para chamar o Servico B
        return listaHonraClient.getLista();
    }

    @DELETE
    @Produces(MediaType.APPLICATION_JSON)
    @Path("/{idOperacaoCreditoLivre}")
    public Uni<Response> excluiOperacao(@PathParam("idOperacaoCreditoLivre") String idOperacaoCreditoLivre) {
        return listaHonraClient.excluiOperacao(idOperacaoCreditoLivre);
    }
}
