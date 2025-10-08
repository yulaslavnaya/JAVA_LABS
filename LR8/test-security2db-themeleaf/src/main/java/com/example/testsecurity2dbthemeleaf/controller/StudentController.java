package com.example.testsecurity2dbthemeleaf.controller;

import com.example.testsecurity2dbthemeleaf.entity.Student;
import com.example.testsecurity2dbthemeleaf.repository.StudentRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import java.util.List;
import java.util.Optional;

@Slf4j
@Controller
public class StudentController  {

    @Autowired
    private StudentRepository studentRepository;

    @GetMapping("/list")
    public ModelAndView list() {
        log.info("/list -> connection");
        ModelAndView modelAndView = new ModelAndView("list-students");
        List<Student> students = studentRepository.findAll();
        modelAndView.addObject("students", students);
        return modelAndView;
    }

    @GetMapping("/addStudentForm")
    public ModelAndView addStudentForm() {
        log.info("/addStudentForm -> connection");
        ModelAndView modelAndView = new ModelAndView("add-student-form");
        modelAndView.addObject("student", new Student());
        return modelAndView;
    }

    @PostMapping("/saveStudents")
    public String saveStudents(@ModelAttribute("student") Student student) {
        log.info("/saveStudents -> connection");
        studentRepository.save(student);
        return "redirect:/list";
    }

    @GetMapping("/showUpdateForm")
    public ModelAndView showUpdateForm(@RequestParam long studentId) {
        log.info("/showUpdateForm -> connection");
        ModelAndView modelAndView = new ModelAndView("add-student-form");
        Optional<Student> studentOptional = studentRepository.findById(studentId);
        Student student = new Student();
        if (studentOptional.isPresent()) {
            student = studentOptional.get();
        }
        modelAndView.addObject("student", student);
        return modelAndView;
    }

    @GetMapping("deleteStudent")
    public String deleteStudent(@RequestParam long studentId) {
        log.info("/deleteStudent -> connection");
        studentRepository.deleteById(studentId);
        return "redirect:/list";
    }
}
