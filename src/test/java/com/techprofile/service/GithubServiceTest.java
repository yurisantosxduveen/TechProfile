package com.techprofile.service;

import com.techprofile.client.GithubClient;
import com.techprofile.dto.GithubRepoResponse;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.fail;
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

}