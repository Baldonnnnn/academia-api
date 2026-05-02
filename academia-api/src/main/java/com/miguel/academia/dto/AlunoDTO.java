package com.miguel.academia.dto;

import com.miguel.academia.model.Aluno;
import java.math.BigDecimal;
import java.time.LocalDate;

public class AlunoDTO {
    private Long id;
    private String nome;
    private String email;
    private String telefone;
    private LocalDate dataNascimento;
    private int idade;
    private Aluno.StatusAluno status;
    private String planoNome;
    private BigDecimal mensalidade;
    private LocalDate dataVencimento;
    private boolean vencido;

    public AlunoDTO() {}
    public AlunoDTO(Aluno a) {
        this.id = a.getId();
        this.nome = a.getNome();
        this.email = a.getEmail();
        this.telefone = a.getTelefone();
        this.dataNascimento = a.getDataNascimento();
        this.idade = a.getIdade();
        this.status = a.getStatus();
        this.planoNome = a.getPlano() != null ? a.getPlano().getNome() : null;
        this.mensalidade = a.getPlano() != null ? a.getPlano().getMensalidade() : null;
        this.dataVencimento = a.getDataVencimento();
        this.vencido = a.isVencido();
    }

    public Long getId() { return id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getTelefone() { return telefone; }
    public void setTelefone(String telefone) { this.telefone = telefone; }
    public LocalDate getDataNascimento() { return dataNascimento; }
    public void setDataNascimento(LocalDate dataNascimento) { this.dataNascimento = dataNascimento; }
    public int getIdade() { return idade; }
    public Aluno.StatusAluno getStatus() { return status; }
    public void setStatus(Aluno.StatusAluno status) { this.status = status; }
    public String getPlanoNome() { return planoNome; }
    public Long getPlanoId() { return null; }
    public void setPlanoId(Long planoId) {}
    public BigDecimal getMensalidade() { return mensalidade; }
    public LocalDate getDataVencimento() { return dataVencimento; }
    public boolean isVencido() { return vencido; }
}
