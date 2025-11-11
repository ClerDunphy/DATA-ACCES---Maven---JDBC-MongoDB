package controller;

import model.ExGroup;
import model.Excursion;
import model.Review;
import model.Teacher;
import model.exceptions.ExcursionException;
import org.bson.Document;
import service.ExcursionService;
import service.GroupService;
import service.ReviewService;
import service.TeacherService;
import view.ConsolaView;

import java.sql.Date;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

// Coordinates UI-Service

public class ExcursionsController {
    private final ConsolaView view;
    private final TeacherService serviceTeacher;
    private final GroupService serviceGroup;
    private final ExcursionService serviceExcursion;
    private final ReviewService serviceReview;

    public ExcursionsController(ConsolaView view, TeacherService serviceTeacher, GroupService serviceGroup, ExcursionService serviceExcursion, ReviewService serviceReview) {
        this.view = view;
        this.serviceTeacher = serviceTeacher;
        this.serviceGroup = serviceGroup;
        this.serviceExcursion = serviceExcursion;
        this.serviceReview = serviceReview;
    }

    public void run() {
        int op;
        do {
            op = view.menu();
            try {
                switch (op) {
                    case 1 -> createTeacher();
                    case 2 -> createGroup();
                    case 3 -> deleteGroup();
                    case 4 -> createExcursion();
                    case 5 -> deleteExcursion();
                    case 6 -> modExcursion();
                    case 7 -> listExcursions();
                    case 8 -> listExcursionsDate();
                    case 9 -> createReview();
                    case 10 -> listReviewsRange();
                    case 11 -> Goodbye();
                    default -> view.error("Invalid option. Try again");
                }
            } catch (ExcursionException e) {
                view.error("Atention!: " + e.getMessage());
            } catch (RuntimeException e) {
                view.error("Error: " + e.getMessage());
            }
        } while (op != 11);
    }

    // METHODS
    LocalDate today = LocalDate.now();
    LocalDate limitDate = LocalDate.of(2026, 6, 18);

