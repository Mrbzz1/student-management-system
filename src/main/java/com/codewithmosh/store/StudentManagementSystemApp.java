package com.codewithmosh.store;

import entity.Student;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import repository.StudentRepository;

@SpringBootApplication(scanBasePackages = {
        "com.codewithmosh.store",
        "controller",
        "entity",
        "repository",
        "service",
        "serviceImpl"
})
@EntityScan(basePackages = "entity")
@EnableJpaRepositories(basePackages = "repository")
public class StudentManagementSystemApp implements CommandLineRunner {

    private final StudentRepository studentRepository;

    public StudentManagementSystemApp(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public static void main(String[] args) {
        SpringApplication.run(StudentManagementSystemApp.class, args);
    }

    @Override
    public void run(String... args) {
        String email = "oussamabzzaouia4@gmail.com";
        if (!studentRepository.existsByEmail(email)) {
            studentRepository.save(new Student("Oussama", "Bezzaouia", email));
        }
        String secondEmail = "hhahha@jzdghj.com";
        if (!studentRepository.existsByEmail(secondEmail)) {
            studentRepository.save(new Student("hahah", "hahaha", secondEmail));
        }
    }
}
