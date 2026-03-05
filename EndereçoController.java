package com.meuPetShop.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.meuPetShop.entities.Endereço;
import com.meuPetShop.service.EndereçoService;

@RestController
@RequestMapping("/endereco")
public class EndereçoController {
	
	private final EndereçoService enderecoService;
	
	public EndereçoController (EndereçoService enderecoService) {
		this.enderecoService = enderecoService;
	}
	
	@GetMapping("/")
	public ResponseEntity<List<Endereço>> getAllEndereço() {
		List<Endereço> enderecos = enderecoService.getAllEndereço();
		return ResponseEntity.ok(enderecos);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<Endereço> getEndereçoById(@PathVariable Long id) {
		Endereço endereco = enderecoService.getEndereçoById(id);
		if(endereco !=null) {
			return ResponseEntity.ok(endereco);
		} else {
			return ResponseEntity.notFound().build();
		}
	}
	
	@PostMapping("/")
	public ResponseEntity<Endereço> criarEndereço(@RequestBody Endereço endereco) {
		Endereço criarEndereço = enderecoService.saveEndereço(endereco);
		return ResponseEntity.status(HttpStatus.CREATED).body(criarEndereço);
	}
	
	@PutMapping("/")
	public ResponseEntity<Endereço> alteraEndereço(@PathVariable Long id,
			@RequestBody Endereço endereco) {
		Endereço alteraEndereço = enderecoService.alteraEndereço(id, endereco);
		if (alteraEndereço !=null) {
			return ResponseEntity.ok(alteraEndereço);
		} else {
			return ResponseEntity.notFound().build();
		}
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<String> deleteEndereço (@PathVariable Long id) {
		boolean deleted = enderecoService.deleteEndereço(id);
		if (deleted) {
			return ResponseEntity.ok().body("Usuário apagado com Sucesso!");
		} else {
			return ResponseEntity.notFound().build();
		}
	}
}
