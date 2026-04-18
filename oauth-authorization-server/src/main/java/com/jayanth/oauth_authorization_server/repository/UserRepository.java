package com.jayanth.oauth_authorization_server.repository;

import com.jayanth.oauth_authorization_server.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User,Long> {
    User findByEmail(String email);
}
