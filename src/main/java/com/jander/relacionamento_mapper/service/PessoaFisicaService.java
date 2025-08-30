package com.jander.relacionamento_mapper.service;

import com.jander.relacionamento_mapper.dto.PessoaFisicaDTO;
import com.jander.relacionamento_mapper.entity.PessoaFisica;
import com.jander.relacionamento_mapper.mapper.PessoaFisicaMapper;
import com.jander.relacionamento_mapper.repository.PessoaFisicaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PessoaFisicaService {

    @Autowired
    private PessoaFisicaRepository pessoaFisicaRepository;
    @Autowired
    private PessoaFisicaMapper pessoaMapper;

    public List<PessoaFisicaDTO> buscarPessoas() {
        List<PessoaFisica> pessoas = pessoaFisicaRepository.findAll();
        return pessoaMapper.toDTOList(pessoas);
    }

    public PessoaFisicaDTO salvar(PessoaFisicaDTO pessoaDto) {
        PessoaFisica pessoa = pessoaMapper.toEntity(pessoaDto);
        PessoaFisica save = pessoaFisicaRepository.save(pessoa);
        return pessoaMapper.toDTO(save);
    }
}
