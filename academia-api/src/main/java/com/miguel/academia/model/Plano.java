package com.miguel.academia.model;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "planos")
public class Plano {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nome;

    @Column(precision = 10, scale = 2)
    private BigDecimal mensalidade;

    private int duracaoMeses;
    private String descricao;

    public Plano() {}

    public Plano(String nome, BigDecimal mensalidade, int duracaoMeses, String descricao) {
        this.nome = nome;
        this.mensalidade = mensalidade;
        this.duracaoMeses = duracaoMeses;
        this.descricao = descricao;
    }

    public Long getId() { return id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public BigDecimal getMensalidade() { return mensalidade; }
    public void setMensalidade(BigDecimal mensalidade) { this.mensalidade = mensalidade; }
    public int getDuracaoMeses() { return duracaoMeses; }
    public void setDuracaoMeses(int duracaoMeses) { this.duracaoMeses = duracaoMeses; }
    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }
}
