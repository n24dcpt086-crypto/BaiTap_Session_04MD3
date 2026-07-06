package org.example.bai3session04.service;

import org.example.bai3session04.entity.Student;
import org.example.bai3session04.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service

public class StudentService {
    private final StudentRepository studentRepository;

    @Autowired
    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public List<Student> findAllStudents() {
        return studentRepository.findAll();
    }

    public Optional<Student> findStudentById(Long id) {
        return studentRepository.findById(id);
    }

    public Student createStudent(StudentCreateRequest req) {
        Student student = new Student(req.getName(), req.getEmail());
        return studentRepository.save(student);
    }

    public Student updateStudent(Long id, StudentCreateRequest req) {
        return studentRepository.findById(id)
                .map(student -> {
                    student.setName(req.getName());
                    student.setEmail(req.getEmail());
                    return studentRepository.save(student);
                })
                .orElse(null);
    }

    public boolean deleteStudent(Long id) {
        if (studentRepository.existsById(id)) {
            studentRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
