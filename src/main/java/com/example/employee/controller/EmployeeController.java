package com.example.employee.controller;

import com.example.employee.model.Employee;
import com.example.employee.service.EmployeeService;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.ui.Model;

import java.net.URI;
import java.util.List;

@Controller
public class EmployeeController {

    private final EmployeeService service;

    public EmployeeController(EmployeeService service) {
        this.service = service;
    }

    @GetMapping({"/", "/index"})
    public String index() {
        return "index"; // no .html extension
    }


    // REST APIs
    @GetMapping("/api/employees")
    @ResponseBody
    public List<Employee> all() {
        return service.getAll();
    }

    @GetMapping("/api/employees/{id}")
    @ResponseBody
    public ResponseEntity<Employee> getOne(@PathVariable Long id) {
        return service.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/api/employees")
    @ResponseBody
    public ResponseEntity<Employee> create(@RequestBody Employee e) {
        Employee created = service.create(e);
        return ResponseEntity.created(URI.create("/api/employees/" + created.getId())).body(created);
    }

    @PutMapping("/api/employees/{id}")
    @ResponseBody
    public ResponseEntity<Employee> update(@PathVariable Long id, @RequestBody Employee e) {
        Employee updated = service.update(id, e);
        if (updated == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/api/employees/{id}")
    @ResponseBody
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }


}
