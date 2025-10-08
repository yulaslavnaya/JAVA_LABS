package com.example.MyUIRestDBService.dao;

import com.example.MyUIRestDBService.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Integer> {
}
