package com.nihongopuq.identity_server.repository.auth;


import com.nihongopuq.identity_server.entity.auth.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AuthUserRepository extends JpaRepository<User, String> {
    Optional<User> findByUsername(String username);
}