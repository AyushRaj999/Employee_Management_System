package com.ems.repository;

import com.ems.entity.Manager;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ManagerRepository extends JpaRepository<Manager, Long> {
    Manager findByUsernameAndPassword(String username, String password);

    Optional<Manager> findByUsername(String username);
//    boolean existsByUsername(String username);

    Optional<Manager> findByEmail(String email);
//    boolean existsByEmail(String email);


}
