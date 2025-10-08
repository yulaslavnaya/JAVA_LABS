package ru.arkhiov.MySpringBoot2DataBase.Controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.arkhiov.MySpringBoot2DataBase.Entity.Discipline;
import ru.arkhiov.MySpringBoot2DataBase.Service.DisciplineService;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api")
public class DisciplineController {

    @Autowired
    private DisciplineService disciplineService;

    @GetMapping("/disciplines")
    public ResponseEntity<List<Discipline>> getDisciplines() {
        try {
            List<Discipline> disciplines = disciplineService.getAllDisciplines();
            log.info("Данные дисциплин: {}", disciplines);
            return new ResponseEntity<>(disciplines, HttpStatus.OK);
        } catch (Exception e) {
            log.error("Ошибка получения списка дисциплин: {}", e.getMessage());
            return new ResponseEntity<>(null, HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("/disciplines/{id}")
    public ResponseEntity<Discipline> getDiscipline(@PathVariable int id) {
        try {
            Discipline discipline = disciplineService.getDisciplineById(id);
            if (discipline == null) {
                log.error("Дисциплина с ID {} не найден", id);
                return new ResponseEntity<>(null, HttpStatus.NOT_FOUND);
            }

            log.info("Данные дисциплины с ID {}: {}", id, discipline);
            return new ResponseEntity<>(discipline, HttpStatus.OK);
        } catch (Exception e) {
            log.error("Ошибка получения дисциплины: {}", e.getMessage());
            return new ResponseEntity<>(null, HttpStatus.BAD_REQUEST);
        }
    }

    @PostMapping("/disciplines")
    public ResponseEntity<Discipline> addDiscipline(@RequestBody Discipline discipline) {
        try {
            Discipline savedDiscipline = disciplineService.saveDiscipline(discipline);
            log.info("Дисциплина успешно создана: {}", savedDiscipline);
            return new ResponseEntity<>(savedDiscipline, HttpStatus.OK);
        } catch (Exception e) {
            log.error("Ошибка при создании дисциплины: {}", e.getMessage());
            return new ResponseEntity<>(null, HttpStatus.BAD_REQUEST);
        }
    }

    @PutMapping("/disciplines")
    public ResponseEntity<Discipline> updateDiscipline(@RequestBody Discipline discipline) {
        try {
            // Проверяем, существует ли дисциплина
            Discipline existingDiscipline = disciplineService.getDisciplineById(discipline.getId());
            if (existingDiscipline == null) {
                log.error("Дисциплина с ID {} не найдена", discipline.getId());
                return new ResponseEntity<>(null, HttpStatus.NOT_FOUND);
            }

            Discipline updatedDiscipline = disciplineService.saveDiscipline(discipline);
            log.info("Дисциплина с ID {} успешно обновлена", discipline.getId());
            return new ResponseEntity<>(updatedDiscipline, HttpStatus.OK);
        } catch (Exception e) {
            log.error("Ошибка при обновлении дисциплины: {}", e.getMessage());
            return new ResponseEntity<>(null, HttpStatus.BAD_REQUEST);
        }
    }

    @DeleteMapping("/disciplines/{id}")
    public ResponseEntity<?> deleteDiscipline(@PathVariable int id) {
        try {
            // Проверяем, существует ли дисциплина
            Discipline existingDiscipline = disciplineService.getDisciplineById(id);
            if (existingDiscipline == null) {
                log.error("Дисциплина с ID {} не найдена", id);
                return new ResponseEntity<>(null, HttpStatus.NOT_FOUND);
            }

            disciplineService.deleteDisciplineById(id);
            log.info("Дисциплина с ID {} успешно удалена", id);
            return new ResponseEntity<>(HttpStatus.OK);
        } catch (Exception e) {
            log.error("Ошибка при удалении дисциплины: {}", e.getMessage());
            return new ResponseEntity<>(null, HttpStatus.BAD_REQUEST);
        }
    }
}
