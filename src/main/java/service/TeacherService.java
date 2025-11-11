package service;

import dao.TeacherDaoJdbc;
import model.Teacher;
import model.exceptions.ExcursionException;

import java.sql.Date;
import java.util.List;

public class TeacherService {
    private final TeacherDaoJdbc dao = new TeacherDaoJdbc();

    // New teacher with validation methods
    public Integer createTeacher(String firstName, String lastName, String telephone, Date birthDate){
        validationData(firstName, lastName, telephone, birthDate);
        return dao.create(new Teacher(firstName, lastName, telephone, birthDate));
    }

    // List teachers
    public List<Teacher> listTeachers(){
        return dao.findAll();
    }

    public void validationData(String firstName, String lastName, String telephone, Date birthDate){
        if(firstName==null||firstName.isBlank())
            throw new ExcursionException("Name is mandatory.");
        if(lastName==null||lastName.isBlank())
            throw new ExcursionException("Last name is mandatory.");
        if(telephone==null||telephone.isBlank())
            throw new ExcursionException("Telephone is mandatory.");
        /* if(birthDate==null||birthDate.isBlank())
            throw new ExcursionException("Birth date is mandatory."); */
    }
}
