package com.techprofile.dto;

import java.util.List;

public record GithubPerfilResponse(

        String usuario,
        String nome,
        String biografia,
        Integer seguidores,
        String fotoUrl,
        Integer totalEstrelas,
        List<GithubRepoResponse> projetos

) {
}
