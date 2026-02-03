package com.ems.controller;

import com.ems.entity.Duty;
import com.ems.entity.Employee;
import com.ems.entity.Leave;
import com.ems.security.JWTUtilizer;
import com.ems.service.DutyService;
import com.ems.service.EmployeeService;
import com.ems.service.ManagerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/manager")
@CrossOrigin("*")
public class ManagerController {

    @Autowired
    private ManagerService managerService;

    @Autowired
    private EmployeeService employeeService;

    @Autowired
    private DutyService dutyService;

    @Autowired
    private JWTUtilizer jwtUtilizer;

    // 🔐 MANAGER ROLE CHECK
    private boolean isManager(String token) {
        return jwtUtilizer.validateToken(token).get("role").equals("MANAGER");
    }

    // ✅ View Manager Profile (by ID)
    @GetMapping("/profile/{id}")
    public ResponseEntity<?> getManagerProfile(
            @PathVariable Long id,
            @RequestHeader("Authorization") String authHeader) {

        String token = authHeader.substring(7);
        if (!isManager(token)) {
            return ResponseEntity.status(403).body("Access Denied! Manager privileges required");
        }

        return ResponseEntity.ok(managerService.findManagerById(id));
    }

    // ✅ View All Employees
    @GetMapping("/viewallemployee")
    public ResponseEntity<List<Employee>> viewAllEmployees(
            @RequestHeader("Authorization") String authHeader) {

        String token = authHeader.substring(7);
        if (!isManager(token)) {
            return ResponseEntity.status(403).body(null);
        }

        return ResponseEntity.ok(managerService.viewAllEmployee());
    }

    // ✅ Update Employee Account Status
    @PutMapping("/updateempstatus")
    public ResponseEntity<String> updateEmployeeAccountStatus(
            @RequestParam Long empId,
            @RequestParam String status,
            @RequestHeader("Authorization") String authHeader) {

        String token = authHeader.substring(7);
        if (!isManager(token)) {
            return ResponseEntity.status(403).body("Access Denied");
        }

        return ResponseEntity.ok(
                managerService.updateEmployeeAccountStatus(empId, status.toUpperCase())
        );
    }

    // ✅ Assign Duty to Employee (by Manager)
    @PutMapping("/assigndutytoemployee")
    public ResponseEntity<String> assignDutyToEmployee(
            @RequestBody Duty duty,
            @RequestParam Long employeeId,
            @RequestParam Long managerId,
            @RequestHeader("Authorization") String authHeader) {

        String token = authHeader.substring(7);
        if (!isManager(token)) {
            return ResponseEntity.status(403).body("Access Denied");
        }

        dutyService.assignDutyByManagerToEmployee(duty, employeeId, managerId);
        return ResponseEntity.ok("Duty assigned to employee successfully");
    }

    // ✅ View Duties Assigned by Manager
    @GetMapping("/viewassignedduties")
    public ResponseEntity<List<Duty>> viewAssignedDuties(
            @RequestParam Long managerId,
            @RequestHeader("Authorization") String authHeader) {

        String token = authHeader.substring(7);
        if (!isManager(token)) {
            return ResponseEntity.status(403).body(null);
        }

        return ResponseEntity.ok(dutyService.viewAllDutyAssignedByManager(managerId));
    }

    // ✅ View Duties of an Employee
    @GetMapping("/viewemployeeduties")
    public ResponseEntity<List<Duty>> viewEmployeeDuties(
            @RequestParam Long empId,
            @RequestHeader("Authorization") String authHeader) {

        String token = authHeader.substring(7);
        if (!isManager(token)) {
            return ResponseEntity.status(403).body(null);
        }

        return ResponseEntity.ok(dutyService.viewAllDutyOfEmployee(empId));
    }

    // ================= PASSWORD MANAGEMENT =================

    // ✅ Change Password (Logged-in Manager)
    @PutMapping("/changepassword")
    public ResponseEntity<String> changePassword(
            @RequestParam Long managerId,
            @RequestParam String oldPassword,
            @RequestParam String newPassword,
            @RequestHeader("Authorization") String authHeader) {

        String token = authHeader.substring(7);
        if (!isManager(token)) {
            return ResponseEntity.status(403).body("Access Denied");
        }

        boolean changed = managerService.changePassword(
                managerService.findManagerById(managerId),
                oldPassword,
                newPassword
        );

        if (changed) {
            return ResponseEntity.ok("Password changed successfully");
        }
        return ResponseEntity.status(400).body("Old password is incorrect");
    }

    // ================= FORGOT PASSWORD =================

    // ✅ Generate Reset Token
    @PostMapping("/forgot-password")
    public ResponseEntity<String> generateResetToken(
            @RequestParam String email) {

        return ResponseEntity.ok(managerService.generateResetToken(email));
    }

    // ✅ Validate Token
    @GetMapping("/validate-token/{token}")
    public ResponseEntity<Boolean> validateResetToken(@PathVariable String token) {
        return ResponseEntity.ok(managerService.validateResetToken(token));
    }

    // ✅ Reset Password using Token
    @PutMapping("/reset-password")
    public ResponseEntity<String> resetPassword(
            @RequestParam String token,
            @RequestParam String newPassword) {

        managerService.updatePassword(token, newPassword);
        return ResponseEntity.ok("Password updated successfully");
    }
}
