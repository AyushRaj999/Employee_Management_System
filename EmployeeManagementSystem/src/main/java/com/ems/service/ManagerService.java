package com.ems.service;

import com.ems.entity.Employee;
import com.ems.entity.Manager;

import java.util.List;

public interface ManagerService {

    Manager checkManagerLogin(String username, String password);
    Manager findManagerById(Long id);
    Manager findManagerByUserName(String username);
    Manager findManagerByEmail(String email);
    List<Manager> viewAllManager();
    List<Employee> viewAllEmployee();
    String updateEmployeeAccountStatus(Long employeeId, String status);

    String generateResetToken(String email);
    boolean validateResetToken(String token);
    boolean changePassword(Manager manager, String oldPassword, String newPassword);
    void updatePassword(String token, String newPassword);
    void deleteResetToken(String token);
    boolean isTokenExpire(String token);
}
