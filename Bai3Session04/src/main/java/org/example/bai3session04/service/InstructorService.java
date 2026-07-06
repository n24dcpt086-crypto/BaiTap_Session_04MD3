package org.example.bai3session04.service;

import org.example.bai3session04.dto.InstructorCreateRequest;
import org.example.bai3session04.entity.Instructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class InstructorService {
    private final InstructorRepository instructorRepository;

    @Autowired
    public InstructorService(InstructorRepository instructorRepository) {
        this.instructorRepository = instructorRepository;
    }

    public List<Instructor> findAllInstructors() {
        return instructorRepository.findAll();
    }

    public Optional<Instructor> findInstructorById(Long id) {
        return instructorRepository.findById(id);
    }

    public Instructor createInstructor(InstructorCreateRequest req) {
        Instructor instructor = new Instructor(req.getName(), req.getEmail());
        return instructorRepository.save(instructor);
    }

    public Instructor updateInstructor(Long id, InstructorCreateRequest req) {
        return instructorRepository.findById(id)
                .map(instructor -> {
                    instructor.setName(req.getName());
                    instructor.setEmail(req.getEmail());
                    return instructorRepository.save(instructor);
                })
                .orElse(null);
    }

    public boolean deleteInstructor(Long id) {
        if (instructorRepository.existsById(id)) {
            instructorRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
