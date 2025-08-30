package com.jander.relacionamento_mapper.service;

import com.jander.relacionamento_mapper.dto.EnderecoComPessoasDTO;
import com.jander.relacionamento_mapper.dto.EnderecoDTO;
import com.jander.relacionamento_mapper.entity.Endereco;
import com.jander.relacionamento_mapper.entity.PessoaFisica;
import com.jander.relacionamento_mapper.mapper.EnderecoComPessoasMapper;
import com.jander.relacionamento_mapper.mapper.EnderecoMapper;
import com.jander.relacionamento_mapper.mapper.PessoaFisicaMapper;
import com.jander.relacionamento_mapper.repository.EnderecoRepository;
import com.jander.relacionamento_mapper.repository.PessoaFisicaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EnderecoService {

    private final EnderecoRepository enderecoRepository;
    private final PessoaFisicaRepository pessoaFisicaRepository;
    private final EnderecoMapper enderecoMapper;
    private final PessoaFisicaMapper pessoaFisicaMapper;
    private final EnderecoComPessoasMapper enderecoComPessoasMapper;

    public EnderecoService(EnderecoRepository enderecoRepository, PessoaFisicaRepository pessoaFisicaRepository, EnderecoMapper enderecoMapper, PessoaFisicaMapper pessoaFisicaMapper, EnderecoComPessoasMapper enderecoComPessoasMapper) {
        this.enderecoRepository = enderecoRepository;
        this.pessoaFisicaRepository = pessoaFisicaRepository;
        this.enderecoMapper = enderecoMapper;
        this.pessoaFisicaMapper = pessoaFisicaMapper;
        this.enderecoComPessoasMapper = enderecoComPessoasMapper;
    }


    public EnderecoDTO saveEndereco(EnderecoDTO enderecoDTO) {
        Endereco endereco = enderecoMapper.toEntity(enderecoDTO);
        Endereco salvo = enderecoRepository.save(endereco);
        return enderecoMapper.toDTO(salvo);
    }

    public List<EnderecoDTO> buscarTodos() {
        List<Endereco> enderecos = enderecoRepository.findAll();
        return enderecoMapper.toDTOList(enderecos);
    }

    public EnderecoComPessoasDTO pessoasPorEndereco(String idEndereco) {
        List<PessoaFisica> pessoas = pessoaFisicaRepository.findAllByEnderecoId(Long.valueOf(idEndereco));
        Endereco endereco = enderecoRepository.findById(Long.valueOf(idEndereco)).get();
//        EnderecoComPessoasDTO enderecoRetornar = new EnderecoComPessoasDTO(
//                endereco.getId(), endereco.getLogradouro(),
//                endereco.getNumero(), endereco.getBairro(),
//                endereco.getUf(), pessoaFisicaMapper.toDTOList(pessoas));

        return enderecoComPessoasMapper.toDto(endereco, pessoas);
    }
}
