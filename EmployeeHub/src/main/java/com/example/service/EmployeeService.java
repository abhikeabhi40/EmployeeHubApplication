package com.example.service;

import com.example.dto.EmployeeRequest;
import com.example.entity.Department;
import com.example.entity.Employee;
import com.example.enums.Title;
import com.example.exception.CustomException;
import com.example.repository.DepartmentRepository;
import com.example.repository.EmployeeRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class EmployeeService {
    private final EmployeeRepository employeeRepository;
    private final DepartmentRepository departmentRepository;

    public EmployeeService(EmployeeRepository employeeRepository, DepartmentRepository departmentRepository) {
        this.employeeRepository = employeeRepository;
        this.departmentRepository = departmentRepository;
    }

    public Employee addEmployee(EmployeeRequest request) {
        if(request.getName() == null || request.getName().isBlank())
            throw new CustomException("Employee name cannot be blank");
        if(request.getTitle() == null)
            throw new CustomException("Employee title must be specified");

        Employee emp = new Employee();
        emp.setName(request.getName());
        emp.setTitle(request.getTitle());

        if(request.getTitle() == Title.CEO) {
            emp.setManager(null);
            emp.setDepartment(null);
        } else {
            Employee manager = employeeRepository.findById(request.getManagerId())
                    .orElseThrow(() -> new CustomException("Manager not found"));
            Department dept = departmentRepository.findById(request.getDepartmentId())
                    .orElseThrow(() -> new CustomException("Department not found"));

            // Ensure employee and manager are in same dept
            if(manager.getDepartment() != null && !manager.getDepartment().getId().equals(dept.getId())) {
                throw new CustomException("Employee and manager must belong to same department");
            }

            emp.setManager(manager);
            emp.setDepartment(dept);
        }

        return employeeRepository.save(emp);
    }

    public Employee moveEmployee(Long empId, Long deptId) {
        Employee emp = employeeRepository.findById(empId)
                .orElseThrow(() -> new CustomException("Employee not found"));
        Department dept = departmentRepository.findById(deptId)
                .orElseThrow(() -> new CustomException("Department not found"));
        emp.setDepartment(dept);
        return employeeRepository.save(emp);
    }

    public List<Employee> getEmployeesByDept(Long deptId) {
        return employeeRepository.findByDepartmentId(deptId);
    }

    public List<Employee> getEmployeesByManager(Long managerId) {
        return employeeRepository.findByManagerId(managerId);
    }
}
