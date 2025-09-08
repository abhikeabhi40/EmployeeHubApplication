package com.example.controller;

import com.example.entity.Department;
import com.example.dto.DepartmentRequest;
import com.example.service.DepartmentService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/departments")
public class DepartmentController {
    private final DepartmentService service;
    public DepartmentController(DepartmentService service) { this.service = service; }

    @PostMapping
    public Department addDepartment(@RequestBody DepartmentRequest request) {
        return service.addDepartment(request.getName());
    }

    @GetMapping
    public List<Department> getDepartments() {
        return service.getAllDepartments();
    }
}
