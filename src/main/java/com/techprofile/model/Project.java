package com.techprofile.model;

public class Project {
    private final long id;
    private String nome;
    private String descricao;

    public Project(long id, String nome, String descricao) {
        this.id = id;
        validarNome(nome);
        this.nome = nome;
        this.descricao = descricao;
    }


    public String getNome() {
        return nome;
    }



    public void setNome(String nome) {
        validarNome(nome);
        this.nome = nome;
    }

    public long getId() {
        return id;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    private void validarNome (String nome) {

            if (nome == null || nome.isBlank()){
                throw new IllegalArgumentException("Nome obrigatório");
            }


    }

}
