package com.WorkNearBy_Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.WorkNearBy_Model.Student;

@Repository
public interface StudentRepository extends JpaRepository<Student, String> {
    
    // Example: custom method
    Student findByEmail(String email);
}
