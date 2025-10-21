package com.aula.atividade.service;

import com.aula.atividade.entity.Livro;
import com.aula.atividade.repository.livroRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class livroService {

    @Autowired
    livroRepository repository;

    public Livro createLivro (Livro livro){
        return repository.save(livro);
    }

    public Optional<Livro> findLivro (Long id) {
        return repository.findById(id);
    }

    public void deleteLivro (Long id) {
        repository.deleteById(id);
    }

    @Transactional
    public Livro updateLivro(Long id, Livro novoLivro) {
        return repository.findById(id).map(livro -> {
            livro.setNome(novoLivro.getNome());
            livro.setStatus(novoLivro.getStatus());
            return repository.save(livro);
        }).orElseThrow(() -> new RuntimeException("Livro não encontrado com o id: " + id));
    }

}
