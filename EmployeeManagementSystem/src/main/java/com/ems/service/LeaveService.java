package com.ems.service;

import com.ems.entity.Leave;

import java.util.List;

public interface LeaveService {

     Leave applyLeaveByEmployee(Leave leave, long id);
     List<Leave> viewAllLeavesByEmployee(Long id);
     List<Leave> viewAllPendingLeave();
     Leave applyLeaveByManager(Leave leave, long id);
     List<Leave> viewLaveByManager(Long id);
     String updateLeaveStatus(long id, String status);

}
