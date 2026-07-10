package com.guilda.cacadores.controller;

import com.guilda.cacadores.model.Missao;
import com.guilda.cacadores.repository.MissaoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/missoes")
public class MissaoController {

    @Autowired
    private MissaoRepository repository;

    @PostMapping
    public ResponseEntity<Missao> criar(@RequestBody Missao missao) {
        return new ResponseEntity<>(repository.save(missao), HttpStatus.CREATED);
    }

    @GetMapping
    public List<Missao> listarTodas() {
        return repository.findAll();
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<Missao> atualizarStatus(@PathVariable Long id, @RequestBody Missao dadosStatus) {
        return repository.findById(id).map(missao -> {
            missao.setStatus(dadosStatus.getStatus());
            return ResponseEntity.ok(repository.save(missao));
        }).orElse(ResponseEntity.notFound().build());
    }
}