package com.crudSpring.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.crudSpring.model.User;

public interface UserRepository extends JpaRepository<User,Long>{

}
