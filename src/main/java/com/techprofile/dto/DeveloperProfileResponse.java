package com.techprofile.dto;

import java.util.List;

public record DeveloperProfileResponse(

        Long id,
        String name,
        String username,
        String bio,
        String githubUrl,
        List<String> technologies

) {
}
