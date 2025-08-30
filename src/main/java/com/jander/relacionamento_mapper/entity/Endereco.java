package com.jander.relacionamento_mapper.entity;

import jakarta.persistence.*;

import java.util.List;

@Entity
public class Endereco {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column
    private String logradouro;
    @Column
    private int numero;
    @Column
    private String bairro;
    @ManyToOne
    @JoinColumn(name = "uf_id")
    private Uf uf;
    @OneToMany(mappedBy = "endereco")
    private List<PessoaFisica> pessoas;


    public Endereco() {
    }

    public Endereco(Long id, String logradouro, String bairro, Uf uf, List<PessoaFisica> pessoas) {
        this.id = id;
        this.logradouro = logradouro;
        this.bairro = bairro;
        this.uf = uf;
        this.pessoas = pessoas;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getLogradouro() {
        return logradouro;
    }

    public void setLogradouro(String logradouro) {
        this.logradouro = logradouro;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public String getBairro() {
        return bairro;
    }

    public void setBairro(String bairro) {
        this.bairro = bairro;
    }

    public Uf getUf() {
        return uf;
    }

    public void setUf(Uf uf) {
        this.uf = uf;
    }

    public List<PessoaFisica> getPessoas() {
        return pessoas;
    }

    public void setPessoas(List<PessoaFisica> pessoas) {
        this.pessoas = pessoas;
    }
}
