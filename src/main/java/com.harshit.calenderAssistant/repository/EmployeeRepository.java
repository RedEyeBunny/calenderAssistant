package com.harshit.calenderAssistant.repository;

import com.harshit.calenderAssistant.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {
}
