package com.ems.controller;

import com.ems.entity.*;
import com.ems.security.JWTUtilizer;
import com.ems.service.AdminService;
import com.ems.service.DutyService;
import com.ems.service.ManagerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin")
@CrossOrigin("*")
public class AdminController {

    @Autowired
    private JWTUtilizer jwtUtilizer;

    @Autowired
    private AdminService adminService;

    @Autowired
    private ManagerService managerService;

    @Autowired
    private DutyService dutyService;

    // ================= ADD MANAGER =================
    @PostMapping("/addmanager")
    public ResponseEntity<String> addManager(
            @RequestBody Manager manager,
            @RequestHeader("Authorization") String authHeader) {

        String token = authHeader.substring(7);

        if (!isAdmin(token)) {
            return ResponseEntity.status(403).body("Access Denied! Admin privileges required");
        }

        adminService.addManager(manager);
        return ResponseEntity.ok("Manager added successfully with ID: " + manager.getId());
    }

    // ================= VIEW ALL MANAGERS =================
    @GetMapping("/viewallmanager")
    public ResponseEntity<List<Manager>> viewAllManagers(
            @RequestHeader("Authorization") String authHeader) {

        String token = authHeader.substring(7);

        if (!isAdmin(token)) {
            return ResponseEntity.status(403).body(null);
        }

        return ResponseEntity.ok(managerService.viewAllManager());
    }

    // ================= VIEW ALL EMPLOYEES =================
    @GetMapping("/viewallemployee")
    public ResponseEntity<List<Employee>> viewAllEmployees(
            @RequestHeader("Authorization") String authHeader) {

        String token = authHeader.substring(7);

        if (!isAdmin(token)) {
            return ResponseEntity.status(403).body(null);
        }

        return ResponseEntity.ok(managerService.viewAllEmployee());
    }

    // ================= ASSIGN DUTY TO MANAGER =================
    @PutMapping("/assigndutytomanager")
    public ResponseEntity<String> assignDutyToManager(
            @RequestBody Duty duty,
            @RequestParam Long managerId,
            @RequestParam Long adminId,
            @RequestHeader("Authorization") String authHeader) {

        String token = authHeader.substring(7);

        if (!isAdmin(token)) {
            return ResponseEntity.status(403).body("Access Denied");
        }

        dutyService.assignDutyByAdminToManager(duty, managerId, adminId);
        return ResponseEntity.ok("Duty assigned to manager successfully");
    }

    // ================= ASSIGN DUTY TO EMPLOYEE =================
    @PutMapping("/assigndutytoemployee")
    public ResponseEntity<String> assignDutyToEmployee(
            @RequestBody Duty duty,
            @RequestParam Long employeeId,
            @RequestParam Long adminId,
            @RequestHeader("Authorization") String authHeader) {

        String token = authHeader.substring(7);

        if (!isAdmin(token)) {
            return ResponseEntity.status(403).body("Access Denied");
        }

        dutyService.assignDutyByAdminToEmployee(duty, employeeId, adminId);
        return ResponseEntity.ok("Duty assigned to employee successfully");
    }

    // ================= UPDATE EMPLOYEE STATUS =================
    @PutMapping("/updateempaccstatus")
    public ResponseEntity<String> updateEmployeeAccountStatus(
            @RequestParam Long empId,
            @RequestParam String status,
            @RequestHeader("Authorization") String authHeader) {

        String token = authHeader.substring(7);

        if (!isAdmin(token)) {
            return ResponseEntity.status(403).body("Access Denied");
        }

        return ResponseEntity.ok(
                managerService.updateEmployeeAccountStatus(empId, status.toUpperCase())
        );
    }

    // ================= VIEW ALL LEAVES =================
    @GetMapping("/viewallapplication")
    public ResponseEntity<List<Leave>> viewAllLeaveApplications(
            @RequestHeader("Authorization") String authHeader) {

        String token = authHeader.substring(7);

        if (!isAdmin(token)) {
            return ResponseEntity.status(403).body(null);
        }

        return ResponseEntity.ok(adminService.viewAllLeave());
    }

    // ================= DELETE EMPLOYEE =================
    @DeleteMapping("/deleteemployee")
    public ResponseEntity<String> deleteEmployee(
            @RequestParam Long eid,
            @RequestHeader("Authorization") String authHeader) {

        String token = authHeader.substring(7);

        if (!isAdmin(token)) {
            return ResponseEntity.status(403).body("Access Denied");
        }

        return ResponseEntity.ok(adminService.deleteEmployee(eid));
    }

    // ================= DELETE MANAGER =================
    @DeleteMapping("/deletemanager")
    public ResponseEntity<String> deleteManager(
            @RequestParam Long mid,
            @RequestHeader("Authorization") String authHeader) {

        String token = authHeader.substring(7);

        if (!isAdmin(token)) {
            return ResponseEntity.status(403).body("Access Denied");
        }

        return ResponseEntity.ok(adminService.deleteManager(mid));
    }

    // ================= COUNTS =================
    @GetMapping("/managercount")
    public ResponseEntity<Long> getManagerCount(
            @RequestHeader("Authorization") String authHeader) {

        String token = authHeader.substring(7);

        if (!isAdmin(token)) {
            return ResponseEntity.status(403).body(null);
        }

        return ResponseEntity.ok(adminService.managerCount());
    }

    @GetMapping("/employeecount")
    public ResponseEntity<Long> getEmployeeCount(
            @RequestHeader("Authorization") String authHeader) {

        String token = authHeader.substring(7);

        if (!isAdmin(token)) {
            return ResponseEntity.status(403).body(null);
        }

        return ResponseEntity.ok(adminService.employeeCount());
    }

    // ================= HELPER =================
    private boolean isAdmin(String token) {
        return "ADMIN".equals(jwtUtilizer.validateToken(token).get("role"));
    }
}
