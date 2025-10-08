package ru.arkhiov.MySpringBoot2DataBase.Controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.arkhiov.MySpringBoot2DataBase.Entity.Student;
import ru.arkhiov.MySpringBoot2DataBase.Service.StudentService;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api")
public class StudentController {

    @Autowired
    private StudentService studentService;

    @GetMapping("/students")
    public ResponseEntity<List<Student>> getStudents() {
        try {
            List<Student> students = studentService.getAllStudents();
            log.info("Данные студентов: {}", students);
            return new ResponseEntity<>(students, HttpStatus.OK);
        } catch (Exception e) {
            log.error("Ошибка получения списка студентов: {}", e.getMessage());
            return new ResponseEntity<>(null, HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("/students/{id}")
    public ResponseEntity<Student> getStudent(@PathVariable int id) {
        try {
            Student student = studentService.getStudentById(id);
            if (student == null) {
                log.error("Студент с ID {} не найден", id);
                return new ResponseEntity<>(null, HttpStatus.NOT_FOUND);
            }

            log.info("Данные студента с ID {}: {}", id, student);
            return new ResponseEntity<>(student, HttpStatus.OK);
        } catch (Exception e) {
            log.error("Ошибка получения студента: {}", e.getMessage());
            return new ResponseEntity<>(null, HttpStatus.BAD_REQUEST);
        }
    }

    @PostMapping("/students")
    public ResponseEntity<Student> addStudent(@RequestBody Student student) {
        try {
            Student savedStudent = studentService.saveStudent(student);
            log.info("Студент успешно создан");
            return new ResponseEntity<>(savedStudent, HttpStatus.OK);
        } catch (Exception e) {
            log.error("Ошибка при создании студента: {}", e.getMessage());
            return new ResponseEntity<>(null, HttpStatus.BAD_REQUEST);
        }
    }

    @PutMapping("/students")
    public ResponseEntity<Student> updateStudent(@RequestBody Student student) {
        try {
            // Проверяем, существует ли студент
            Student existingStudent = studentService.getStudentById(student.getId());
            if (existingStudent == null) {
                log.error("Студент с ID {} не найден", student.getId());
                return new ResponseEntity<>(null, HttpStatus.NOT_FOUND);
            }

            Student updatedStudent = studentService.saveStudent(student);
            log.info("Студент с ID {} успешно обновлен", student.getId());
            return new ResponseEntity<>(updatedStudent, HttpStatus.OK);
        } catch (Exception e) {
            log.error("Ошибка при обновлении студента: {}", e.getMessage());
            return new ResponseEntity<>(null, HttpStatus.BAD_REQUEST);
        }
    }

    @DeleteMapping("/students/{id}")
    public ResponseEntity<?> deleteStudent(@PathVariable int id) {
        try {
            // Проверяем, существует ли студент
            Student existingStudent = studentService.getStudentById(id);
            if (existingStudent == null) {
                log.error("Студент с ID {} не найден", id);
                return new ResponseEntity<>(null, HttpStatus.NOT_FOUND);
            }

            studentService.deleteStudentById(id);
            log.info("Студент с ID {} успешно удален", id);
            return new ResponseEntity<>(HttpStatus.OK);
        } catch (Exception e) {
            log.error("Ошибка при удалении студента: {}", e.getMessage());
            return new ResponseEntity<>(null, HttpStatus.BAD_REQUEST);
        }
    }
}
