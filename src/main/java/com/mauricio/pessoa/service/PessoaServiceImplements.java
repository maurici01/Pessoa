package com.mauricio.pessoa.service;

import java.util.List;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

import com.mauricio.pessoa.dto.request.PessoaRequestDTO;
import com.mauricio.pessoa.dto.response.PessoaResponseDTO;
import com.mauricio.pessoa.entity.Pessoa;
import com.mauricio.pessoa.repository.PessoaRepository;
import com.mauricio.pessoa.util.PessoaMapper;

import lombok.RequiredArgsConstructor;

@Service
@Primary
@RequiredArgsConstructor
public class PessoaServiceImplements implements PessoaService {
	
	private final PessoaRepository pessoaRepository;
	
	private final PessoaMapper pessoaMapper;

	@Override
	public PessoaResponseDTO findById(Long id) {
		//vai retornar o id do usuario que eu passei na requisição
		return pessoaMapper.toPessoaDTO(returnPessoa(id));
		
	}

	@Override
	public List<PessoaResponseDTO> findAll() {
		//retorna todos os usuarios
		return pessoaMapper.toPessoasDTO(pessoaRepository.findAll());
		
	}

	@Override
	public PessoaResponseDTO registro(PessoaRequestDTO pessoaDTO) {
		// Registrar o usuario/pessoa
		Pessoa pessoa = pessoaMapper.toPessoa(pessoaDTO);
		return pessoaMapper.toPessoaDTO(pessoaRepository.save(pessoa));
	}

	@Override
	public PessoaResponseDTO update(Long id,PessoaRequestDTO pessoaRequestDTO) {
		// Atualizar os dados da pessoa/usuario
		Pessoa pessoa = returnPessoa(id);
		pessoaMapper.updatePessoaData(pessoa, pessoaRequestDTO);
		return pessoaMapper.toPessoaDTO(pessoaRepository.save(pessoa));
	}

	@Override
	public String delete(Long id) {
		//deletar o usuario 
		pessoaRepository.deleteById(id);
		return "Id da pessoa deletada: " + id;
	}

	private Pessoa returnPessoa(Long id) {
		return pessoaRepository.findById(id).orElseThrow(()-> new RuntimeException("Esta pessoa não existe no banco"));
	}
}
