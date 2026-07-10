package com.guilda.cacadores.repository;
import com.guilda.cacadores.model.Cacador;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CacadorRepository extends JpaRepository<Cacador, Long> { }