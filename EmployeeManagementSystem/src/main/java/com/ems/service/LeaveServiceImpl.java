package com.ems.service;

import com.ems.entity.Employee;
import com.ems.entity.Leave;
import com.ems.entity.Manager;
import com.ems.repository.EmployeeRepository;
import com.ems.repository.LeaveRepository;
import com.ems.repository.ManagerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;


@Service
@RequiredArgsConstructor
public class LeaveServiceImpl implements LeaveService{

    private final EmployeeRepository employeeRepository;
    private final LeaveRepository leaveRepository;
    private final ManagerRepository managerRepository;


    @Override
    public Leave applyLeaveByEmployee(Leave leave, long id) {
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(()->new RuntimeException("Id not found"));
        if(employee!=null){
            leave.setEmployee(employee);
            leave.setStatus("Pending");
            return leaveRepository.save(leave);
        }
        return null;
    }

    @Override
    public List<Leave> viewAllLeavesByEmployee(Long id) {
        return leaveRepository.findByEmployeeId(id);
    }

    @Override
    public List<Leave> viewAllPendingLeave() {
        return leaveRepository.findByStatus("PENDING");
    }

    @Override
    public Leave applyLeaveByManager(Leave leave, long id) {
        Manager manager = managerRepository.findById(id)
                .orElseThrow(()->new RuntimeException("Id not found"));
        if(manager!=null){
            leave.setManager(manager);
            return leaveRepository.save(leave);
        }
        return null;
    }

    @Override
    public List<Leave> viewLaveByManager(Long id) {
        return leaveRepository.findByManagerId(id);
    }

    @Override
    public String updateLeaveStatus(long id, String status) {
        Leave leave = leaveRepository.findById(id)
                .orElseThrow(()->new RuntimeException("Id not Found"));
        leave.setStatus(status.toUpperCase());
        leaveRepository.save(leave);
        return "Update successfully";
    }
}
