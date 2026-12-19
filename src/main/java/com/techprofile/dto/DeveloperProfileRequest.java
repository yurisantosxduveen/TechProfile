package com.techprofile.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;

import java.util.List;

public record DeveloperProfileRequest(

        @NotBlank(message = "O nome é obrigatório")
        String name,

        @NotBlank(message = "O nome de usuário é obrigatório")
        String username,

        @NotBlank(message = "O email é obrigatório")
        @Email(message = "Informe um email válido")
        String email,

        @Size(max = 500, message = "A biografia deve ter no máximo 500 caracteres")
        String bio,

        String githubUrl,

        @NotEmpty(message = "Informe pelo menos uma tecnologia")
        List<@NotBlank(message = "A tecnologia não pode estar vazia") String> technologies

) {
}
