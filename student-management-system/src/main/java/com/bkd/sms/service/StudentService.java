package com.bkd.sms.service;
import java.util.List;
import com.bkd.sms.entity.Student;


public interface StudentService {
    List<Student> getAllStudents();

    Student addStudent(Student student);

    Student getById(int id);

    void deleteStudent(int id);

    Student getByName(String name);
}
