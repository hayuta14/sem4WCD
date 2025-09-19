package com.test.wcd.Service.impl;

import com.test.wcd.Entity.Employee;
import com.test.wcd.Repository.EmployeeRepository;
import com.test.wcd.Service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.Optional;

@Service
public class EmployeeServiceImpl implements EmployeeService {
	@Autowired
	private EmployeeRepository employeeRepository;

	@Override
	public Employee createEmployee(Employee employee) {
		if (employee.getActive() == null) {
			employee.setActive(true);
		}
		return employeeRepository.save(employee);
	}

	@Override
	public Optional<Employee> updateEmployee(Long id, Employee updates) {
		return employeeRepository.findById(id).map(existing -> {
			if (updates.getName() != null) existing.setName(updates.getName());
			if (updates.getBirthDate() != null) existing.setBirthDate(updates.getBirthDate());
			if (updates.getAddress() != null) existing.setAddress(updates.getAddress());
			if (updates.getDepartment() != null) existing.setDepartment(updates.getDepartment());
			if (updates.getJoinDate() != null) existing.setJoinDate(updates.getJoinDate());
			if (updates.getActive() != null) existing.setActive(updates.getActive());
			if (updates.getLeaveDate() != null) existing.setLeaveDate(updates.getLeaveDate());
			return employeeRepository.save(existing);
		});
	}

	@Override
	public Page<Employee> searchEmployees(String name, String address, String department, Boolean active, Pageable pageable) {
		Specification<Employee> spec = Specification.allOf();

		if (name != null && !name.isBlank()) {
			spec = spec.and((root, query, cb) -> cb.like(cb.lower(root.get("name")), "%" + name.toLowerCase() + "%"));
		}
		if (address != null && !address.isBlank()) {
			spec = spec.and((root, query, cb) -> cb.like(cb.lower(root.get("address")), "%" + address.toLowerCase() + "%"));
		}
		if (department != null && !department.isBlank()) {
			spec = spec.and((root, query, cb) -> cb.equal(root.get("department"), department));
		}
		if (active != null) {
			spec = spec.and((root, query, cb) -> cb.equal(root.get("active"), active));
		}

		return employeeRepository.findAll(spec, pageable);
	}

	@Override
	public Optional<Employee> inactivateEmployee(Long id, LocalDate leaveDate) {
		return employeeRepository.findById(id).map(e -> {
			e.setActive(false);
			e.setLeaveDate(leaveDate != null ? leaveDate : LocalDate.now());
			return employeeRepository.save(e);
		});
	}

	@Override
	public Optional<Employee> getById(Long id) {
		return employeeRepository.findById(id);
	}
} 