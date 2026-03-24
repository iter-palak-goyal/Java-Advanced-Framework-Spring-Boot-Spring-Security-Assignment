package com.capgemini.model.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import com.capgemini.model.entity.Project;

@RepositoryRestResource
public interface ProjectRepository extends JpaRepository<Project, Integer>{

}