package org.example.ss16_bt1.controller;

import org.example.ss16_bt1.entity.Employee;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
public class EmployeeController {
    @GetMapping("/employee")
    public List<Employee> getAllEmployee() {
        return List.of(
                new Employee(1, "Nguyen Van A", 5000),
                new Employee(2, "Le Thi B", 6000),
                new Employee(3, "Tran Van C", 5500)
        );
    }
}
