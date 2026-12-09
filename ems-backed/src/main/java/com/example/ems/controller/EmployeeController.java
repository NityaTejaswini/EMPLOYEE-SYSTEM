package com.example.ems.controller;

import com.example.ems.dto.EmployeeDto;

import com.example.ems.entity.Employee;
import com.example.ems.exception.ResourceNotFoundException;
import com.example.ems.service.EmployeeService;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    private final EmployeeService employeeService;

    // ✅ Constructor Injection (NO Lombok)
    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    // ✅ Create 
    @PostMapping
    public ResponseEntity<EmployeeDto> createEmployee(
            @RequestBody EmployeeDto employeeDto) {

        EmployeeDto savedEmployee = employeeService.createEmployee(employeeDto);
        return new ResponseEntity<>(savedEmployee,HttpStatus.CREATED);
    }
    @GetMapping("/{id}")
    public ResponseEntity<EmployeeDto> getEmployeeById(@PathVariable("id") Long employeeId){
    	EmployeeDto employeeDto=employeeService.getEmployeeById(employeeId);
    	return ResponseEntity.ok(employeeDto);
    	
    }
    @GetMapping
    public ResponseEntity<List<EmployeeDto>> getAllEmployees(){
    	List<EmployeeDto> employeeDto=employeeService.getAllEmployees();
    	return ResponseEntity.ok(employeeDto);
    	
    }
    @PutMapping("/{id}")
    public ResponseEntity<EmployeeDto> updateEmployee(@PathVariable("id" ) Long employeeId, @RequestBody EmployeeDto updatedEmployee){
    	EmployeeDto employeeDto=employeeService.updatedEmployee(employeeId, updatedEmployee);
    	return ResponseEntity.ok(employeeDto);
    	
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteEmployeeById(@PathVariable("id" ) Long employeeId){
    	employeeService.deleteEmployeeById(employeeId);
    	return ResponseEntity.ok("Deelted");
    	
    }
    
}
