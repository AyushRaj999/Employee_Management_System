package com.ems.service;

import com.ems.entity.Duty;

import java.util.List;

public interface DutyService {

    Duty assignDutyByAdminToEmployee(Duty duty, Long id, Long adminId);
    Duty assignDutyByAdminToManager(Duty duty, Long id, Long adminId);

    Duty assignDutyByManagerToEmployee(Duty duty, Long empId, Long mgrId);
    List<Duty> viewAllDutyOfEmployee(Long id);
    List<Duty> viewAllDutyAssignedByManager(Long id);
    List<Duty> viewDutyAssignedByAdmin(Long id);
}
