package service;
import java.util.List;
import entity.Student;

public interface StudentService  {
    List<Student> getAllStudent() ;
    Student saveStudent(Student student);
    Student getStudentById(Long id);
    Student updateStudent(Student student);
    Student deleteStudent(Student student);
}
