package com.codewithmosh.store;

import entity.Student;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import repository.StudentRepository;

@SpringBootTest
@AutoConfigureMockMvc
class StudentManagementSystemAppTests {

    private final StudentRepository studentRepository;
    private final MockMvc mockMvc;

    @Autowired
    StudentManagementSystemAppTests(StudentRepository studentRepository, MockMvc mockMvc) {
        this.studentRepository = studentRepository;
        this.mockMvc = mockMvc;
    }

    @Test
    void insertsInitialStudentOnStartup() {
        Assertions.assertTrue(studentRepository.existsByEmail("oussamabzzaouia4@gmail.com"));
    }

    @Test
    void studentsPageDisplaysStudentsInsertedOnStartup() throws Exception {
        mockMvc.perform(org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get("/students"))
                .andExpect(org.springframework.test.web.servlet.result.MockMvcResultMatchers.status().isOk())
                .andExpect(org.springframework.test.web.servlet.result.MockMvcResultMatchers.content()
                        .string(org.hamcrest.Matchers.containsString("Oussama")))
                .andExpect(org.springframework.test.web.servlet.result.MockMvcResultMatchers.content()
                        .string(org.hamcrest.Matchers.containsString("oussamabzzaouia4@gmail.com")));
    }

    @Test
    void homePageRedirectsToStudents() throws Exception {
        mockMvc.perform(org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get("/"))
                .andExpect(org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl("/students"));
    }

    @Test
    void createStudentFormCanSaveStudent() throws Exception {
        mockMvc.perform(org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get("/students/new"))
                .andExpect(org.springframework.test.web.servlet.result.MockMvcResultMatchers.status().isOk())
                .andExpect(org.springframework.test.web.servlet.result.MockMvcResultMatchers.content()
                        .string(org.hamcrest.Matchers.containsString("Save student")));

        mockMvc.perform(org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post("/students")
                        .param("firstname", "Test")
                        .param("lastname", "Student")
                        .param("email", "test.student@example.com"))
                .andExpect(org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl("/students"));

        Assertions.assertTrue(studentRepository.existsByEmail("test.student@example.com"));
    }

    @Test
    void studentCanBeEditedFromTheStudentsPage() throws Exception {
        Student student = studentRepository.save(
                new Student("Before", "Update", "before.update@example.com"));

        mockMvc.perform(org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get("/students"))
                .andExpect(org.springframework.test.web.servlet.result.MockMvcResultMatchers.content()
                        .string(org.hamcrest.Matchers.containsString(
                                "href=\"/students/edit/" + student.getId() + "\"")));

        mockMvc.perform(org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get(
                        "/students/edit/" + student.getId()))
                .andExpect(org.springframework.test.web.servlet.result.MockMvcResultMatchers.status().isOk())
                .andExpect(org.springframework.test.web.servlet.result.MockMvcResultMatchers.content()
                        .string(org.hamcrest.Matchers.containsString("Before")));

        mockMvc.perform(org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post(
                                "/students/" + student.getId())
                        .param("firstname", "After")
                        .param("lastname", "Update")
                        .param("email", "after.update@example.com"))
                .andExpect(org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl("/students"));

        Student updatedStudent = studentRepository.findById(student.getId()).orElseThrow();
        Assertions.assertEquals("After", updatedStudent.getFirstname());
        Assertions.assertEquals("after.update@example.com", updatedStudent.getEmail());
    }

    @Test
    void studentCanBeDeletedFromTheStudentsPage() throws Exception {
        Student student = studentRepository.save(
                new Student("To", "Delete", "to.delete@example.com"));

        mockMvc.perform(org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get("/students"))
                .andExpect(org.springframework.test.web.servlet.result.MockMvcResultMatchers.content()
                        .string(org.hamcrest.Matchers.containsString(
                                "action=\"/students/delete/" + student.getId() + "\"")));

        mockMvc.perform(org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post(
                        "/students/delete/" + student.getId()))
                .andExpect(org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl("/students"));

        Assertions.assertFalse(studentRepository.existsById(student.getId()));
    }
}
