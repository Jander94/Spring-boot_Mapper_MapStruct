package com.jander.relacionamento_mapper.dto;

import com.jander.relacionamento_mapper.entity.Uf;

import java.util.List;

public class EnderecoComPessoasDTO {
    private Long id;
    private String logradouro;
    private int numero;
    private String bairro;
    private Uf uf;
    List<PessoaFisicaDTO> pessoas;

    public EnderecoComPessoasDTO() {
    }

    public EnderecoComPessoasDTO(Long id, String logradouro, int numero, String bairro, Uf uf, List<PessoaFisicaDTO> pessoas) {
        this.id = id;
        this.logradouro = logradouro;
        this.numero = numero;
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

    public List<PessoaFisicaDTO> getPessoas() {
        return pessoas;
    }

    public void setPessoas(List<PessoaFisicaDTO> pessoas) {
        this.pessoas = pessoas;
    }
}
