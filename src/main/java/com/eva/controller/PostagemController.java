package com.eva.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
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

import com.eva.entities.Postagem;
import com.eva.service.PostagemService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@Tag(name="Módulo Postagem",description="API DE CONTROLE DE POSTAGENS")
@RestController
@RequestMapping(value = "/postagens")
public class PostagemController {

	private final PostagemService postagemService;

	@Autowired
	public PostagemController(PostagemService postagemService) {
		this.postagemService = postagemService;
	}
	@Operation(summary="Localizar postagem por ID")
	@GetMapping("/{id}")
	public ResponseEntity<Postagem> buscaPostagemPorId(@PathVariable Long id) {
		Postagem postagem = postagemService.getPostagemById(id);
		if (postagem != null) {
			return ResponseEntity.ok(postagem);
		} else {
			return ResponseEntity.notFound().build();
		}
	}
	@Operation(summary="Buscar todas as postagens")
	@GetMapping("/")
	public ResponseEntity<List<Postagem>> buscaTodasPostagens() {
		List<Postagem> postagens = postagemService.getAllPostagens();
		return ResponseEntity.ok(postagens);
	}
	@Operation(summary="Inserir uma postagem")
	@PostMapping("/")
	public ResponseEntity<Postagem> salvaPostagem(@RequestBody @Valid Postagem postagem) {
		Postagem salvaPostagem = postagemService.salvarPostagem(postagem);
		return ResponseEntity.status(HttpStatus.CREATED).body(salvaPostagem);
	}
	@Operation(summary="Atualizar uma postagem por ID")
	@PutMapping("/{id}")
	public ResponseEntity<Postagem> alteraPostagem(@PathVariable Long id, @RequestBody @Valid Postagem postagem) {
		Postagem postagemAtualizada = postagemService.updatePostagem(id, postagem);
		if (postagemAtualizada != null) {
			return ResponseEntity.ok(postagemAtualizada);
		} else {
			return ResponseEntity.notFound().build();
		}
	}
	@Operation(summary="Deletar uma postagem por ID")
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> apagaPostagem(@PathVariable Long id) {
		boolean apagou = postagemService.deletePostagem(id);
		if (apagou) {
			return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
		} else {
			return ResponseEntity.notFound().build();
		}
	}
}
