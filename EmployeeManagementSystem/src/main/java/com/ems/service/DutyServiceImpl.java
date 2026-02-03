package com.ems.service;

import com.ems.entity.Admin;
import com.ems.entity.Duty;
import com.ems.entity.Employee;
import com.ems.entity.Manager;
import com.ems.repository.AdminRepository;
import com.ems.repository.DutyRepository;
import com.ems.repository.EmployeeRepository;
import com.ems.repository.ManagerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DutyServiceImpl implements DutyService{

    private final EmployeeRepository employeeRepository;
    private final AdminRepository adminRepository;
    private final ManagerRepository managerRepository;
    private final DutyRepository dutyRepository;

    @Override
    public Duty assignDutyByAdminToEmployee(Duty duty, Long id, Long adminId) {
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(()->new RuntimeException("Employee not found with id :"+id));
        Admin admin = adminRepository.findById(adminId)
                .orElseThrow(()->new RuntimeException("Admin not found with id :"+adminId));
        duty.setEmployee(employee);
        duty.setAssignedByAdmin(admin);
        return dutyRepository.save(duty);
    }

    @Override
    public Duty assignDutyByAdminToManager(Duty duty, Long id, Long adminId) {
        Manager manager = managerRepository.findById(id)
                .orElseThrow(()->new RuntimeException("Employee not found with id :"+id));
        Admin admin = adminRepository.findById(adminId)
                .orElseThrow(()->new RuntimeException("Admin found with id :"+adminId));
        duty.setManager(manager);
        duty.setAssignedByAdmin(admin);
        return dutyRepository.save(duty);
    }

    @Override
    public Duty assignDutyByManagerToEmployee(Duty duty, Long empId, Long mgrId) {
        Manager manager = managerRepository.findById(mgrId)
                .orElseThrow(()->new RuntimeException("Manager not found with id :"+mgrId));
        Employee employee = employeeRepository.findById(empId)
                .orElseThrow(()->new RuntimeException("Employee not found with id :"+empId));
        duty.setEmployee(employee);
        duty.setManager(manager);
        return dutyRepository.save(duty);
    }

    @Override
    public List<Duty> viewAllDutyOfEmployee(Long id) {
        return dutyRepository.findByEmployeeId(id);
    }

    @Override
    public List<Duty> viewAllDutyAssignedByManager(Long id) {
        return dutyRepository.findByAssignedByManager(id);
    }

    @Override
    public List<Duty> viewDutyAssignedByAdmin(Long id) {
        return dutyRepository.findByAssignedByAdmin(id);
    }
}
