package com.techprofile.service;

import com.techprofile.dto.DeveloperProfileRequest;
import com.techprofile.dto.DeveloperProfileResponse;
import com.techprofile.model.DeveloperProfile;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicLong;


@Service
public class DeveloperProfileService {

    private final List<DeveloperProfile> profiles = new CopyOnWriteArrayList<>();
    private final AtomicLong idGenerator = new AtomicLong(0);

    public DeveloperProfileResponse createProfile (DeveloperProfileRequest request) {

        DeveloperProfile profile = new DeveloperProfile();
        profile.setId(idGenerator.incrementAndGet());
        profile.setName(request.name());
        profile.setUsername(request.username());
        profile.setEmail(request.email());
        profile.setBio(request.bio());
        profile.setGithubUrl(request.githubUrl());
        profile.setTechnologies(request.technologies());

        profiles.add(profile);

       return toResponse(profile);

    }

    public List<DeveloperProfileResponse> findAll() {

        return profiles.stream()
                .map(this::toResponse)
                .toList();

    }

    public DeveloperProfileResponse findById(Long id) {

        DeveloperProfile profile = profiles.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Perfil não encontrado"));

        return toResponse(profile);

   }

    private DeveloperProfileResponse toResponse(DeveloperProfile profile) {

        return new DeveloperProfileResponse(
                profile.getId(),
                profile.getName(),
                profile.getUsername(),
                profile.getBio(),
                profile.getGithubUrl(),
                profile.getTechnologies()
        );

    }

    public DeveloperProfileResponse updateProfile(Long id, DeveloperProfileRequest request) {

        DeveloperProfile profile = profiles.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Perfil não encontrado"));

        profile.setName(request.name());
        profile.setUsername(request.username());
        profile.setBio(request.bio());
        profile.setEmail(request.email());
        profile.setGithubUrl(request.githubUrl());
        profile.setTechnologies(request.technologies());

        return toResponse(profile);

    }

    public void deletarProfile(Long id) {

        DeveloperProfile profile = profiles.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Perfil não encontrado"));

        profiles.remove(profile);

    }
}