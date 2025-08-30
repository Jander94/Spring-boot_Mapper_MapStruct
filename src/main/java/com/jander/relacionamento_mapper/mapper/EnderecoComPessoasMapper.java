package com.jander.relacionamento_mapper.mapper;

import com.jander.relacionamento_mapper.dto.EnderecoComPessoasDTO;
import com.jander.relacionamento_mapper.entity.Endereco;
import com.jander.relacionamento_mapper.entity.PessoaFisica;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface EnderecoComPessoasMapper {

    EnderecoComPessoasDTO toDto(Endereco endereco, List<PessoaFisica> pessoas);
}
