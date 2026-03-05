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
import com.meuPetShop.entities.Vacinação;
import com.meuPetShop.service.VacinaçãoService;

@RestController
@RequestMapping("/vacinacao")
public class VacinaçãoController {
	
private final VacinaçãoService vacinacaoService;
	
	public VacinaçãoController (VacinaçãoService vacinacaoService) {
		this.vacinacaoService = vacinacaoService;
	}
	
	@GetMapping("/")
	public ResponseEntity<List<Vacinação>> getAllVacinação() {
		List<Vacinação> vacinacoes = vacinacaoService.getAllVacinação();
		return ResponseEntity.ok(vacinacoes);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<Vacinação> getVacinaçãoById (@PathVariable Long id) {
		Vacinação vacinacao = vacinacaoService.getVacinaçãoById(id);
		if (vacinacao !=null) {
			return ResponseEntity.ok(vacinacao);
		} else {
			return ResponseEntity.notFound().build();
		}
	}
	
	@PostMapping("/")
	public ResponseEntity<Vacinação> criarVacinação (@RequestBody Vacinação vacinacao) {
		Vacinação criarVacinação = vacinacaoService.saveVacinação(vacinacao);
		return ResponseEntity.status(HttpStatus.CREATED).body(criarVacinação);
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<Vacinação> alteraVacinação (@PathVariable Long id,
			@RequestBody Vacinação vacinacao) {
		Vacinação alteraVacinação = vacinacaoService.alteraVacinação(id, vacinacao);
		if (alteraVacinação !=null) {
			return ResponseEntity.ok(alteraVacinação);
		} else {
			return ResponseEntity.notFound().build();
		}
	}
	
	@DeleteMapping ("/{id}")
	public ResponseEntity<String> deleteVacinação (@PathVariable Long id) {
		boolean deleted = vacinacaoService.deleteVacinação(id);
		if (deleted) {
			return ResponseEntity.ok().body("Usuário apagado com Sucesso!");
		} else {
			return ResponseEntity.notFound().build();
		}
	}

}
