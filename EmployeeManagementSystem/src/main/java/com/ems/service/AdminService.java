package com.ems.service;

import com.ems.entity.*;

import java.util.List;

public interface AdminService {
    Admin checkedAdminLogin(String username, String password);
    Manager addManager(Manager manager);
    List<Manager> viewAllManager();
    String deleteManager(Long id);
    List<Employee> viewAllEmployee();
    String deleteEmployee(Long id);
    Long managerCount();
    Long employeeCount();
    String assignDutyToManager(Duty duty, Long managerId);
    String assignDutyToEmployee(Duty duty, Long employeeId);
    List<Leave> viewAllLeave();
}
