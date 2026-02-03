package com.ems.repository;

import com.ems.entity.Leave;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LeaveRepository extends JpaRepository<Leave, Long> {
    List<Leave> findByEmployeeId(Long id);
    List<Leave> findByStatus(String status);
    List<Leave> findByManagerId(Long id);
}
