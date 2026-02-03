package com.ems.service;

import com.ems.entity.*;
import com.ems.repository.AdminRepository;
import com.ems.repository.EmployeeRepository;
import com.ems.repository.LeaveRepository;
import com.ems.repository.ManagerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service

@RequiredArgsConstructor
public class AdminServiceImpl implements AdminService{


    private final AdminRepository adminRepository;
    private final ManagerRepository managerRepository;
    private final EmployeeRepository employeeRepository;
    private final LeaveRepository leaveRepository;

    @Override
    public Admin checkedAdminLogin(String identifier, String password) {
        return adminRepository
                .findByUsernameOrEmailAndPassword(identifier, identifier, password)
                .orElse(null);
    }


    @Override
    public Manager addManager(Manager manager) {
        return managerRepository.save(manager);
    }


    @Override
    public List<Manager> viewAllManager() {
        return managerRepository.findAll();
    }

    @Override
    public String deleteManager(Long id) {
        Optional<Manager> optional = managerRepository.findById(id);
        if(optional.isPresent()){
            managerRepository.deleteById(id);
            return "Manager Deleted Successfully";
        }
        else{
            return "Manager With id "+id+" not found";
        }
    }

    @Override
    public List<Employee> viewAllEmployee() {
        return employeeRepository.findAll();
    }

    @Override
    public String deleteEmployee(Long id) {
        Optional<Employee> employee = employeeRepository.findById(id);
        if(employee.isPresent()){
            employeeRepository.deleteById(id);
            return "Employee deleted successfully";
        }
        else{
            return "Employee with id "+id+" not found";
        }
    }

    @Override
    public Long managerCount() {
        Long count = managerRepository.count();
        return count;
    }

    @Override
    public Long employeeCount() {
        return employeeRepository.count();
    }

    @Override
    public String assignDutyToManager(Duty duty, Long managerId) {
        Manager manager = managerRepository.findById(managerId)
                .orElseThrow(()->new RuntimeException("Manager with id "+managerId+" not found"));
        duty.setAssignedByManager(manager);
        manager.getDutiesAssign().add(duty);
        return "Duty assigned to manager successfully";
    }

    @Override
    public String assignDutyToEmployee(Duty duty, Long employeeId) {
        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(()->new RuntimeException("Employee not exist with id "+employeeId));
        duty.setEmployee(employee);
        employee.getDuties().add(duty);
        return "Duty assigned to Employee successfully";
    }

    @Override
    public List<Leave> viewAllLeave() {
        return leaveRepository.findAll();
    }
}
