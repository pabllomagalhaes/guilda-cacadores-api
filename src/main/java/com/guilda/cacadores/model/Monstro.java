package com.guilda.cacadores.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "monstros")
public class Monstro {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "O nome do monstro é obrigatório")
    private String nome;

    @NotBlank(message = "O rank de dificuldade (Ex: S, A, B) é obrigatório")
    private String rankDificuldade;

    private String tipo;

    @PositiveOrZero(message = "A recompensa não pode ser negativa")
    private double recompensaOuro;

    // Getters e Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getRankDificuldade() { return rankDificuldade; }
    public void setRankDificuldade(String rankDificuldade) { this.rankDificuldade = rankDificuldade; }
    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }
    public double getRecompensaOuro() { return recompensaOuro; }
    public void setRecompensaOuro(double recompensaOuro) { this.recompensaOuro = recompensaOuro; }
}