package com.jander.relacionamento_mapper.mapper;

import com.jander.relacionamento_mapper.dto.EnderecoDTO;
import com.jander.relacionamento_mapper.entity.Endereco;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface EnderecoMapper {

    Endereco toEntity(EnderecoDTO dto);
    EnderecoDTO toDTO(Endereco endereco);
    List<Endereco> toEntityList(List<EnderecoDTO> listDto);
    List<EnderecoDTO> toDTOList(List<Endereco> list);
}
