package com.techprofile.controller;

import com.techprofile.dto.DeveloperProfileRequest;
import com.techprofile.dto.DeveloperProfileResponse;
import com.techprofile.model.DeveloperProfile;
import com.techprofile.service.DeveloperProfileService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/profiles")
public class DeveloperProfileController {

    private final DeveloperProfileService service;

    public DeveloperProfileController(DeveloperProfileService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<DeveloperProfileResponse> createProfile(
            @Valid @RequestBody DeveloperProfileRequest request) {

        DeveloperProfileResponse response = service.createProfile(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<List<DeveloperProfileResponse>> findAll() {

        List<DeveloperProfileResponse> response = service.findAll();

        return ResponseEntity.ok(response);

    }

    @GetMapping("/{id}")
    public ResponseEntity<DeveloperProfileResponse> findById(@PathVariable Long id) {

        DeveloperProfileResponse response = service.findById(id);

        return ResponseEntity.ok(response);

    }

    @PutMapping("/{id}")
    public ResponseEntity<DeveloperProfileResponse> updateProfile(
            @PathVariable Long id, @Valid @RequestBody DeveloperProfileRequest request) {

        DeveloperProfileResponse response = service.updateProfile(id, request);

        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProfile(@PathVariable Long id) {

        service.deletarProfile(id);

        return ResponseEntity.noContent().build();

    }

}
