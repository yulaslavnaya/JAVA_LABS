package ru.arkhiov.MySpringBoot2DataBase.DAO;

import org.springframework.stereotype.Repository;
import ru.arkhiov.MySpringBoot2DataBase.Entity.Student;

import java.util.List;

@Repository
public interface StudentDAO {

    List<Student> getAllStudents();

    Student saveStudent(Student student);

    Student getStudentById(int id);

    void deleteStudentById(int id);
}
