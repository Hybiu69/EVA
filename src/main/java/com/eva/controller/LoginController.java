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

import com.eva.entities.Login;
import com.eva.service.LoginService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@Tag(name = "Módulo Usuários", description = "API DE CONTROLE DE USUÁRIOS")
@RestController
@RequestMapping(value = "/users")
public class LoginController {
	private final LoginService loginService;

	@Autowired
	public LoginController(LoginService loginService) {
		this.loginService = loginService;
	}

	@Operation(summary = "Localizar usuário por ID")
	@GetMapping("{id}")
	public ResponseEntity<Login> buscaLoginContronlId(@PathVariable Long id) {
		Login login = loginService.getLoginById(id);
		if (login != null) {
			return ResponseEntity.ok(login);

		} else {
			return ResponseEntity.notFound().build();
		}
	}

	@Operation(summary = "Autorização de login")
	@PostMapping("/auth")
	public ResponseEntity<Login> authenticate(@RequestBody Login loginDetails) {
		Login authenticatedUser = loginService.authenticate(loginDetails.getUsername(), loginDetails.getPassword());

		if (authenticatedUser != null) {
			// Retorna 200 OK com os dados do usuário (sem a senha)
			authenticatedUser.setPassword(null); // Nunca retorne a senha para o front-end
			return ResponseEntity.ok(authenticatedUser);
		}
		// Retorna 401 Unauthorized se as credenciais estiverem incorretas
		return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
	}
	
	@Operation(summary="Buscar todos usuários")
	@GetMapping("/")
	public ResponseEntity<List<Login>> buscaTodosLoginsControl() {
		List<Login> Logins = loginService.getAllLogins();
		return ResponseEntity.ok(Logins);
	}
	@Operation(summary="Registrar usuário")
	@PostMapping("/register")
	public ResponseEntity<Login> salvaLoginsControl(@RequestBody @Valid Login login) {
		Login salvaLogin = loginService.salvarLogin(login);
		return ResponseEntity.status(HttpStatus.CREATED).body(salvaLogin);
	}
	
	@Operation(summary="Atualizar usuário por ID")
	@PutMapping("/{id}")
	public ResponseEntity<Login> alteraLoginControl(@PathVariable Long id, @RequestBody @Valid Login login) {
		Login alteraLogin = loginService.updateLogin(id, login);
		if (alteraLogin != null) {
			return ResponseEntity.ok(login);
		} else {
			return ResponseEntity.notFound().build();
		}
	}
	@Operation(summary="Deletar usuário por ID")
	@DeleteMapping("/{id}")
	public ResponseEntity<Login> apagaLoginControl(@PathVariable Long id) {
		boolean apagar = loginService.deleteLogin(id);
		if (apagar) {
			return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
		} else {
			return ResponseEntity.notFound().build();
		}
	}

}