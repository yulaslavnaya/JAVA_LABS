package ru.arkhiov.MySpringBoot2DataBase.Service;

import org.springframework.stereotype.Service;
import ru.arkhiov.MySpringBoot2DataBase.Entity.Student;

import java.util.List;

@Service
public interface StudentService {
    List<Student> getAllStudents();

    Student saveStudent(Student student);

    Student getStudentById(int id);

    void deleteStudentById(int id);
}
