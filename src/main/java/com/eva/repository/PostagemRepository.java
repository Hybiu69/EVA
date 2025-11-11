package com.eva.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.eva.entities.Postagem;

public interface PostagemRepository extends JpaRepository<Postagem,Long> {

}
