package view;

import model.ExGroup;
import model.Excursion;
import model.Teacher;

import java.sql.Date;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class ConsolaView {
    private final Scanner sc = new Scanner(System.in);

    // Shows main menu
    public int menu() {
        System.out.println("""             
                1. Add teacher
                2. Add group
                3. Remove group
                4. Add excursion
                5. Remove excursion
                6. Modify excursion
                7. List all excursions with the first and last names of the responsible teachers
                8. List completed excursions that took place between two given dates
                9. Write review
                10. List reviews within a given rating range
                11. Exit
                """);
        return readInt();
    }

    // Read an integer from the keyboard and repeat until it is valid.
    private int readInt() {
        while (true) {
            String s = sc.nextLine().trim();
            try {
                return Integer.parseInt(s);
            } catch (InputMismatchException e) {
                System.out.println("Enter a valid integer: ");
            }
        }
    }

    // Ask for data to the user
    public String askData(String data) {
        System.out.print(data + ": ");
        return sc.nextLine().trim();
    }

    public Date askDate(String dateEx) {
        while (true) {
            System.out.print(dateEx + ": ");
            String input = sc.nextLine();
            try {
                return Date.valueOf(input);
            } catch (IllegalArgumentException e) {
                System.out.println("Formato inválido, usa yyyy-MM-dd. Intenta de nuevo.");
            }
        }
    }

    public Double askDouble(String s) {
        Double input = null;
        while (input == null) {
            System.out.print(s + ": ");
            try {
                input = sc.nextDouble();
            } catch (InputMismatchException e) {
                System.out.println("Enter a valid " + s + "(ex: 10.60)");
                sc.nextLine();
            }
        }
        sc.nextLine();
        return input;
    }

    // Ask for integer to the user, validating that it is entered correctly
    public int askInt(String data) {
        int input = 0;
        System.out.print(data + ": ");
        input = sc.nextInt();
        sc.nextLine();
        return input;
    }

    // Method for reading info messages
    public void info(String msg) {
        System.out.println(msg);
    }

    // Method to show error messages
    public void error(String msg) {
        System.out.println("ERROR: " + msg);
    }

    // Method for show group list
    public void printGroups(List<ExGroup> groupList) {
        System.out.printf("%-7s %-20s %-20s %-20s%n", "TempId", "NameCourse", "PhaseGroup", "StudentsNumber");
        for (ExGroup group : groupList) {
            System.out.printf("%-7d %-20s %-20s %-20d%n",
                    group.getTempId(),
                    group.getNameCourse(),
                    group.getPhaseGroup(),
                    group.getStudentsNumber());
        }

    }

    public void printTeachers(List<Teacher> teacherList) {
        System.out.printf("Id\t\tFirst Name\t\tLast Name");
        System.out.println("");
        for (Teacher teacher : teacherList) {
            System.out.printf("%d\t\t%s\t\t%s\n",
                    teacher.getTempID(),
                    teacher.getFirstName(),
                    teacher.getLastName());
        }
    }

    public void printExc(List<Excursion> excList) {
        System.out.printf("Id\t\tDestination\t\tDate\t\tStatus");
        System.out.println("");
        for (Excursion excursion : excList) {
            System.out.printf("%d\t\t%s\t\t%s\t\t%s\n",
                    excursion.getTempId(),
                    excursion.getDestination(),
                    excursion.getDayDate().toString(),
                    excursion.getExStatus());
        }
    }
}
