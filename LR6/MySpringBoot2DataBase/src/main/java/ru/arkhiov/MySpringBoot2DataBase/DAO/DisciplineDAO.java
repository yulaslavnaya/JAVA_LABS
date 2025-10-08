package ru.arkhiov.MySpringBoot2DataBase.DAO;

import org.springframework.stereotype.Repository;
import ru.arkhiov.MySpringBoot2DataBase.Entity.Discipline;

import java.util.List;

@Repository
public interface DisciplineDAO {

    List<Discipline> getAllDisciplines();

    Discipline saveDiscipline(Discipline discipline);

    Discipline getDisciplineById(int id);

    void deleteDisciplineById(int id);
}
