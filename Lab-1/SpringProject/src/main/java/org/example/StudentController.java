package org.example;

import java.util.List;
import org.springframework.stereotype.Component;
@Component
public class StudentController {
    private StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }
    public void addStudent(Student student) {
        service.addStudents(student);
    }
    public List<Student> getAllStudents() {
        return service.getAllStudents();
    }
}
