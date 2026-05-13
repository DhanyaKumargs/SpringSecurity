package com.example.springsecurity.Repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.springsecurity.model.User;


public interface UserRepo extends JpaRepository<User, Integer>{
	User findByUserName(String name);
}
