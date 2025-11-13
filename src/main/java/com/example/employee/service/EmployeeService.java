//EmployeeService.java

package com.example.employee.service;

import com.example.employee.model.Employee;
import com.example.employee.repository.EmployeeRepository;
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

    public Employee create(Employee e) {
        e.setId(null);
        return repo.save(e);
    }

    public Employee update(Long id, Employee e) {
        return repo.findById(id).map(existing -> {
            existing.setName(e.getName());
            existing.setEmail(e.getEmail());
            existing.setRole(e.getRole());
            return repo.save(existing);
        }).orElse(null);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}
