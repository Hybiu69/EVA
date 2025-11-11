package com.eva.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.eva.entities.Postagem;
import com.eva.repository.PostagemRepository;

@Service
public class PostagemService {
	
	private final PostagemRepository postagemRepository;
	
	@Autowired
	public PostagemService(PostagemRepository postagemRepository) {
		this.postagemRepository = postagemRepository;
	}
	
	public List<Postagem> getAllPostagens() {
		return postagemRepository.findAll();
	}
	
	public Postagem getPostagemById(Long id) {
		Optional<Postagem> postagem = postagemRepository.findById(id);
		return postagem.orElse(null);
	}
	
	public Postagem salvarPostagem(Postagem postagem) {
		return postagemRepository.save(postagem);
	}
	
	public Postagem updatePostagem(Long id, Postagem updatedPostagem) {
		Optional<Postagem> existingPostagem = postagemRepository.findById(id);
		if (existingPostagem.isPresent()) {
			updatedPostagem.setId(id);
			return postagemRepository.save(updatedPostagem);
		}
		return null;
	}
	
	public boolean deletePostagem(Long id) {
		Optional<Postagem> existingPostagem = postagemRepository.findById(id);
		if (existingPostagem.isPresent()) {
			postagemRepository.deleteById(id);
			return true;
		}
		return false;
	}
}
