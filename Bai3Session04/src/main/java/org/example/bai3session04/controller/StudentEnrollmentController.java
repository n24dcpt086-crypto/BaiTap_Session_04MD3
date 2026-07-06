package org.example.bai3session04.controller;

import org.example.bai3session04.dto.ApiResponse;
import org.example.bai3session04.dto.StudentEnrollmentCreateRequest;
import org.example.bai3session04.entity.StudentEnrollment;
import org.example.bai3session04.service.StudentEnrollmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/enrollments")
public class StudentEnrollmentController {
    private final StudentEnrollmentService enrollmentService;

    @Autowired
    public StudentEnrollmentController(StudentEnrollmentService enrollmentService) {
        this.enrollmentService = enrollmentService;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<StudentEnrollment>>> getAllEnrollments() {
        List<StudentEnrollment> enrollments = enrollmentService.findAllEnrollments();
        return ResponseEntity.ok(ApiResponse.success("Lấy danh sách đăng ký thành công", enrollments));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<StudentEnrollment>> getEnrollmentById(@PathVariable Long id) {
        Optional<StudentEnrollment> enrollment = enrollmentService.findEnrollmentById(id);
        if (enrollment.isPresent()) {
            return ResponseEntity.ok(ApiResponse.success("Tìm thấy đăng ký", enrollment.get()));
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(ApiResponse.error("Không tìm thấy đăng ký với id: " + id));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<StudentEnrollment>> createEnrollment(@RequestBody StudentEnrollmentCreateRequest req) {
        StudentEnrollment created = enrollmentService.createEnrollment(req);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Đăng ký khóa học thành công", created));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteEnrollment(@PathVariable Long id) {
        boolean deleted = enrollmentService.deleteEnrollment(id);
        if (deleted) {
            return ResponseEntity.ok(ApiResponse.success("Xóa đăng ký thành công", null));
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(ApiResponse.error("Không tìm thấy đăng ký với id: " + id));
    }
}
