package org.example.bai3session04.dto;

import org.example.bai3session04.entity.CourseStatus;

public class CourseCreateRequest {
    private String title;
    private CourseStatus status;
    private Long instructorId;

    public CourseCreateRequest() {
    }

    public CourseCreateRequest(String title, CourseStatus status, Long instructorId) {
        this.title = title;
        this.status = status;
        this.instructorId = instructorId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public CourseStatus getStatus() {
        return status;
    }

    public void setStatus(CourseStatus status) {
        this.status = status;
    }

    public Long getInstructorId() {
        return instructorId;
    }

    public void setInstructorId(Long instructorId) {
        this.instructorId = instructorId;
    }
}
