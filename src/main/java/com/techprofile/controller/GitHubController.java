package com.techprofile.controller;

import com.techprofile.client.GithubClient;
import com.techprofile.dto.GithubPerfilResponse;
import com.techprofile.dto.GithubRepoResponse;
import com.techprofile.dto.GithubUserResponse;
import com.techprofile.service.GithubService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/github")
public class GitHubController {

    private final GithubClient client;
    private final GithubService service;

    public GitHubController(GithubClient client, GithubService service) {
        this.client = client;
        this.service = service;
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

    @GetMapping("/{username}/estrelas")
    public ResponseEntity<Integer> totalEstrelas(@PathVariable String username) {

        int total = service.calcularTotalEstrelas(username);

        return ResponseEntity.ok(total);

    }

    @GetMapping("/{username}/perfil")
    public ResponseEntity<GithubPerfilResponse> perfilCompleto(@PathVariable String username) {

        GithubPerfilResponse response = service.montarPerfil(username);

        return ResponseEntity.ok(response);

    }


}
