package com.bkd.sms.repository;

import com.bkd.sms.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends JpaRepository<Student,Integer> {

    Student findByName(String name);
   // Student findByEmail(String email);
}
