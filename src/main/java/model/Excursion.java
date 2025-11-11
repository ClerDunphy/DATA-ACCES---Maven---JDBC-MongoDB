package model;

import java.sql.Date;

public class Excursion {
    private int idExcursion;
    private String destination;
    private String duration;
    private Date dayDate;
    private double amount;
    private String exStatus;
    private int idGroup;
    private int tempId;

    public Excursion(String destination, String duration, Date dayDate, double amount, String exStatus, int idGroup) {
        this.idExcursion = 0;
        this.destination = destination;
        this.duration = duration;
        this.dayDate = dayDate;
        this.amount = amount;
        this.exStatus = exStatus;
        this.idGroup = idGroup;
    }

    public Excursion(int idExcursion, String destination, String duration, Date dayDate, double amount, String exStatus, int idGroup) {
        this.idExcursion = idExcursion;
        this.destination = destination;
        this.duration = duration;
        this.dayDate = dayDate;
        this.amount = amount;
        this.exStatus = exStatus;
        this.idGroup = idGroup;
    }

    @Override
    public String toString() {
        return "Excursion{" +
                "destination='" + destination + '\'' +
                ", duration='" + duration + '\'' +
                ", dayDate=" + dayDate +
                ", amount=" + amount +
                ", exStatus='" + exStatus + '\'' +
                ", group=" + idGroup +
                '}';
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public String getDuration() {
        return duration;
    }

    public void setDuration(String duration) {
        this.duration = duration;
    }

    public Date getDayDate() {
        return dayDate;
    }
    public void setDayDate(Date dayDate) {
        this.dayDate = dayDate;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getExStatus() {
        return exStatus;
    }

    public void setExStatus(String exStatus) {
        this.exStatus = exStatus;
    }

    public int getIdGroup() {
        return idGroup;
    }

    public void setIdGroup(int idGroup) {
        this.idGroup = idGroup;
    }

    public int getIdExcursion() {
        return idExcursion;
    }

    public int getTempId() {
        return tempId;
    }

    public void setTempId(int tempId) {
        this.tempId = tempId;
    }
}

