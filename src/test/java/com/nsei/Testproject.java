package com.nsei;

import com.techprofile.model.Project;
import com.techprofile.model.Task;
import com.techprofile.model.TaskStatus;

public class Testproject {
    public static void main (String[] args){
        Task task = new Task(1, "Criar repositorio", "Mostrar o Davi Brito");
        task.getTaskStatus();


        Project project = new Project(1, "Raziel", "Assistente pessoal");



        System.out.println("Projeto: " + project.getNome());
        System.out.println("Nome da tarefa: " + task.getNome());
        System.out.println(" status da Tarefa: " + task.getTaskStatus());



    }
}
