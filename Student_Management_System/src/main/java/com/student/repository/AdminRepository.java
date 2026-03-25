package com.student.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.student.entity.AdminDetails;
import com.student.entity.StudentDetails;

public interface AdminRepository extends JpaRepository<AdminDetails, Integer>{



}
