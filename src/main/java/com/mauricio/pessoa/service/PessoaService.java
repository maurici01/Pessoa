package com.mauricio.pessoa.service;

import java.util.List;

import com.mauricio.pessoa.dto.request.PessoaRequestDTO;
import com.mauricio.pessoa.dto.response.PessoaResponseDTO;

public interface PessoaService {
	
	PessoaResponseDTO findById(Long id);
	
	List<PessoaResponseDTO> findAll();
	
	PessoaResponseDTO registro(PessoaRequestDTO pessoaDTO);
	
	PessoaResponseDTO update( Long id, PessoaRequestDTO pessoaDTO);
	
	String delete(Long id);
}
