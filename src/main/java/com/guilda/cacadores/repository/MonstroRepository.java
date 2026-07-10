package com.guilda.cacadores.repository;

import com.guilda.cacadores.model.Monstro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MonstroRepository extends JpaRepository<Monstro, Long> {
}