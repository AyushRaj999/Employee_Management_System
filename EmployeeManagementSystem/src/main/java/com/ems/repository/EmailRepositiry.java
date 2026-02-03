package com.ems.repository;

import com.ems.entity.Email;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmailRepositiry extends JpaRepository<Email, Long> {
}
