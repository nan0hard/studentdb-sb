package com.nanohard.RESTAPIs.repository;

import com.nanohard.RESTAPIs.entity.StudentEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<StudentEntity, Long> {}
