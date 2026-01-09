package com.Project4.BootRestAPI.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.Project4.BootRestAPI.model.Employee;
import com.Project4.BootRestAPI.service.EmployeeService;
@CrossOrigin(origins="*")
@RestController
@RequestMapping("/api/employee")
public class EmployeeController {

    private final EmployeeService eserv;
    
    @Autowired
    public EmployeeController(EmployeeService eserv) {
        this.eserv = eserv;
    }

   
    @PostMapping("/save")
    public ResponseEntity<Employee> saveEmployees(@RequestBody Employee emp) {
        Employee savedEmployee = eserv.saveEmployee(emp);
        return new ResponseEntity<>(savedEmployee, HttpStatus.CREATED);
    }

    @GetMapping("/getAll")
    public List<Employee> getAllEmployee(){
    	return eserv.getAllEmployee();
    }
    @GetMapping("get/{eid}")
    public ResponseEntity<Employee> getEmployeeById(@PathVariable Long eid) {
    	return new ResponseEntity<Employee>(eserv.getEmployeeById(eid),HttpStatus.OK);
    }
    @PutMapping("update/{eid}")
    public ResponseEntity<Employee> updateEmployeeById(@PathVariable Long eid, @RequestBody Employee emp){
    	return new ResponseEntity<Employee>(eserv.updateEmployee(emp, eid),HttpStatus.OK);
    }
    @DeleteMapping("delete/{id}")
	public ResponseEntity<String> deleteEmployee(@PathVariable("id") Long id){
		//delete employee by id
		eserv.deleteEmployee(id);
		
		return new ResponseEntity<String>("Employee deleted sucessfully!. ",HttpStatus.OK);
	}
}
