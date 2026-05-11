package com.example.AtvdAluno_crud.repository;

import com.example.AtvdAluno_crud.model.Aluno;
import org.springframework.data.jpa.repository.JpaRepository;
    public interface AlunoRepository extends JpaRepository<Aluno, Long> {
    }

