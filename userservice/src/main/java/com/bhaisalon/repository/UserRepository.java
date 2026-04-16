package com.bhaisalon.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bhaisalon.model.User;

public interface UserRepository extends JpaRepository<User, Long> {

}
