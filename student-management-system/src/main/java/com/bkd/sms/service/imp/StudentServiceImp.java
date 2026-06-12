package com.bkd.sms.service.imp;

import com.bkd.sms.entity.Student;
import com.bkd.sms.repository.StudentRepository;
import com.bkd.sms.service.StudentService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentServiceImp implements StudentService {

    private StudentRepository studentRepository;

    public StudentServiceImp(StudentRepository studentRepository){
        this.studentRepository=studentRepository;
    }
    //get All students
    @Override
    public List<Student> getAllStudents(){
        return studentRepository.findAll();
    }
    //add Student
    @Override
    public Student addStudent(Student student){
        return studentRepository.save(student);
    }
    //get Student by id

    @Override
    public Student getById(int id){
        Optional<Student> studentOptional=studentRepository.findById(id);
        if(studentOptional.isPresent()){
            return studentOptional.get();
        }
        else{
           throw new RuntimeException("no student found");
        }
    }
    //delete Student by id
    @Override
    public void deleteStudent(int id){
        Student student=getById(id);
        studentRepository.delete(student);
    }


    //get Student by name
    @Override
    public Student getByName(String name){
        Optional<Student> studentOptional= Optional.ofNullable(studentRepository.findByName(name));
        if(studentOptional.isPresent()){
            return studentOptional.get();
        }else{
            throw new RuntimeException("no student with that name");
        }
    }

}
