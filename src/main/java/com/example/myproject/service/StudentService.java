package com.example.myproject.service;

import com.example.myproject.entity.Student;
import com.example.myproject.repository.StudentRepository;
import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository)
    {
        this.studentRepository = studentRepository;
    }

    public Student saveStudent(Student student)
    {
        return studentRepository.save(student);
    }

    public List<Student> listStudent()
    {
        return studentRepository.findAll();
    }

    public Student getStudentbyId(Long id)
    {
        return studentRepository.findById(id).orElse(null);
    }

    public void deleteStudent(Long id)
    {
        studentRepository.deleteById(id);
    }

    public List<Student> getAllStudents() {
        return listStudent();
    }
}
