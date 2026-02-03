package com.ems.service;

import com.ems.entity.Duty;
import com.ems.entity.Employee;
import com.ems.entity.Manager;
import com.ems.entity.ResetToken;
import com.ems.repository.DutyRepository;
import com.ems.repository.EmployeeRepository;
import com.ems.repository.ResetTokenRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.*;

@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final DutyRepository dutyRepository;
    private final ResetTokenRepository resetTokenRepository;
    private ResetToken resetToken;

    @Override
    public Employee checkEmployeeLogin(String identifier, String password) {
        return employeeRepository
                .findByUsernameOrEmailAndPassword(identifier, identifier, password)
                .orElse(null);
    }


    @Override
    public String registerEmployee(Employee employee) {
        employeeRepository.save(employee);
        return "Employee Register Successfully";
    }

    @Override
    public String updateEmployeeProfile(Employee employee) {
        employeeRepository.save(employee);
        return "Employee Update Successfully";
    }

    @Override
    public Employee findEmployeeById(Long id) {
        return employeeRepository.findById(id)
                .orElseThrow(()->new RuntimeException("Employee is not found with id :"+id));
    }

    @Override
    public Employee findEmployeeByUsername(String username) {
        return employeeRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Employee not found with username: " + username));
    }

    @Override
    public Employee findEmployeeByEmail(String email) {
        return employeeRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Employee not found with email: " + email));
    }


    @Override
    public List<Employee> viewAllEmployee() {
        return employeeRepository.findAll();
    }

    @Override
    public String updateAccountStatus(Long id, String status) {
        if(!status.equalsIgnoreCase("ACTIVE")
        && !status.equalsIgnoreCase("BLOCK")
        && !status.equalsIgnoreCase("PENDING")){
            throw new RuntimeException("Invalid Status");
        }
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(()->new RuntimeException("Id not found"));
        employee.setAccountStatus(status.toUpperCase());
        employeeRepository.save(employee);
        return "Status update successfully";
    }

    @Override
    public List<Duty> viewAssignedDuties(Long id) {
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(()->new RuntimeException("Id not found"));
        if(employee!=null){
            return dutyRepository.findByEmployee(employee);
        }
        return Collections.emptyList();
    }

    @Override
    public String generateResetToken(String email) {
        Optional<Employee> optional = employeeRepository.findByEmail(email);
        if(optional.isPresent()){
            String token = UUID.randomUUID().toString();
            resetToken.setToken(token);
            resetToken.setEmail(email);
            resetToken.setCreatedAt(LocalDateTime.now());
            resetToken.setExpiredAt(LocalDateTime.now().plusMinutes(2));

            resetTokenRepository.save(resetToken);
            return token;
        }
        return null;
    }

    @Override
    public boolean validateResetToken(String token) {
        Optional<ResetToken> optional = resetTokenRepository.findByToken(token);
        return optional.isPresent() && !isTokenExpire(token);
    }

    @Override
    public boolean changePassword(Employee employee, String oldPassword, String newPassword) {
        if(employee.getPassword().equals(oldPassword)){
            employee.setPassword(newPassword);
            employeeRepository.save(employee);
            return true;
        }
        return false;
    }

    @Override
    public void updatePassword(String token, String newPassword) {

        ResetToken resetToken = resetTokenRepository.findByToken(token)
                .orElseThrow(() -> new RuntimeException("Invalid token"));

        if (resetToken.getExpiredAt().isBefore(LocalDateTime.now())) {
            throw new RuntimeException("Token expired");
        }

        Employee employee = employeeRepository.findByEmail(resetToken.getEmail())
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        employee.setPassword(newPassword);
        employeeRepository.save(employee);

        resetTokenRepository.delete(resetToken);
    }


    @Override
    public void deleteResetToken(String token) {
        resetTokenRepository.deleteByToken(token);
    }

    @Override
    public boolean isTokenExpire(String token) {
        Optional<ResetToken> optional = resetTokenRepository.findByToken(token);
        if(optional.isPresent()){
            return optional.get().getExpiredAt().isBefore(LocalDateTime.now());
        }
        return true;
    }
}
