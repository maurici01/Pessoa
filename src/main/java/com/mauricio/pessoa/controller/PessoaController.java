package com.mauricio.pessoa.controller;

import java.net.URI;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.util.UriComponentsBuilder;

import com.mauricio.pessoa.dto.request.PessoaRequestDTO;
import com.mauricio.pessoa.dto.response.PessoaResponseDTO;
import com.mauricio.pessoa.service.PessoaService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping(value = "/pessoas")
@RequiredArgsConstructor
public class PessoaController {
	
	public final PessoaService pessoaService;
	@GetMapping(value = "/{id}")
	private ResponseEntity<PessoaResponseDTO> findById(@PathVariable(name = "id") Long id) {
		return ResponseEntity.ok().body(pessoaService.findById(id));
	}
	
	@GetMapping
	public ResponseEntity<List<PessoaResponseDTO>> findAll(){
		return ResponseEntity.ok().body(pessoaService.findAll());
	}
	
	@PostMapping
	public ResponseEntity<PessoaResponseDTO> registro(@RequestBody PessoaRequestDTO pessoaRequestDTO, UriComponentsBuilder uriBuilder){
		
		PessoaResponseDTO pessoaResponseDTO = pessoaService.registro(pessoaRequestDTO);
		
		URI uri = uriBuilder.path("/pessoas/{id}").buildAndExpand(pessoaResponseDTO.getId()).toUri();
		
		return ResponseEntity.created(uri).body(pessoaResponseDTO);
	}
	
	@PutMapping(value = "/{id}")
	public ResponseEntity<PessoaResponseDTO> update(@RequestBody PessoaRequestDTO pessoaRequestDTO, @PathVariable Long id){
		return ResponseEntity.ok().body(pessoaService.update(id, pessoaRequestDTO));
	}
	
	@DeleteMapping(value = "/{id}")
	public ResponseEntity<String> delete(@PathVariable Long id){
		return ResponseEntity.ok().body(pessoaService.delete(id));
	}
}
