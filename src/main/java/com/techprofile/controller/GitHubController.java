package com.techprofile.controller;

import com.techprofile.client.GithubClient;
import com.techprofile.dto.GithubRepoResponse;
import com.techprofile.dto.GithubUserResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/github")
public class GitHubController {

    private final GithubClient client;

    public GitHubController(GithubClient client) {
        this.client = client;
    }

    @GetMapping("/{username}")
    public ResponseEntity<GithubUserResponse> buscarUsuario(@PathVariable String username) {

        GithubUserResponse response = client.buscarUsuario(username);

        return ResponseEntity.ok(response);
    }

    @GetMapping("/{username}/repos")
    public ResponseEntity<List<GithubRepoResponse>> buscarRepositorios(@PathVariable String username) {

        List<GithubRepoResponse> response = client.buscarRepositorios(username);

        return ResponseEntity.ok(response);
    }


}
