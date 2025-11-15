package com.mauricio.pessoa.util;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import com.mauricio.pessoa.dto.request.PessoaRequestDTO;
import com.mauricio.pessoa.dto.response.PessoaResponseDTO;
import com.mauricio.pessoa.entity.Pessoa;

@Component
public class PessoaMapper {

	public Pessoa toPessoa(PessoaRequestDTO pessoaDto) {
	    
	    return Pessoa.builder()
	    		.nome(pessoaDto.getNome())   // Pega o nome do DTO
	    		.cpf(pessoaDto.getCpf()) 	 // Pega o CPF do DTO
	    		.idade(pessoaDto.getIdade()) // Pega a idade do DTO
	    		.build();                    // Constrói o objeto Pessoa com esses dados
	}
	
	public PessoaResponseDTO toPessoaDTO(Pessoa pessoa) {
		return new PessoaResponseDTO(pessoa);
	}
	
	public List<PessoaResponseDTO> toPessoasDTO(List<Pessoa> listaPessoas){//convertendo uma list de pessoas para uma lista de pessoasResponseDTO
		return listaPessoas.stream().map(PessoaResponseDTO::new).collect(Collectors.toList());
	}
	
	public void updatePessoaData(Pessoa pessoa, PessoaRequestDTO pessoaDto) {
		pessoa.setNome(pessoaDto.getNome());
		pessoa.setCpf(pessoaDto.getCpf());
		pessoa.setIdade(pessoaDto.getIdade());
	}
}
