package com.guilda.cacadores.controller;

import com.guilda.cacadores.model.Cacador;
import com.guilda.cacadores.repository.CacadorRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cacadores")
public class CacadorController {

    @Autowired
    private CacadorRepository repository;

    // Criar (POST) -> Retorna 201 Created
    @PostMapping
    public ResponseEntity<Cacador> criar(@Valid @RequestBody Cacador cacador) {
        Cacador salvo = repository.save(cacador);
        return new ResponseEntity<>(salvo, HttpStatus.CREATED);
    }

    // Listar todos (GET) -> Retorna 200 OK
    @GetMapping
    public List<Cacador> listarTodos() {
        return repository.findAll();
    }

    // Buscar por ID (GET) -> Trata o erro de não encontrado (404)
    @GetMapping("/{id}")
    public ResponseEntity<Cacador> buscarPorId(@PathVariable Long id) {
        return repository.findById(id)
                .map(cacador -> ResponseEntity.ok(cacador))
                .orElse(ResponseEntity.notFound().build());
    }

    // Atualizar (PUT) -> Altera os dados
    @PutMapping("/{id}")
    public ResponseEntity<Cacador> atualizar(@PathVariable Long id, @Valid @RequestBody Cacador novosDados) {
        return repository.findById(id).map(cacador -> {
            cacador.setNome(novosDados.getNome());
            cacador.setClasse(novosDados.getClasse());
            cacador.setNivel(novosDados.getNivel());
            cacador.setCidadeOrigem(novosDados.getCidadeOrigem());
            return ResponseEntity.ok(repository.save(cacador));
        }).orElse(ResponseEntity.notFound().build());
    }

    // Remover (DELETE) -> Retorna 24 No Content
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}