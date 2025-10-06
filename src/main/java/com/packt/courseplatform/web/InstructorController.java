package com.packt.courseplatform.web;

import com.packt.courseplatform.domain.*;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class InstructorController {

    private final InstructorRepository repository;

    public InstructorController(InstructorRepository repository) {
        this.repository = repository;
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/instructors")
    public Iterable<Instructor> getInstructors() {
        return repository.findAll();
    }
}
