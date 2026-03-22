package com.nt.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nt.Entity.StudentEntity;

public interface StudentRepo extends JpaRepository<StudentEntity, Integer> {

}
