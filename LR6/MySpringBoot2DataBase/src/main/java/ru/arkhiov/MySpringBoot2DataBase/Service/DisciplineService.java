package ru.arkhiov.MySpringBoot2DataBase.Service;

import org.springframework.stereotype.Service;
import ru.arkhiov.MySpringBoot2DataBase.Entity.Discipline;

import java.util.List;

@Service
public interface DisciplineService {
    List<Discipline> getAllDisciplines();

    Discipline saveDiscipline(Discipline discipline);

    Discipline getDisciplineById(int id);

    void deleteDisciplineById(int id);
}
