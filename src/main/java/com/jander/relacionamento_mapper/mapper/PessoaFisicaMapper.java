package com.jander.relacionamento_mapper.mapper;

import com.jander.relacionamento_mapper.dto.PessoaFisicaDTO;
import com.jander.relacionamento_mapper.entity.PessoaFisica;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring", uses = {EnderecoMapper.class})
public interface PessoaFisicaMapper {

    PessoaFisica toEntity(PessoaFisicaDTO dto);
    PessoaFisicaDTO toDTO(PessoaFisica pessoaFisica);
    List<PessoaFisica> toEntityList(List<PessoaFisicaDTO> dtoList);
    List<PessoaFisicaDTO> toDTOList(List<PessoaFisica> pessoaFisicaList);
}
