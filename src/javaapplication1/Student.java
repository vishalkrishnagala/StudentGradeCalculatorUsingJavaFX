package javaapplication1;

import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class Student {

    private final IntegerProperty rank;
    private final StringProperty name;
    private final IntegerProperty marks;
    private final StringProperty grade;
    private final StringProperty result;

    public Student(String name, int marks) {
        this.rank = new SimpleIntegerProperty(0);
        this.name = new SimpleStringProperty(name);
        this.marks = new SimpleIntegerProperty(marks);
        this.grade = new SimpleStringProperty();
        this.result = new SimpleStringProperty();
        updateGradeAndResult();
    }

    private void updateGradeAndResult() {

        int m = getMarks();

        if (m >= 90) {
            grade.set("A");
        } else if (m >= 80) {
            grade.set("B");
        } else if (m >= 70) {
            grade.set("C");
        } else if (m >= 60) {
            grade.set("D");
        } else {
            grade.set("F");
        }

        if (m >= 50) {
            result.set("Pass");
        } else {
            result.set("Fail");
        }
    }

    public int getRank() {
        return rank.get();
    }

    public void setRank(int value) {
        rank.set(value);
    }

    public IntegerProperty rankProperty() {
        return rank;
    }

    public String getName() {
        return name.get();
    }

    public void setName(String value) {
        name.set(value);
    }

    public StringProperty nameProperty() {
        return name;
    }

    public int getMarks() {
        return marks.get();
    }

    public void setMarks(int value) {
        marks.set(value);
        updateGradeAndResult();
    }

    public IntegerProperty marksProperty() {
        return marks;
    }

    public String getGrade() {
        return grade.get();
    }

    public void setGrade(String value) {
        grade.set(value);
    }

    public StringProperty gradeProperty() {
        return grade;
    }

    public String getResult() {
        return result.get();
    }

    public void setResult(String value) {
        result.set(value);
    }

    public StringProperty resultProperty() {
        return result;
    }

    @Override
    public String toString() {
        return String.format(
                "Rank: %d | %s | Marks: %d | Grade: %s | %s",
                getRank(),
                getName(),
                getMarks(),
                getGrade(),
                getResult()
        );
    }

    @Override
    public boolean equals(Object obj) {

        if (this == obj)
            return true;

        if (!(obj instanceof Student))
            return false;

        Student other = (Student) obj;

        return getName().equalsIgnoreCase(other.getName());
    }

    @Override
    public int hashCode() {
        return getName().toLowerCase().hashCode();
    }

}