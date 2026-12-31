package com.teamflow.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.teamflow.entity.Project;

public interface ProjectRepository extends JpaRepository<Project, Long> {

}
