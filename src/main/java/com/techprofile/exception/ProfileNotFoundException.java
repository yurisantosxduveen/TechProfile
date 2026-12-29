package com.techprofile.exception;

public class ProfileNotFoundException extends RuntimeException {

    public ProfileNotFoundException(Long id) {
        super("Perfil não encontrado: " + id);
    }


}
