package com.example.studentcrud;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
@SpringBootApplication
public class StudentCrudApplication {
    public static void main(String[] args) { SpringApplication.run(StudentCrudApplication.class, args); }
    @Bean CommandLineRunner seed(StudentRepository repository) {
        return args -> { if (repository.count() == 0) {
            repository.save(new Student("Aarav Patil", "aarav@example.com", "Electronics"));
            repository.save(new Student("Neha Sharma", "neha@example.com", "Computer Science"));
        }};
    }
}
