package service;

import dao.ExGroupDaoJdbc;
import dao.ExcursionDaoJdbc;
import model.ExGroup;
import model.Excursion;
import model.exceptions.ExcursionException;

import java.util.ArrayList;
import java.util.List;

public class GroupService {
    private final ExGroupDaoJdbc dao = new ExGroupDaoJdbc();

    // New group with validation methods
    public Integer createGroup(String nameCourse, String phaseGroup, int studentsNumber) {
        validationData(nameCourse, phaseGroup);
        return dao.create(new ExGroup(nameCourse, phaseGroup, studentsNumber));
    }

    // List excursions
    public List<ExGroup> listGroups() {
        return dao.findAll();
    }

    // Delete excursions
    public boolean deleteGroup(Integer id) {
        return dao.delete(id);
    }

    public void validationData(String nameCourse, String phaseGroup) {
        if (nameCourse == null || nameCourse.isBlank())
            throw new ExcursionException("Name course is mandatory.");
        if (phaseGroup == null || phaseGroup.isBlank())
            throw new ExcursionException("Phase group is mandatory.");
    }
}
