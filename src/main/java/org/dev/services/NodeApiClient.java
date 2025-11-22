package org.dev.services;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import org.dev.services.rest.ApiNodeService;
import org.eclipse.microprofile.rest.client.inject.RestClient;

import java.util.HashMap;
import java.util.Map;

@ApplicationScoped
public class NodeApiClient {

    @Inject
    @RestClient
    ApiNodeService apiNodeService;

    private String token;

    public void authenticate() {
        Map<String, Object> body = new HashMap<>();
        body.put("username", "admin");
        body.put("password", "1234");

        Map<String, Object> response = apiNodeService.login(body);
        this.token = (String) response.get("token");
    }

    public String downloadArquivo() {
        if (token == null) {
            authenticate();
        }

        String bearer = "Bearer " + token;
        return apiNodeService.getDados(bearer);
    }
}