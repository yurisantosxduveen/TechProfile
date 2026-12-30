package com.techprofile.service;

import com.techprofile.client.GithubClient;
import com.techprofile.dto.GithubRepoResponse;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GithubService {

    private final GithubClient client;

    public GithubService(GithubClient client) {
        this.client = client;
    }

    public int calcularTotalEstrelas(String username) {

        List<GithubRepoResponse> repos = client.buscarRepositorios(username);

        int total = 0;

        for (GithubRepoResponse repo : repos) {
            total = total + repo.estrelas();
        }

        return total;

    }

}
