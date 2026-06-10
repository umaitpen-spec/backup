package org.example.employeemgmtjpa.repository;

import org.example.employeemgmtjpa.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee, Integer> {
}
