package com.techprofile.service;

import com.techprofile.client.GithubClient;
import com.techprofile.dto.GithubPerfilResponse;
import com.techprofile.dto.GithubRepoResponse;
import com.techprofile.dto.GithubUserResponse;
import org.junit.jupiter.api.Test;
import org.springframework.boot.autoconfigure.info.ProjectInfoProperties;

import static org.junit.jupiter.api.Assertions.fail;
import static org.mockito.ArgumentMatchers.nullable;
import static org.mockito.Mockito.mock;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;

import static org.mockito.Mockito.when;

class GithubServiceTest {

    private final GithubClient client = mock(GithubClient.class);
    private final GithubService service = new GithubService(client);

    @Test
    void deveSomarEstrelasDeTodosOsProjetos() {

        GithubRepoResponse projeto1 = new GithubRepoResponse("api", null, "java", 3, null);

        GithubRepoResponse projeto2 = new GithubRepoResponse("site", null, "java", 2, null);

        when(client.buscarRepositorios("yuri")).thenReturn(List.of(projeto1, projeto2));

        int total = service.calcularTotalEstrelas("yuri");

        assertEquals(3 + 2, total);

    }

    @Test
    void deveRetornarZeroQuandoNaoTiverProjetos() {

        when(client.buscarRepositorios("yuri")).thenReturn(List.of());

        int total = service.calcularTotalEstrelas("yuri");

        assertEquals(0, total);

    }

    @Test
    void deveMontarPerfilCompleto() {

        GithubUserResponse usuario = new GithubUserResponse("yuri", "Yuri Santos", "Dev Java", 2, "foto.png");
        GithubRepoResponse projeto = new GithubRepoResponse("api", null, "java", 3, null);

        when(client.buscarUsuario("yuri")).thenReturn(usuario);
        when(client.buscarRepositorios("yuri")).thenReturn(List.of(projeto));

        GithubPerfilResponse perfil = service.montarPerfil("yuri");

        assertEquals("Yuri Santos", perfil.nome());
        assertEquals("Dev Java", perfil.biografia());
        assertEquals("foto.png", perfil.fotoUrl());
        assertEquals(3, perfil.totalEstrelas());

    }

}