package com.techprofile.model;

 // representa os dados da etapa do projeto, exem: Criar repositorio
public class Stage {

    private long id;
    private String nome;
    private String descricao;

    public Stage(long id, String nome, String descricao){
        this.id = id;
        ValidarNome(nome);
        this.nome = nome;
        this.descricao = descricao;

    }

    public long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        ValidarNome(nome);
        this.nome = nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }
    private void ValidarNome(String nome){
        if (nome == null || nome.isBlank()){
            throw new  IllegalArgumentException("o campo nao pode estar vazio ou com espaços");
        }
    }

}
