package com.example.employeecrad.service;
 
import com.example.employeecrad.entity.Employee;
import com.example.employeecrad.repository.EmployeeRepository;
import org.springframework.stereotype.Service;
 
import java.util.List;
import java.util.Optional;
 
@Service
public class EmployeeService {
 
    private final EmployeeRepository repo;
 
    public EmployeeService(EmployeeRepository repo) {
        this.repo = repo;
    }
 
    public List<Employee> getAll() {
        return repo.findAll();
    }
 
    public Optional<Employee> getById(Long id) {
        return repo.findById(id);
    }
 
    public Employee create(Employee employee) {
        return repo.save(employee);
    }
 
    public Employee update(Long id, Employee updated) {
        Employee emp = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found: " + id));
        emp.setName(updated.getName());
        emp.setRole(updated.getRole());
        emp.setDepartment(updated.getDepartment());
        emp.setEmail(updated.getEmail());
        emp.setPhone(updated.getPhone());
        emp.setLocation(updated.getLocation());
        emp.setSalary(updated.getSalary());
        emp.setStatus(updated.getStatus());
        return repo.save(emp);
    }
 
    public void delete(Long id) {
        repo.deleteById(id);
    }
}