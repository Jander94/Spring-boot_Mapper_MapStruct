package com.jander.relacionamento_mapper.controller;

import com.jander.relacionamento_mapper.dto.PessoaFisicaDTO;
import com.jander.relacionamento_mapper.service.PessoaFisicaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pessoa")
public class PessoaFisicaController {

    @Autowired
    private PessoaFisicaService pessoaFisicaService;

    @GetMapping
    public List<PessoaFisicaDTO> buscarPessoas() {
        return pessoaFisicaService.buscarPessoas();
    }

    @PostMapping
    public PessoaFisicaDTO salvar(@RequestBody PessoaFisicaDTO pessoaDto) {
        return pessoaFisicaService.salvar(pessoaDto);
    }
}
