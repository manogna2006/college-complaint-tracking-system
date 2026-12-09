package com.collegecomplaint.system.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.collegecomplaint.system.entity.Department;

public interface DepartmentRepository extends JpaRepository<Department, Long> {
}
