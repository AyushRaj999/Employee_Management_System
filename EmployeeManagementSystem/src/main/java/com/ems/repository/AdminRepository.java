package com.ems.repository;


import com.ems.entity.Admin;
import com.ems.entity.Manager;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AdminRepository extends JpaRepository<Admin, Long> {
    Admin findByUsernameAndPassword(String username, String password);
//    Manager createManager(Manager manager);
    Optional<Admin> findByUsernameOrEmailAndPassword(
        String username,
        String email,
        String password
    );

}
