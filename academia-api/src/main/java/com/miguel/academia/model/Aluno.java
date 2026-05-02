package com.miguel.academia.model;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Period;

@Entity
@Table(name = "alunos")
public class Aluno {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nome;

    @Column(unique = true)
    private String email;

    private String telefone;
    private LocalDate dataNascimento;

    @Enumerated(EnumType.STRING)
    private StatusAluno status = StatusAluno.ATIVO;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "plano_id")
    private Plano plano;

    private LocalDate dataVencimento;

    @Column(updatable = false)
    private LocalDateTime matriculadoEm;

    @PrePersist
    protected void onCreate() {
        matriculadoEm = LocalDateTime.now();
        if (plano != null) dataVencimento = LocalDate.now().plusMonths(plano.getDuracaoMeses());
    }

    public enum StatusAluno { ATIVO, INATIVO, SUSPENSO }

    public Aluno() {}

    public Aluno(String nome, String email, String telefone, LocalDate dataNascimento, Plano plano) {
        this.nome = nome;
        this.email = email;
        this.telefone = telefone;
        this.dataNascimento = dataNascimento;
        this.plano = plano;
    }

    public int getIdade() {
        return dataNascimento != null ? Period.between(dataNascimento, LocalDate.now()).getYears() : 0;
    }

    public boolean isVencido() {
        return dataVencimento != null && LocalDate.now().isAfter(dataVencimento);
    }

    public Long getId() { return id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getTelefone() { return telefone; }
    public void setTelefone(String telefone) { this.telefone = telefone; }
    public LocalDate getDataNascimento() { return dataNascimento; }
    public void setDataNascimento(LocalDate d) { this.dataNascimento = d; }
    public StatusAluno getStatus() { return status; }
    public void setStatus(StatusAluno status) { this.status = status; }
    public Plano getPlano() { return plano; }
    public void setPlano(Plano plano) { this.plano = plano; }
    public LocalDate getDataVencimento() { return dataVencimento; }
    public void setDataVencimento(LocalDate dataVencimento) { this.dataVencimento = dataVencimento; }
    public LocalDateTime getMatriculadoEm() { return matriculadoEm; }
}
