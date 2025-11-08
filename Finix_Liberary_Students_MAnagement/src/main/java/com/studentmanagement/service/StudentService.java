package com.studentmanagement.service;

import com.studentmanagement.dao.StudentRepository;
import com.studentmanagement.entity.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    // Add Student
    public Student addStudent(Student student) {
        return studentRepository.save(student);
    }

    // Update Student
    public Student updateStudent(Long id, Student student) {
        student.setId(id);
        return studentRepository.save(student);
    }

    // Delete Student by ID
    public void deleteStudent(Long id) {
        studentRepository.deleteById(id);
    }

    // Delete Student by Name
    public void deleteStudentByName(String name) {
        Optional<Student> student = studentRepository.findByName(name);
        student.ifPresent(studentRepository::delete);
    }

    // Get All Students
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    // Search by Set Number
    public Optional<Student> getStudentBySetNumber(String setNumber) {
        return studentRepository.findBySetNumber(setNumber);
    }

    // Search by Name
    public Optional<Student> getStudentByName(String name) {
        return studentRepository.findByName(name);
    }
}
