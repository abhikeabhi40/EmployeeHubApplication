package com.example.controller;

import com.example.dto.EmployeeRequest;
import com.example.entity.Employee;
import com.example.service.EmployeeService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {
    private final EmployeeService service;
    public EmployeeController(EmployeeService service) { this.service = service; }

    @PostMapping
    public Employee addEmployee(@RequestBody EmployeeRequest request) {
        return service.addEmployee(request);
    }

    @PutMapping("/{empId}/move/{deptId}")
    public Employee moveEmployee(@PathVariable Long empId, @PathVariable Long deptId) {
        return service.moveEmployee(empId, deptId);
    }

    @GetMapping("/department/{deptId}")
    public List<Employee> getEmployeesByDept(@PathVariable Long deptId) {
        return service.getEmployeesByDept(deptId);
    }

    @GetMapping("/manager/{managerId}")
    public List<Employee> getEmployeesByManager(@PathVariable Long managerId) {
        return service.getEmployeesByManager(managerId);
    }
}
