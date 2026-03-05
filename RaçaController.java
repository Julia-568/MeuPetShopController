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

import com.meuPetShop.entities.Raça;
import com.meuPetShop.service.RaçaService;

@RestController
@RequestMapping("/raca")
public class RaçaController {
	
	private final RaçaService racaService;
	
	public RaçaController (RaçaService racaService) {
		this.racaService = racaService;
	}
	
	@GetMapping
	public ResponseEntity<List<Raça>> getAllRaça() {
		List<Raça> racas = racaService.getAllRaça();
		return ResponseEntity.ok(racas);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<Raça> getRaçaById (@PathVariable Long id) {
		Raça raca = racaService.getRaçaById(id);
		if (raca !=null) {
			return ResponseEntity.ok(raca);
		} else {
			return ResponseEntity.notFound().build();
		}
	}
	
	@PostMapping("/")
	public ResponseEntity<Raça> criarRaça (@RequestBody Raça raca) {
		Raça criarRaça = racaService.saveRaça(raca);
		return ResponseEntity.status(HttpStatus.CREATED).body(criarRaça);
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<Raça> alteraRaça (@PathVariable Long id,
			@RequestBody Raça raca) {
		Raça alteraRaça = racaService.alteraRaça(id, raca);
		if (alteraRaça !=null) {
			return ResponseEntity.ok(alteraRaça);
		} else {
			return ResponseEntity.notFound().build();
		}
	}
	
	@DeleteMapping("/")
	public ResponseEntity<String> deleteRaça (@PathVariable Long id) {
		boolean deleted = racaService.deleteRaça(id);
		if (deleted) {
			return ResponseEntity.ok().body("Usuário apagado com Sucesso!");
		} else {
			return ResponseEntity.notFound().build();
		}
	}
}
