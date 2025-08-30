package com.jander.relacionamento_mapper.dto;

import com.jander.relacionamento_mapper.entity.Uf;

public class EnderecoDTO {
    private Long id;
    private String logradouro;
    private int numero;
    private String bairro;
    private Uf uf;

    public EnderecoDTO() {
    }

    public EnderecoDTO(Long id, String logradouro, int numero, String bairro, Uf uf) {
        this.id = id;
        this.logradouro = logradouro;
        this.numero = numero;
        this.bairro = bairro;
        this.uf = uf;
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
}
