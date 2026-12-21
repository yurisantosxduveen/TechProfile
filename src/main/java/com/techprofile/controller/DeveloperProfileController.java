package com.techprofile.controller;

import com.techprofile.dto.DeveloperProfileRequest;
import com.techprofile.dto.DeveloperProfileResponse;
import com.techprofile.service.DeveloperProfileService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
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

}
