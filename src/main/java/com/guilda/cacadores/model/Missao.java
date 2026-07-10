package com.guilda.cacadores.model;

import jakarta.persistence.*;

@Entity
@Table(name = "missoes")
public class Missao {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nomeMissao;

    // Relacionamento Muitos para Um (Várias missões podem ter o mesmo alvo)
    @ManyToOne
    @JoinColumn(name = "monstro_id")
    private Monstro monstroAlvo;

    // Relacionamento Muitos para Um (Um caçador pode fazer várias missões)
    @ManyToOne
    @JoinColumn(name = "cacador_id")
    private Cacador cacadorResponsavel;

    @Enumerated(EnumType.STRING)
    private StatusMissao status = StatusMissao.DISPONIVEL;

    public enum StatusMissao {
        DISPONIVEL, EM_ANDAMENTO, CONCLUIDA
    }

    // Getters e Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNomeMissao() { return nomeMissao; }
    public void setNomeMissao(String nomeMissao) { this.nomeMissao = nomeMissao; }
    public Monstro getMonstroAlvo() { return monstroAlvo; }
    public void setMonstroAlvo(Monstro monstroAlvo) { this.monstroAlvo = monstroAlvo; }
    public Cacador getCacadorResponsavel() { return cacadorResponsavel; }
    public void setCacadorResponsavel(Cacador cacadorResponsavel) { this.cacadorResponsavel = cacadorResponsavel; }
    public StatusMissao getStatus() { return status; }
    public void setStatus(StatusMissao status) { this.status = status; }
}