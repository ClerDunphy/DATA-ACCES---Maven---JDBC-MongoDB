package model;

public class ExGroup {
    private int idGroup;
    private String nameCourse;
    private String phaseGroup;
    private int studentsNumber;

    // Temp Id for UI / Lists
    private int tempId;

    public ExGroup(String nameCourse, String phaseGroup, int studentsNumber) {
        this.idGroup = 0;
        this.nameCourse = nameCourse;
        this.phaseGroup = phaseGroup;
        this.studentsNumber = studentsNumber;
    }

    // For listing with real id
    public ExGroup(int idGroup, String nameCourse, String phaseGroup, int studentsNumber) {
        this.idGroup = idGroup;
        this.nameCourse = nameCourse;
        this.phaseGroup = phaseGroup;
        this.studentsNumber = studentsNumber;
    }

    @Override
    public String toString() {
        return "ExGroup{" +
                "nameCourse='" + nameCourse + '\'' +
                ", phaseGroup='" + phaseGroup + '\'' +
                ", studentsNumber=" + studentsNumber +
                '}';
    }

    public String getNameCourse() {
        return nameCourse;
    }

    public void setNameCourse(String nameCourse) {
        this.nameCourse = nameCourse;
    }

    public String getPhaseGroup() {
        return phaseGroup;
    }

    public void setPhaseGroup(String phaseGroup) {
        this.phaseGroup = phaseGroup;
    }

    public int getStudentsNumber() {
        return studentsNumber;
    }

    public void setStudentsNumber(int studentsNumber) {
        this.studentsNumber = studentsNumber;
    }

    public int getTempId() {
        return tempId;
    }

    public void setTempId(int tempId) {
        this.tempId = tempId;
    }

    public int getIdGroup() {
        return idGroup;
    }
}
