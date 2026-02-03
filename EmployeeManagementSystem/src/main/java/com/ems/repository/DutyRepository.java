package com.ems.repository;

import com.ems.entity.Duty;
import com.ems.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DutyRepository extends JpaRepository<Duty, Long> {
    List<Duty> findByEmployee(Employee employee);
    List<Duty> findByEmployeeId(Long id);
    List<Duty> findByAssignedByManager(Long id);
    List<Duty> findByAssignedByAdmin(Long id);
}
