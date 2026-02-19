package com.challenge.api.service;

import com.challenge.api.model.Employee;
import com.challenge.api.model.EmployeeImpl;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.stereotype.Service;

@Service
public class EmployeeService {

    private final List<Employee> employeeRepository = new ArrayList<>();

    public EmployeeService() {
        initializeMockData();
    }

    public List<Employee> getAll() {
        // Return a copy to maintain encapsulation
        return new ArrayList<>(employeeRepository);
    }

    public Optional<Employee> getByUuid(UUID uuid) {
        if (uuid == null) return Optional.empty();

        return employeeRepository.stream()
                .filter(emp -> uuid.equals(emp.getUuid()))
                .findFirst();
    }

    public Employee create(Employee employee) {
        // Ensure a UUID is assigned if not provided
        if (employee.getUuid() == null) {
            employee.setUuid(UUID.randomUUID());
        }

        employeeRepository.add(employee);
        return employee;
    }

    private void initializeMockData() {
        Employee e1 = new EmployeeImpl();
        e1.setUuid(UUID.fromString("123e4567-e89b-12d3-a456-426614174000"));
        e1.setFirstName("Jane");
        e1.setLastName("Doe");
        e1.setFullName("Jane Doe");
        e1.setSalary(90000);
        e1.setAge(30);
        e1.setJobTitle("Software Engineer");
        e1.setEmail("jane.doe@example.com");
        e1.setContractHireDate(Instant.now());

        employeeRepository.add(e1);
    }
}
