package com.packt.courseplatform.web;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.packt.courseplatform.domain.Course;
import com.packt.courseplatform.domain.CourseRepository;

@RestController
public class CourseController {
    private final CourseRepository repository;

    public CourseController(CourseRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/courses")
    public Iterable<Course> getCourses() {
        return repository.findAll();
    }
}
