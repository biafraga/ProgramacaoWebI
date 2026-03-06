package com.senac.inicial.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "projeto")
public class Projeto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "projeto_id", nullable = false)
    private int id;

    @Column(name = "projeto_nome", nullable = false)
    private String nome;

    // Ajustado para int para bater com o [int (Types#INTEGER)] do seu banco
    @Column(name = "projeto_status", nullable = false)
    private int status;

    @Transient
    private int empresaId;

    @Transient
    private String empresaNome;

    @ManyToOne
    @JoinColumn(name = "empresa_id", nullable = false)
    @JsonIgnore
    private Empresa empresa;

    // REMOVIDO o campo 'usuario' que pedia a coluna usuario_id

    @OneToMany(mappedBy = "projeto")
    private List<Usuario> usuarios;

    // Getters e Setters
    public Empresa getEmpresa() { return empresa; }
    public void setEmpresa(Empresa empresa) { this.empresa = empresa; }

    public int getStatus() { return status; }
    public void setStatus(int status) { this.status = status; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public List<Usuario> getUsuarios() { return usuarios; }
    public void setUsuarios(List<Usuario> usuarios) { this.usuarios = usuarios; }

    public int getEmpresaId() { return empresa != null ? empresa.getId() : 0; }
    public String getEmpresaNome() { return empresa != null ? empresa.getNome() : null; }
}