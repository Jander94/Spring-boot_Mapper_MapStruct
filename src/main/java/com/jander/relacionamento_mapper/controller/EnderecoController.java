package com.jander.relacionamento_mapper.controller;

import com.jander.relacionamento_mapper.dto.EnderecoComPessoasDTO;
import com.jander.relacionamento_mapper.dto.EnderecoDTO;
import com.jander.relacionamento_mapper.service.EnderecoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/endereco")
public class EnderecoController {

    @Autowired
    private EnderecoService enderecoService;

    @PostMapping
    public EnderecoDTO save(@RequestBody EnderecoDTO enderecoDTO) {
        return enderecoService.saveEndereco(enderecoDTO);
    }

    @GetMapping
    public List<EnderecoDTO> save() {
        return enderecoService.buscarTodos();
    }

    @GetMapping("/filtro")
    public EnderecoComPessoasDTO pessoasPorEndereco(@RequestParam String id_endereco) {
        return enderecoService.pessoasPorEndereco(id_endereco);
    }
}
