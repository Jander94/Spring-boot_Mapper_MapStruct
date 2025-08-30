package com.jander.relacionamento_mapper.repository;

import com.jander.relacionamento_mapper.entity.PessoaFisica;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PessoaFisicaRepository extends JpaRepository<PessoaFisica, Long> {
    List<PessoaFisica> findAllByEnderecoId(Long idEndereco);
}
