package com.techprofile.exception;

public class GithubUserNotFoundException extends RuntimeException {

        public GithubUserNotFoundException(String username) {
            super("Usuário do GitHub não encontrado: " + username);
        }

}