    private void Goodbye() {
        String message = String.format("Goodbye. Session ended at %s on %s",
                LocalDateTime.now().format(DateTimeFormatter.ofPattern("HH:mm")),
                LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
        System.out.println(message);
    }

    private void createTeacher() {
        String firstName = view.askData("First name");
        String lastName = view.askData("Last name");
        String telephone = view.askData("Telephone");
        Date birthDate = view.askDate("Birth date (yyyy-MM-dd)");

        Integer id = serviceTeacher.createTeacher(firstName, lastName, telephone, birthDate);
        view.info("Teacher created with id: " + id);
    }

    private void createGroup() {
        String nameCourse = view.askData("Name of course");
        String phaseGroup = view.askData("Phase of group");
        int studentsNum = view.askInt("Number of students");

        Integer id = serviceGroup.createGroup(nameCourse, phaseGroup, studentsNum);
        view.info("Group created with id: " + id);
    }

    // Can only delete if there's no associated excursions
    private void deleteGroup() {
        List<ExGroup> groupList = serviceGroup.listGroups();
        view.printGroups(groupList);

        List<Excursion> excursionsList = serviceExcursion.listExcursions();

        int idGroup = view.askInt("Id of the group");
        var encontrado = false;

        for (ExGroup group : groupList) {

            if (group.getTempId() == idGroup) {
                encontrado = true;
                var dbIdGroup = group.getIdGroup();
                serviceGroup.deleteGroup(dbIdGroup);
                view.info("Group deleted with id: " + idGroup);
            }
            break;
        }
        if (!encontrado) {
            System.out.println("The id group isn't in the Data Base.");
        }
    }

    // Assign teachers now, repeating until the user enters "0".
    // The excursion date must be between today and 18/06/2026
    private void createExcursion() {
        Date dateEx;
        LocalDate excursionDateValidation;

        // Input of data (only one group)
        String destination = view.askData("Destination");
        String duration = view.askData("Duration");
        // Date verification
        while (true) {
            dateEx = view.askDate("Date of the excursion (yyyy-MM-dd)");
            excursionDateValidation = dateEx.toLocalDate();

            if (!excursionDateValidation.isBefore(today) && !excursionDateValidation.isAfter(limitDate)) {
                break;
            }
            view.info("Enter a valid input for date.");
        }
        Double amount = view.askDouble("Amount");

// Show the list of groups for easier use
        List<ExGroup> groupList = serviceGroup.listGroups();
        view.printGroups(groupList);
// Validation of id groud
        int idGroup;
        while (true) {
            idGroup = view.askInt("Select Id of group for going to excursion");
            if (idGroup <= groupList.size() && idGroup > 0) {
                break;
            }
            view.info("Enter a valid input for Id group");
        }
        // Before execute query, assignment of teacher(s) to the excursion
        System.out.println("Proceed to input teacher(s) to the excursion: ");
        List<Teacher> teacherList = serviceTeacher.listTeachers();
        view.printTeachers(teacherList);

        List<Teacher> teachersForEx = new ArrayList<>();

        int idTeach;
        boolean next = true;
        while (next) {
            idTeach = view.askInt("Which teacher do you want to add to the excursion? (write id) \n Press '0' to exit");
            for (Teacher teacher : teacherList) {
                if (teacher.getTempID() == idTeach) {
                    teachersForEx.add(teacher);
                    System.out.println("Teacher with id " + idTeach + " added");
                }
            }
            if (idTeach == 0 && teachersForEx.isEmpty()) {
                view.info("You need al least one teacher to add an excursion.");
                continue;
            }
            if (idTeach == 0 && teachersForEx.size() > 0) {
                next = false;
            }
        }

        // Once all data is validated, proceed to add it to DB
        Integer id = serviceExcursion.createExcursion(destination, duration, dateEx, amount, idGroup);
        view.info("Excursion created with id: " + id);

        List<Excursion> excursionsList = serviceExcursion.listExcursions();

        teachersForEx.forEach(teacher -> {
                    serviceExcursion.createTeachersAndExc(excursionsList.getLast().getIdExcursion(), teacher.getIdTeacher());
                }
        );
    }

    // Only if excursion is not finished
    private void deleteExcursion() {
        List<Excursion> groupExcursions = serviceExcursion.listExcursions();
        view.printExc(groupExcursions);

        int idEx = view.askInt("Id of the excursion to delete");
        var encontrado = false;

        for (Excursion excursion : groupExcursions) {
            if (excursion.getTempId() == idEx) {
                if (!excursion.getExStatus().equalsIgnoreCase("Finished")) {
                    int dbIdGroup = excursion.getIdExcursion();
                    serviceExcursion.deleteExc(dbIdGroup);
                    view.info("Group deleted with id: " + idEx);
                } else {
                    view.info("The excursion is finished and you can't delete it");
                }
                encontrado = true;
                break;
            }
        }
        if (!encontrado) {
            view.info("The id excursion isn't in the Data Base.");
        }
    }

    // User only can modify date if the excursion is finished
    private void modExcursion() {
        List<Excursion> groupExcursions = serviceExcursion.listExcursions();
        view.printExc(groupExcursions);

        Date dateEx;
        int idEx = view.askInt("Id of the excursion to change date");
        boolean encontrado = false;

        for (Excursion excursion : groupExcursions) {
            if (excursion.getTempId() == idEx) {
                encontrado = true;

                if (!excursion.getExStatus().equalsIgnoreCase("Finished")) {
                    view.info("The excursion isn't finished, you can't change date");
                    break;
                }

                int dbIdEx = excursion.getIdExcursion();

                while (true) {
                    dateEx = view.askDate("New date of the excursion (yyyy-MM-dd)");
                    LocalDate excursionDateValidation = dateEx.toLocalDate();

                    if (!excursionDateValidation.isBefore(today) && !excursionDateValidation.isAfter(limitDate)) {
                        break;
                    }
                    view.info("Enter a valid input for date.");
                }

                serviceExcursion.changeDate(dateEx, dbIdEx);
                view.info("Date change in excursion with id: " + idEx);
                break;
            }
        }

        if (!encontrado) {
            System.out.println("The id excursion isn't in the Data Base.");
        }
    }

    private void listExcursions() {
        serviceExcursion.showInfo();
    }

    private void listExcursionsDate() {
        Date start = view.askDate("Enter start date (yyyy-mm-dd)");
        Date end = view.askDate("Enter end date (yyyy-mm-dd)");

        List<Excursion> excursionsList = serviceExcursion.listExcursionsBetween(start, end);

        if (excursionsList.isEmpty()) {
            view.info("No excursions found between " + start + " and " + end);
        } else {
            view.printExc(excursionsList);
        }
    }

    // Creation of document with ID, comment, score (1-10) and data current; brand excursion with a finalized in MySQL
// IdReview = IdExcursion
    private void createReview() {
        List<Excursion> groupExcursions = serviceExcursion.listExcursions();
        view.printExc(groupExcursions);

        int id = view.askInt("Choose an excursion ID for review:");
        int dbIdEx = 0;
        boolean found = false;
        Excursion excursionFinish = null;

        while (true) {
            for (Excursion excursion : groupExcursions) {
                if (excursion.getTempId() == id) {
                    dbIdEx = excursion.getIdExcursion();
                    excursionFinish = excursion;
                    found = true;
                    break;
                }
            }
            if (found) {
                break;
            } else {
                view.info("Choose a valid ID");
            }
        }

        String review = view.askData("Write your review");
        int rating;
        while (true) {
            rating = view.askInt("Rate the excursion experience");
            if (id > 0 && id < 10) {
                break;
            }
            view.info("Insert a rate between 0-10");
        }

        Document doc = Review.create(dbIdEx, review, rating);
        serviceReview.createCol(doc);
        System.out.println("Inserted: " + Review.resumen(doc));

        serviceExcursion.updateStatusFinished(excursionFinish);
        view.info("Excursion updated to finished");
    }

    private void listReviewsRange() {
        int min = view.askInt("Min punctuation");
        int max = view.askInt("Max punctuation");

        List<Document> list = serviceReview.searchByRating(min, max);

        if (list.isEmpty()) {
            System.out.println("No reviews between rating " + min + " y " + max);
        } else {
            System.out.println("Reviews find:");
            list.forEach(d -> System.out.println(Review.resumen(d)));
        }

    }

}