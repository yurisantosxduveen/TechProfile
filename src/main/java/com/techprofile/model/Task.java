package com.techprofile.model;

// representa os dados de uma tarefa especifica
public class Task {

    private long id;
    private String nome;
    private String descricao;
    private TaskStatus taskStatus;


    public Task(long id, String nome, String descricao) {
        this.taskStatus = TaskStatus.PENDENTE;
        this.id = id;
        ValidarNOme(nome);
        this.nome = nome;
        this.descricao = descricao;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        ValidarNOme(nome);
        this.nome = nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public long getId() {
        return id;
    }

    public TaskStatus getTaskStatus() {
        return taskStatus;
    }

    private void ValidarNOme(String nome) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("Campo vazio ou com espaços");
        }

    }

    public void iniciartarefa() {
        if (taskStatus == TaskStatus.PENDENTE) {
            taskStatus = TaskStatus.EM_ANDAMENTO;
        } else {
            throw new IllegalStateException("tarefa nao esta pendente");
        }

    }

    public void concluirTarefa() {
        if (taskStatus == TaskStatus.EM_ANDAMENTO) {
            taskStatus = TaskStatus.CONCLUIDA;
        } else {
            throw new IllegalStateException("tarefa precisa esta Em Andamento");
        }
    }
}
