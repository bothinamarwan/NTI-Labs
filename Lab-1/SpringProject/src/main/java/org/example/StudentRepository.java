package org.example;
import org.springframework.stereotype.Component;
import java.util.ArrayList;
import java.util.List;
@Component
public class StudentRepository {
    private List<Student> students = new ArrayList<>() ;
        public void Add(Student student) {
            students.add(student);
        }
            public List<Student> getAll() {
                return students;

        }

    }

