package com.techprofile.client;

import com.techprofile.dto.GithubUserResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class GithubClient {

    private final RestClient restClient =
            RestClient.create("https://api.github.com");

    public GithubUserResponse buscarUsuario(String username) {

        return restClient.get()
                .uri("/users/{username}", username)
                .retrieve()
                .body(GithubUserResponse.class);

    }
}
