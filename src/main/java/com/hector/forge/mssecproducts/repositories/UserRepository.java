package com.hector.forge.mssecproducts.repositories;

import com.hector.forge.mssecproducts.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);

    // JPQL : SELECT u FROM User u WHERE u.isActive = true
    List<User> findAllByIsActiveTrue();
}
