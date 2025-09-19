package com.test.wcd.Controller;

import com.test.wcd.Entity.Employee;
import com.test.wcd.Service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.Optional;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {
	@Autowired
	private EmployeeService employeeService;

	@PostMapping
	public ResponseEntity<Employee> create(@RequestBody Employee employee) {
		Employee created = employeeService.createEmployee(employee);
		return ResponseEntity.ok(created);
	}

	@PutMapping("/{id}")
	public ResponseEntity<Employee> update(@PathVariable Long id, @RequestBody Employee updates) {
		return employeeService.updateEmployee(id, updates)
				.map(ResponseEntity::ok)
				.orElse(ResponseEntity.notFound().build());
	}

	@GetMapping
	public ResponseEntity<Page<Employee>> search(
			@RequestParam(required = false) String name,
			@RequestParam(required = false) String address,
			@RequestParam(required = false) String department,
			@RequestParam(required = false) Boolean active,
			@RequestParam(defaultValue = "0") int page,
			@RequestParam(defaultValue = "10") int size) {

		Pageable pageable = PageRequest.of(page, size, Sort.by(Sort.Direction.ASC, "joinDate"));
		Page<Employee> result = employeeService.searchEmployees(name, address, department, active, pageable);
		return ResponseEntity.ok(result);
	}

	@GetMapping("/{id}")
	public ResponseEntity<Employee> getById(@PathVariable Long id) {
		Optional<Employee> employee = employeeService.getById(id);
		return employee.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
	}

	@PostMapping("/{id}/inactive")
	public ResponseEntity<Employee> inactive(@PathVariable Long id,
											 @RequestParam(required = false)
											 @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate leaveDate) {
		return employeeService.inactivateEmployee(id, leaveDate)
				.map(ResponseEntity::ok)
				.orElse(ResponseEntity.notFound().build());
	}
} 