package com.teamflow.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.teamflow.entity.Department;

public interface DepartmentRepository extends JpaRepository<Department, Long> {

}
