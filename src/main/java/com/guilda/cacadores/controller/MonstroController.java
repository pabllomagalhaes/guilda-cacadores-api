package com.guilda.cacadores.controller;

import com.guilda.cacadores.model.Monstro;
import com.guilda.cacadores.repository.MonstroRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/monstros")
public class MonstroController {

    @Autowired
    private MonstroRepository repository;

    @PostMapping
    public ResponseEntity<Monstro> criar(@Valid @RequestBody Monstro monstro) {
        return new ResponseEntity<>(repository.save(monstro), HttpStatus.CREATED);
    }

    @GetMapping
    public List<Monstro> listarTodos() {
        return repository.findAll();
    }

    @PutMapping("/{id}")
    public ResponseEntity<Monstro> atualizar(@PathVariable Long id, @Valid @RequestBody Monstro novosDados) {
        return repository.findById(id).map(monstro -> {
            monstro.setNome(novosDados.getNome());
            monstro.setRankDificuldade(novosDados.getRankDificuldade());
            monstro.setTipo(novosDados.getTipo());
            monstro.setRecompensaOuro(novosDados.getRecompensaOuro());
            return ResponseEntity.ok(repository.save(monstro));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}