package com.techprofile.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public record GithubRepoResponse(

        @JsonProperty("name")
        String nome,

        @JsonProperty("description")
        String descricao,

        @JsonProperty("language")
        String linguagem,

        @JsonProperty("Stargazers_count")
        Integer estrelas,

        @JsonProperty("html_url")
        String link

) {
}
