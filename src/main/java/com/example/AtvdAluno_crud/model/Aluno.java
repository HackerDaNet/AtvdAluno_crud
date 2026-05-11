package com.example.AtvdAluno_crud.model;
import jakarta.persistence.*;
import lombok.*;
    @Entity
    @Table(name = "alunos")
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public class Aluno {
        @Id
        @GeneratedValue(
                strategy=GenerationType.IDENTITY)
        private Long id;
        private String nome;
        private String curso;
        private String matricula;
    }
// Lombok gera tudo automaticamente:
// getId, getNome, getIdade,
// setId, setNome, setIdade,

