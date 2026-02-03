package com.ems.repository;

import com.ems.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    Optional<Employee> findByUsernameOrEmailAndPassword(String name, String username, String password);

    Optional<Employee> findByUsername(String username);

    Optional<Employee> findByEmail(String email);
}
