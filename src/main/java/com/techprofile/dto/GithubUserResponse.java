package com.techprofile.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public record GithubUserResponse(

        @JsonProperty("login")
        String usuario,

        @JsonProperty("name")
        String nome,

        @JsonProperty("bio")
        String biografia,

        @JsonProperty("followers")
        Integer seguidores,

        @JsonProperty("avatar_url")
        String fotoUrl

) {
}
