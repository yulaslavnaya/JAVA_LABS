package ru.arkhiov.MySpringBoot2DataBase.Service;

import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ru.arkhiov.MySpringBoot2DataBase.DAO.DisciplineDAO;
import ru.arkhiov.MySpringBoot2DataBase.Entity.Discipline;

import java.util.List;

@Service
public class DisciplineServiceImpl implements DisciplineService {
    @Autowired
    private DisciplineDAO disciplineDAO;

    @Override
    @Transactional
    public List<Discipline> getAllDisciplines() {
        return disciplineDAO.getAllDisciplines();
    }

    @Override
    @Transactional
    public Discipline getDisciplineById(int id) {
        return disciplineDAO.getDisciplineById(id);
    }

    @Override
    @Transactional
    public Discipline saveDiscipline(Discipline discipline) {
        return disciplineDAO.saveDiscipline(discipline);
    }

    @Override
    @Transactional
    public void deleteDisciplineById(int id) {
        disciplineDAO.deleteDisciplineById(id);
    }
}
