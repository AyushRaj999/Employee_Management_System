package com.ems.service;

import com.ems.entity.Employee;
import com.ems.entity.Manager;
import com.ems.entity.ResetToken;
import com.ems.repository.EmployeeRepository;
import com.ems.repository.ManagerRepository;
import com.ems.repository.ResetTokenRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ManagerServiceImpl implements ManagerService {

    private final ManagerRepository managerRepository;
    private final EmployeeRepository employeeRepository;
    private final ResetTokenRepository resetTokenRepository;

    @Override
    public Manager checkManagerLogin(String username, String password) {
        return managerRepository.findByUsernameAndPassword(username, password);
    }

    @Override
    public Manager findManagerById(Long id) {
        return managerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Manager not found"));
    }

    @Override
    public Manager findManagerByUserName(String username) {
        return managerRepository.findByUsername(username)
                .orElseThrow(() ->
                        new RuntimeException("User not exists with username: " + username));
    }

    @Override
    public Manager findManagerByEmail(String email) {
        return managerRepository.findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("User not exists with email: " + email));
    }

    @Override
    public List<Manager> viewAllManager() {
        return managerRepository.findAll();
    }

    @Override
    public List<Employee> viewAllEmployee() {
        return employeeRepository.findAll();
    }

    @Override
    public String updateEmployeeAccountStatus(Long employeeId, String status) {

        if (!status.equalsIgnoreCase("ACTIVE")
                && !status.equalsIgnoreCase("INACTIVE")
                && !status.equalsIgnoreCase("BLOCKED")) {
            throw new RuntimeException("Invalid Status");
        }

        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() ->
                        new RuntimeException("Employee not found with id: " + employeeId));

        employee.setAccountStatus(status.toUpperCase());
        employeeRepository.save(employee);

        return "Employee status updated successfully";
    }

    // ✅ FIXED
    @Override
    public String generateResetToken(String email) {

        Manager manager = managerRepository.findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("Manager not found with email"));

        ResetToken resetToken = new ResetToken();   // ✅ NEW OBJECT
        resetToken.setEmail(email);
        resetToken.setToken(UUID.randomUUID().toString());
        resetToken.setCreatedAt(LocalDateTime.now());
        resetToken.setExpiredAt(LocalDateTime.now().plusMinutes(2));

        resetTokenRepository.save(resetToken);
        return resetToken.getToken();
    }

    @Override
    public boolean validateResetToken(String token) {
        return resetTokenRepository.findByToken(token)
                .filter(rt -> rt.getExpiredAt().isAfter(LocalDateTime.now()))
                .isPresent();
    }

    @Override
    public boolean changePassword(Manager manager, String oldPassword, String newPassword) {
        if(manager.getPassword().equals(oldPassword)){
            manager.setPassword(newPassword);
            managerRepository.save(manager);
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

        Manager manager = managerRepository.findByEmail(resetToken.getEmail())
                .orElseThrow(() -> new RuntimeException("Manager not found"));

        manager.setPassword(newPassword);
        managerRepository.save(manager);

        resetTokenRepository.delete(resetToken);
    }

    @Override
    public void deleteResetToken(String token) {
        resetTokenRepository.deleteByToken(token);
    }

    @Override
    public boolean isTokenExpire(String token) {
        return resetTokenRepository.findByToken(token)
                .map(rt -> rt.getExpiredAt().isBefore(LocalDateTime.now()))
                .orElse(true);
    }
}
