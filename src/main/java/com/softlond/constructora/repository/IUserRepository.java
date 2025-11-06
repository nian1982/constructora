package com.softlond.constructora.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.softlond.constructora.model.User;

public interface IUserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);
}
