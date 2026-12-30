package com.techprofile.client;

import com.techprofile.dto.GithubUserResponse;
import com.techprofile.exception.GithubUserNotFoundException;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClient;

@Component
public class GithubClient {

    private final RestClient restClient =
            RestClient.create("https://api.github.com");

    public GithubUserResponse buscarUsuario(String username) {

        try {

            return restClient.get()
                    .uri("/users/{username}", username)
                    .retrieve()
                    .body(GithubUserResponse.class);

        } catch (HttpClientErrorException.NotFound ex) {
            throw new GithubUserNotFoundException(username);
        }
    }

}
