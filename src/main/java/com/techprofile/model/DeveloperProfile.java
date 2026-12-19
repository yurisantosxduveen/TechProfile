package com.techprofile.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class DeveloperProfile {

    private Long id;
    private String name;
    private String username;
    private String bio;
    private String email;
    private String githubUrl;
    private List<String> technologies;

}
