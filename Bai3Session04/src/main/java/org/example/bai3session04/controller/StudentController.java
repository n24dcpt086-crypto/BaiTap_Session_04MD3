package org.example.bai3session04.controller;

import org.example.bai3session04.dto.ApiResponse;
import org.example.bai3session04.dto.StudentCreateRequest;
import org.example.bai3session04.entity.Student;
import org.example.bai3session04.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/students")
public class StudentController {
    private final StudentService studentService;

    @Autowired
    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<Student>>> getAllStudents() {
        List<Student> students = studentService.findAllStudents();
        return ResponseEntity.ok(ApiResponse.success("Lấy danh sách sinh viên thành công", students));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Student>> getStudentById(@PathVariable Long id) {
        Optional<Student> student = studentService.findStudentById(id);
        if (student.isPresent()) {
            return ResponseEntity.ok(ApiResponse.success("Tìm thấy sinh viên", student.get()));
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(ApiResponse.error("Không tìm thấy sinh viên với id: " + id));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Student>> createStudent(@RequestBody StudentCreateRequest req) {
        Student created = studentService.createStudent(req);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Tạo sinh viên thành công", created));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Student>> updateStudent(@PathVariable Long id, @RequestBody StudentCreateRequest req) {
        Student updated = studentService.updateStudent(id, req);
        if (updated != null) {
            return ResponseEntity.ok(ApiResponse.success("Cập nhật sinh viên thành công", updated));
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(ApiResponse.error("Không tìm thấy sinh viên với id: " + id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteStudent(@PathVariable Long id) {
        boolean deleted = studentService.deleteStudent(id);
        if (deleted) {
            return ResponseEntity.ok(ApiResponse.success("Xóa sinh viên thành công", null));
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(ApiResponse.error("Không tìm thấy sinh viên với id: " + id));
    }
}
