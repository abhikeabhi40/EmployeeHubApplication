package com.example.service;

import com.example.entity.Department;
import com.example.exception.CustomException;
import com.example.repository.DepartmentRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class DepartmentService {
    private final DepartmentRepository departmentRepository;

    public DepartmentService(DepartmentRepository departmentRepository) {
        this.departmentRepository = departmentRepository;
    }

    public Department addDepartment(String name) {
        if(name == null || name.isBlank()) throw new CustomException("Department name cannot be blank");
        Department dept = new Department();
        dept.setName(name);
        return departmentRepository.save(dept);
    }

    public List<Department> getAllDepartments() {
        return departmentRepository.findAll();
    }
}
