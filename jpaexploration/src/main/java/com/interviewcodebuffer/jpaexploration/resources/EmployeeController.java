package com.interviewcodebuffer.jpaexploration.resources;

import com.interviewcodebuffer.jpaexploration.model.Employee;
import com.interviewcodebuffer.jpaexploration.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/employee")
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;
    @PostMapping
    public Employee createEmployee(@RequestBody Employee employee){

        return employeeService.createEmployee(employee);
    }

    @GetMapping
    public List<Employee> getAllEmployee(){

        return employeeService.getAllEmployee();
    }

    @GetMapping("{employeeId}")
    public Employee getEmployeeById(@PathVariable int employeeId){

        return employeeService.getEmployeeById(employeeId);
    }

    @DeleteMapping("{employeeId}")
    public String deleteEmployeeById(@PathVariable int employeeId){

        return employeeService.deleteEmployeeById(employeeId);
    }

}
