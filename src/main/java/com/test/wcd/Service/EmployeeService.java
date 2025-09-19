package com.test.wcd.Service;

import com.test.wcd.Entity.Employee;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.time.LocalDate;
import java.util.Optional;

public interface EmployeeService {
	Employee createEmployee(Employee employee);
	Optional<Employee> updateEmployee(Long id, Employee updates);
	Page<Employee> searchEmployees(String name, String address, String department, Boolean active, Pageable pageable);
	Optional<Employee> inactivateEmployee(Long id, LocalDate leaveDate);
	Optional<Employee> getById(Long id);
} 