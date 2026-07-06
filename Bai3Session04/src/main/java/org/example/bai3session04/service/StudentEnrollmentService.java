package org.example.bai3session04.service;

import org.example.bai3session04.dto.StudentEnrollmentCreateRequest;
import org.example.bai3session04.entity.Course;
import org.example.bai3session04.entity.Student;
import org.example.bai3session04.entity.StudentEnrollment;
import org.example.bai3session04.repository.CourseRepository;
import org.example.bai3session04.repository.StudentEnrollmentRepository;
import org.example.bai3session04.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentEnrollmentService {
    private final StudentEnrollmentRepository enrollmentRepository;
    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;

    @Autowired
    public StudentEnrollmentService(StudentEnrollmentRepository enrollmentRepository,
                                    StudentRepository studentRepository,
                                    CourseRepository courseRepository) {
        this.enrollmentRepository = enrollmentRepository;
        this.studentRepository = studentRepository;
        this.courseRepository = courseRepository;
    }

    public List<StudentEnrollment> findAllEnrollments() {
        return enrollmentRepository.findAll();
    }

    public Optional<StudentEnrollment> findEnrollmentById(Long id) {
        return enrollmentRepository.findById(id);
    }

    public StudentEnrollment createEnrollment(StudentEnrollmentCreateRequest req) {
        Student student = studentRepository.findById(req.getStudentId())
                .orElseThrow(() -> new RuntimeException("Không tìm thấy sinh viên với id: " + req.getStudentId()));
        Course course = courseRepository.findById(req.getCourseId())
                .orElseThrow(() -> new RuntimeException("Không tìm thấy khóa học với id: " + req.getCourseId()));
        StudentEnrollment enrollment = new StudentEnrollment(student, course);
        return enrollmentRepository.save(enrollment);
    }

    public boolean deleteEnrollment(Long id) {
        if (enrollmentRepository.existsById(id)) {
            enrollmentRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
