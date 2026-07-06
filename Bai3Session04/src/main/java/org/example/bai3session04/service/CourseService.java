package org.example.bai3session04.service;

import org.example.bai3session04.dto.CourseCreateRequest;
import org.example.bai3session04.entity.Course;
import org.example.bai3session04.entity.Instructor;
import org.example.bai3session04.repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CourseService {
    private final CourseRepository courseRepository;
    private final InstructorRepository instructorRepository;

    @Autowired
    public CourseService(CourseRepository courseRepository, InstructorRepository instructorRepository) {
        this.courseRepository = courseRepository;
        this.instructorRepository = instructorRepository;
    }

    public List<Course> findAllCourses() {
        return courseRepository.findAll();
    }

    public Optional<Course> findCourseById(Long id) {
        return courseRepository.findById(id);
    }

    public Course createCourse(CourseCreateRequest req) {
        Instructor instructor = instructorRepository.findById(req.getInstructorId())
                .orElseThrow(() -> new RuntimeException("Không tìm thấy giảng viên với id: " + req.getInstructorId()));
        Course course = new Course(req.getTitle(), req.getStatus(), instructor);
        return courseRepository.save(course);
    }

    public Course updateCourse(Long id, CourseCreateRequest req) {
        return courseRepository.findById(id)
                .map(course -> {
                    Instructor instructor = instructorRepository.findById(req.getInstructorId())
                            .orElseThrow(() -> new RuntimeException("Không tìm thấy giảng viên với id: " + req.getInstructorId()));
                    course.setTitle(req.getTitle());
                    course.setStatus(req.getStatus());
                    course.setInstructor(instructor);
                    return courseRepository.save(course);
                })
                .orElse(null);
    }

    public boolean deleteCourse(Long id) {
        if (courseRepository.existsById(id)) {
            courseRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
