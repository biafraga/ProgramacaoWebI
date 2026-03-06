package com.senac.inicial.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

@Entity
@Table(name = "usuario")
public class Usuario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "usuario_id")
    private int id;

    @Column(name = "usuario_nome", nullable = false)
    private String nome;

    @Column(name = "usuario_sobrenome", nullable = false)
    private String sobreNome;

    @Column(name = "usuario_cpf", nullable = false)
    private String cpf;

    @Column(name = "usuario_email", nullable = false)
    private String email;

    @Column(name = "usuario_status", nullable = false)
    private int status;

    @Transient
    private String usuarioProjeto;

    @ManyToOne
    @JoinColumn(name = "projeto_id", nullable = true)
    @JsonIgnore
    private Projeto projeto;

    // Getters e Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getSobreNome() { return sobreNome; }
    public void setSobreNome(String sobreNome) { this.sobreNome = sobreNome; }

    public String getCpf() { return cpf; }
    public void setCpf(String cpf) { this.cpf = cpf; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public int getStatus() { return status; }
    public void setStatus(int status) { this.status = status; }

    // Proteção contra erro de valor nulo
    public String getUsuarioProjeto() {
        return (projeto != null) ? projeto.getNome() : "Sem projeto";
    }

    public Projeto getProjeto() { return projeto; }
    public void setProjeto(Projeto projeto) { this.projeto = projeto; }
}