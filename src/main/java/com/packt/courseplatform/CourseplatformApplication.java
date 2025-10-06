package com.packt.courseplatform;

import java.util.Arrays;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.packt.courseplatform.domain.AppUser;
import com.packt.courseplatform.domain.AppUserRepository;
import com.packt.courseplatform.domain.Course;
import com.packt.courseplatform.domain.CourseRepository;
import com.packt.courseplatform.domain.Instructor;
import com.packt.courseplatform.domain.InstructorRepository;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;

@SpringBootApplication
public class CourseplatformApplication {
    private static final Logger logger = LoggerFactory.getLogger(CourseplatformApplication.class);
    private final CourseRepository repository;
    private final InstructorRepository irepository;
    private final AppUserRepository urepository;

    public CourseplatformApplication(CourseRepository repository, InstructorRepository irepository,
                                     AppUserRepository urepository) {
        this.repository = repository;
        this.irepository = irepository;
        this.urepository = urepository;
    }

    public static void main(String[] args) {
        SpringApplication.run(CourseplatformApplication.class, args);
    }

    @EventListener(ApplicationReadyEvent.class)
    public void initData() {
        Instructor inst1 = new Instructor("Alice", "Anderson");
        Instructor inst2 = new Instructor("Bob", "Brown");
        irepository.saveAll(Arrays.asList(inst1, inst2));

        repository.save(new Course("Intro to Programming", "CS101", "Basics of programming in Java", 5, inst1));
        repository.save(new Course("Data Structures", "CS201", "Arrays, lists, trees and graphs", 6, inst2));
        repository.save(new Course("Databases", "CS301", "Relational databases and SQL", 5, inst2));


        for (Course c : repository.findAll()) {
            logger.info("title: {}, code: {}", c.getTitle(), c.getCode());
        }

    }
}
