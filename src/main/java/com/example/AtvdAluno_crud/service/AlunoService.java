package com.example.AtvdAluno_crud.service;


import com.example.AtvdAluno_crud.model.Aluno;
import com.example.AtvdAluno_crud.repository.AlunoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AlunoService {
    private final AlunoRepository repository;
    // READ — listar todas (era listar() no PessoaDAO)
    public List<Aluno> listar() {
        return repository.findAll();
    }
    // READ — buscar por ID
    public Aluno buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Aluno nao encontrada"));
    }
    // CREATE — inserir (era inserir() no PessoaDAO)
    public Aluno salvar(Aluno aluno) {
        return repository.save(aluno);
    }


    // UPDATE — atualizar
    public Aluno atualizar(Long id, Aluno alunoAtualizado) {

        Aluno alunoExistente = buscarPorId(id);

        alunoExistente.setNome(alunoAtualizado.getNome());
        alunoExistente.setCurso(alunoAtualizado.getCurso());
        alunoExistente.setMatricula(alunoAtualizado.getMatricula());

        return repository.save(alunoExistente);
    }
    // DELETE — excluir (era excluir() no PessoaDAO)
    public void excluir(Long id) {
        repository.deleteById(id);
    }
}
