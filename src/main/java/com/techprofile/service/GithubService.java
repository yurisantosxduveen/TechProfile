package com.techprofile.service;

import com.techprofile.client.GithubClient;
import com.techprofile.dto.GithubPerfilResponse;
import com.techprofile.dto.GithubRepoResponse;
import com.techprofile.dto.GithubUserResponse;
import org.springframework.boot.autoconfigure.info.ProjectInfoProperties;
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

        return somarEstrelas(repos) ;

    }

    public GithubPerfilResponse montarPerfil(String username) {

        GithubUserResponse usuario = client.buscarUsuario(username);
        List<GithubRepoResponse> projetos = client.buscarRepositorios(username);
        int totalEstrelas = somarEstrelas(projetos);

        return new GithubPerfilResponse(
                usuario.usuario(),
                usuario.nome(),
                usuario.biografia(),
                usuario.seguidores(),
                usuario.fotoUrl(),
                totalEstrelas,
                projetos
        );
    }

    private int somarEstrelas(List<GithubRepoResponse> repos) {

        int total = 0;

        for (GithubRepoResponse repo : repos) {
            total = total + repo.estrelas();
        }

        return total;

    }

}
