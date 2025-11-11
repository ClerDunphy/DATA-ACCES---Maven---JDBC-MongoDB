package service;

import dao.ExcursionDaoJdbc;
import model.Excursion;
import model.exceptions.ExcursionException;

import java.sql.Date;
import java.time.format.DateTimeParseException;
import java.util.List;

public class ExcursionService {
    private final ExcursionDaoJdbc dao = new ExcursionDaoJdbc();

    // New excursion with validation methods
    public Integer createExcursion(String destination, String duration, Date dayDate, double amount, int idGroup) {
        validationData(destination, duration);
        return dao.create(new Excursion(destination, duration, dayDate, amount, null, idGroup));
    }

    public Integer createTeachersAndExc(int idExc, int idTeach) {
        return dao.teachersAndExc(idExc, idTeach);
    }

    // List excursions
    public List<Excursion> listExcursions() {
        return dao.findAll("SELECT IdExcursion, Destination, Duration, DayDate, Amount, ExStatus, IdGroup FROM excursions");
    }

    // List excursions not finished
    public List<Excursion> listExcursionsNotFinished() {
        return dao.findAll("SELECT * FROM excursions WHERE ExStatus NOT LIKE 'Finished'");
    }

    // Delete excursions
    public void deleteExc(Integer id) {
        dao.delete(id);
    }

    public void updateStatusFinished(Excursion E) {
        dao.update(E);
    }

    public void validationData(String destination, String duration) {
        if (destination == null || destination.isBlank())
            throw new ExcursionException("Destination is mandatory.");
        if (duration == null || duration.isBlank())
            throw new ExcursionException("Duration is mandatory.");
    }

    public void changeDate(Date date, int id) {
        dao.changeDate(date, id);
    }

    public void showInfo() {
        List<String> infoList = dao.excursionsAndTeachers();

        infoList.forEach(i -> {
            System.out.println(i);
        });
    }

    public List<Excursion> listExcursionsBetween(Date start, Date end) {
        validationDate(start);
        validationDate(end);
        return dao.findByDateRange(start, end);
    }

    public void validationDate(Date date) {
        if (date == null)
            throw new ExcursionException("Date is mandatory.");
    }
}
