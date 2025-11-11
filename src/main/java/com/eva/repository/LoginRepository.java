package com.eva.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.eva.entities.Login;

public interface LoginRepository extends JpaRepository<Login, Long>{
	
	 Login findByUsername(String username);

}
