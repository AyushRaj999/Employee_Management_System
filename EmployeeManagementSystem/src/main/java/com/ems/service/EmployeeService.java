package com.ems.service;

import com.ems.entity.Duty;
import com.ems.entity.Employee;

import java.util.List;

public interface EmployeeService {
    Employee checkEmployeeLogin(String name, String password);
    String registerEmployee(Employee employee);
    String updateEmployeeProfile(Employee employee);
    Employee findEmployeeById(Long id);
    Employee findEmployeeByUsername(String username);
    Employee findEmployeeByEmail(String email);
    List<Employee> viewAllEmployee();

    String updateAccountStatus(Long id, String status);
    List<Duty> viewAssignedDuties(Long id);

    String generateResetToken(String email);
    boolean validateResetToken(String token);
    boolean changePassword(Employee employee, String oldPassword, String newPassword);
    void updatePassword(String token, String newPassword);
    void deleteResetToken(String token);
    boolean isTokenExpire(String token);


}
