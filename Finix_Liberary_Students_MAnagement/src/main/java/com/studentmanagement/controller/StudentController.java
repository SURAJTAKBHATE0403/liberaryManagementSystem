package com.studentmanagement.controller;

import com.studentmanagement.entity.Student;
import com.studentmanagement.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/students")
public class StudentController {

    @Autowired
    private StudentService studentService;

    // Add new student
    @PostMapping
    public Student addStudent(@RequestBody Student student) {
        return studentService.addStudent(student);
    }

    // Update student
    @PutMapping("/{id}")
    public Student updateStudent(@PathVariable Long id, @RequestBody Student student) {
        return studentService.updateStudent(id, student);
    }

    // Delete student by ID
    @DeleteMapping("/{id}")
    public void deleteStudent(@PathVariable Long id) {
        studentService.deleteStudent(id);
    }

    // Delete student by Name
    @DeleteMapping("/name/{name}")
    public void deleteStudentByName(@PathVariable String name) {
        studentService.deleteStudentByName(name);
    }

    // Get all students
    @GetMapping
    public List<Student> getAllStudents() {
        return studentService.getAllStudents();
    }

    // Get student by set number
    @GetMapping("/set/{setNumber}")
    public Optional<Student> getStudentBySetNumber(@PathVariable String setNumber) {
        return studentService.getStudentBySetNumber(setNumber);
    }

    // Get student by name
    @GetMapping("/name/{name}")
    public Optional<Student> getStudentByName(@PathVariable String name) {
        return studentService.getStudentByName(name);
    }
}
