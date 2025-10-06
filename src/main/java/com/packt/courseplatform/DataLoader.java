//package com.packt.courseplatform;
//
//import java.util.List;
//
//import org.springframework.boot.context.event.ApplicationReadyEvent;
//import org.springframework.context.event.EventListener;
//import org.springframework.stereotype.Component;
//
//import com.packt.courseplatform.domain.AppUser;
//import com.packt.courseplatform.domain.AppUserRepository;
//import com.packt.courseplatform.domain.Course;
//import com.packt.courseplatform.domain.CourseRepository;
//import com.packt.courseplatform.domain.Student;
//import com.packt.courseplatform.domain.StudentRepository;
//
//@Component
//public class DataLoader {
//
//    private final CourseRepository courseRepository;
//    private final StudentRepository studentRepository;
//    private final AppUserRepository userRepository;
//
//    public DataLoader(CourseRepository courseRepository, StudentRepository studentRepository, AppUserRepository userRepository) {
//        this.courseRepository = courseRepository;
//        this.studentRepository = studentRepository;
//        this.userRepository = userRepository;
//    }
//
//    @EventListener(ApplicationReadyEvent.class)
//    public void loadData() {
//        Student s1 = new Student("Alice", "Anderson", "alice@example.com");
//        Student s2 = new Student("Bob", "Brown", "bob@example.com");
//        studentRepository.saveAll(List.of(s1, s2));
//
//        Course c1 = new Course("CS101", "Intro to Programming", "Basics of Java", "Dr. Smith", 2025, 5);
//        Course c2 = new Course("MATH201", "Discrete Math", "Logic and Proofs", "Prof. Lee", 2025, 4);
//        courseRepository.saveAll(List.of(c1, c2));
//
//        userRepository.save(new AppUser("student", "$2a$10$NVM0n8ElaRgg7zWO1CxUdei7vWoPg91Lz2aYavh9.f9q0e4bRadue", "USER"));
//        userRepository.save(new AppUser("admin", "$2a$10$8cjz47bjbR4Mn8GMg9IZx.vyjhLXR/SKKMSZ9.mP9vpMu0ssKi8GW", "ADMIN"));
//
//        System.out.println("✅ Demo data loaded successfully.");
//    }
//}
