package com.eva.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.eva.entities.Login;
import com.eva.repository.LoginRepository;

@Service
public class LoginService {
	
	private final LoginRepository loginRepository;
	
	@Autowired
	public LoginService(LoginRepository loginRepository) {
		this.loginRepository = loginRepository;
	}
	
	public List<Login> getAllLogins() {
		return loginRepository.findAll();
	}
	
	public Login getLoginById(Long id) {
		Optional<Login> login = loginRepository.findById(id);
		return login.orElse(null);
	}
	
	public Login salvarLogin(Login login) {
		return loginRepository.save(login);
	}
	
	public Login updateLogin(Long id, Login updatedLogin) {
		Optional<Login> existingLogin = loginRepository.findById(id);
		if (existingLogin.isPresent()) {
			updatedLogin.setId(id);
			return loginRepository.save(updatedLogin);
		}
		return null;
	}
	
	public boolean deleteLogin(Long id) {
		Optional<Login> existingLogin = loginRepository.findById(id);
		if (existingLogin.isPresent() ) {
			loginRepository.deleteById(id);
			return true;
		}
		return false;
	}
	
    public Login authenticate(String username, String password) {
        Login user = loginRepository.findByUsername(username);

        // Verifica se o usuário existe e se a senha corresponde
        if (user != null && user.getPassword().equals(password)) {
            // IMPORTANTE: Em um projeto real, você usaria um comparador de hash de senhas aqui.
            return user;
        }
        // Retorna null se a autenticação falhar
        return null;
    }

}


