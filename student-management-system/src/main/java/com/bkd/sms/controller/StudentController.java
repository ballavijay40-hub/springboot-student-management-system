package com.bkd.sms.controller;

import com.bkd.sms.entity.Student;
import com.bkd.sms.service.StudentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {
    private StudentService studentService;

    public StudentController(StudentService studentService){
        this.studentService=studentService;
    }

    @PostMapping
    public Student createStudent(@RequestBody Student student){
        return studentService.addStudent(student);

    }


    @GetMapping
    public List<Student> getAllStudents(){
        return studentService.getAllStudents();
    }


    @GetMapping("/{id}")
    public Student getById(@PathVariable  int id){
        return studentService.getById(id);
    }


    @DeleteMapping("/{id}")
    public String  deleteStudent( @PathVariable  int id){
        studentService.deleteStudent(id);
        return "Student deleted Successfilly";
    }


    @GetMapping("/by-name/{name}")
    public Student getByName(@PathVariable String name){
        return studentService.getByName(name);
    }






}
