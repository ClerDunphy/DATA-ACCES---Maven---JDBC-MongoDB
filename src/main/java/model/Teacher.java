package model;

import java.sql.Date;

public class Teacher {
private int idTeacher;
    private String firstName;
    private String lastName;
    private String telephone;
    private Date birthDate;


    // Temporary ID for UI / Lists
    private int tempID;

    public Teacher(String firstName, String lastName, String telephone, Date birthDate) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.telephone = telephone;
        this.birthDate = birthDate;
    }

    public Teacher(int idTeacher, String firstName, String lastName, String telephone, Date birthDate) {
        this.idTeacher = idTeacher;
        this.firstName = firstName;
        this.lastName = lastName;
        this.telephone = telephone;
        this.birthDate = birthDate;
    }

    @Override
    public String toString() {
        return "Teacher{" +
                "firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", telephone=" + telephone +
                ", birthDate='" + birthDate + '\'' +
                '}';
    }

    public void setTempID(int tID) {
        this.tempID = tID;
    }

    public int getTempID() {
        return tempID;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getTelephone() {
        return telephone;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    public java.sql.Date getBirthDate() {
        return birthDate;
    }
    public void setBirthDate(Date birthDate) {
        this.birthDate = birthDate;
    }

    public int getIdTeacher() {
        return idTeacher;
    }

    public void setIdTeacher(int idTeacher) {
        this.idTeacher = idTeacher;
    }
}
