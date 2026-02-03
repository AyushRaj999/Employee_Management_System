package com.ems.controller;

import com.ems.dto.LoginRequest;
import com.ems.entity.Admin;
import com.ems.entity.Employee;
import com.ems.entity.Manager;
import com.ems.security.JWTUtilizer;
import com.ems.service.AdminService;
import com.ems.service.EmployeeService;
import com.ems.service.ManagerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/auth/check")
@CrossOrigin("*")
public class AuthController {

    @Autowired
    private AdminService adminService;
    @Autowired
    private ManagerService managerService;
    @Autowired
    private EmployeeService employeeService;
    @Autowired
    private JWTUtilizer jwtUtilizer;

    @GetMapping("/")
    public String home(){
        return "Employee Management System Backend Project is Running";
    }

    @PostMapping("/checklogin")
    public ResponseEntity<?> login(@RequestBody LoginRequest loginRequest){
        String identifier = loginRequest.getIdentifier();
        String password = loginRequest.getPassword();
        Admin admin = adminService.checkedAdminLogin(identifier,password);
        Manager manager = managerService.checkManagerLogin(identifier,password);
        Employee employee = employeeService.checkEmployeeLogin(identifier,password);

        if(admin!=null){
            String token = jwtUtilizer.generateJWTToken(admin.getUsername(),"ADMIN");
            Map<String,Object> res = new HashMap<>();
            res.put("role","admin");
            res.put("message","Login Successful");
            res.put("token",token);
            res.put("data",admin);

            return ResponseEntity.ok(res);
        }

        if(manager!=null){
            String token = jwtUtilizer.generateJWTToken(manager.getUsername(),"MANAGER");
            Map<String,Object> mp = new HashMap<>();
            mp.put("role","manager");
            mp.put("message","Login Successful");
            mp.put("token",token);
            mp.put("data",manager);

            return ResponseEntity.ok(mp);
        }

        if(employee!=null){
            if(employee.getAccountStatus().equalsIgnoreCase("ACCEPTED")){
                String token = jwtUtilizer.generateJWTToken(employee.getUsername(),"EMPLOYEE");
                Map<String,Object> res = new HashMap<>();
                res.put("role","employee");
                res.put("message","Login Successful");
                res.put("token",token);
                res.put("data",employee);

                return ResponseEntity.ok(res);
            }
            else {
                return ResponseEntity.status(401)
                        .body(Map.of("Message","Account Not Approved yet Please Contact Administrater. Current Status : "+employee.getAccountStatus()));
            }
        }
        return ResponseEntity.status(401).body(Map.of("message","Invalid Username/Email or Password"));
    }
}
