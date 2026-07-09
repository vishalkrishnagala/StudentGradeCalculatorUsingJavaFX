package javaapplication1;

import java.net.URL;
import java.util.Collections;
import java.util.Comparator;
import java.util.Optional;
import java.util.ResourceBundle;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;

import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

import javafx.scene.control.cell.PropertyValueFactory;

public class FXMLController implements Initializable {

    @FXML
    private TextField txtStudentCount;

    @FXML
    private TextField txtName;

    @FXML
    private TextField txtMarks;

    @FXML
    private TextField txtSearch;

    @FXML
    private Button btnSet;

    @FXML
    private Button btnAdd;

    @FXML
    private Button btnRemove;

    @FXML
    private Button btnSearch;

    @FXML
    private Button btnCalculate;

    @FXML
    private TableView<Student> tableView;

    @FXML
    private TableColumn<Student,Integer> rankColumn;

    @FXML
    private TableColumn<Student,String> nameColumn;

    @FXML
    private TableColumn<Student,Integer> marksColumn;

    @FXML
    private TableColumn<Student,String> gradeColumn;

    @FXML
    private TableColumn<Student,String> resultColumn;

    @FXML
    private Label lblAverage;

    @FXML
    private Label lblMedian;

    @FXML
    private Label lblHighest;

    @FXML
    private Label lblLowest;

    @FXML
    private Label lblPass;

    @FXML
    private Label lblFail;

    @FXML
    private TextArea searchResultArea;

    private final ObservableList<Student> students =
            FXCollections.observableArrayList();

    private int maximumStudents = 0;

    @Override
    public void initialize(URL url, ResourceBundle rb) {

        rankColumn.setCellValueFactory(
                new PropertyValueFactory<>("rank"));

        nameColumn.setCellValueFactory(
                new PropertyValueFactory<>("name"));

        marksColumn.setCellValueFactory(
                new PropertyValueFactory<>("marks"));

        gradeColumn.setCellValueFactory(
                new PropertyValueFactory<>("grade"));

        resultColumn.setCellValueFactory(
                new PropertyValueFactory<>("result"));

        tableView.setItems(students);

        tableView.setPlaceholder(
                new Label("No student records available"));

        clearStatistics();
    }

    private void clearStatistics() {

        lblAverage.setText("0");

        lblMedian.setText("0");

        lblHighest.setText("0");

        lblLowest.setText("0");

        lblPass.setText("0");

        lblFail.setText("0");
    }

    private void showError(String message){

        Alert alert = new Alert(Alert.AlertType.ERROR);

        alert.setTitle("Error");

        alert.setHeaderText(null);

        alert.setContentText(message);

        alert.showAndWait();
    }

    private void showInfo(String message){

        Alert alert = new Alert(Alert.AlertType.INFORMATION);

        alert.setTitle("Information");

        alert.setHeaderText(null);

        alert.setContentText(message);

        alert.showAndWait();
    }

    private void refreshRanks(){

        Collections.sort(
                students,
                Comparator.comparingInt(Student::getMarks).reversed()
        );

        int rank = 1;

        for(Student student : students){

            student.setRank(rank);

            rank++;
        }

        tableView.refresh();
    }
        @FXML
    private void setStudentCount() {

        String input = txtStudentCount.getText().trim();

        if (input.isEmpty()) {
            showError("Please enter the maximum number of students.");
            return;
        }

        try {

            int count = Integer.parseInt(input);

            if (count <= 0) {
                showError("Student count must be greater than zero.");
                return;
            }

            if (count < students.size()) {
                showError("Current student count exceeds the new limit.");
                return;
            }

            maximumStudents = count;

            showInfo("Maximum student limit set to " + count + ".");

        } catch (NumberFormatException ex) {

            showError("Please enter a valid numeric value.");

        }

    }

    @FXML
    private void addStudent() {

        if (maximumStudents == 0) {
            showError("Please set the student limit first.");
            return;
        }

        if (students.size() >= maximumStudents) {
            showError("Maximum number of students reached.");
            return;
        }

        String name = txtName.getText().trim();
        String markText = txtMarks.getText().trim();

        if (name.isEmpty()) {
            showError("Student name cannot be empty.");
            return;
        }

        if (markText.isEmpty()) {
            showError("Please enter student marks.");
            return;
        }

        for (Student s : students) {

            if (s.getName().equalsIgnoreCase(name)) {

                showError("A student with this name already exists.");

                return;

            }

        }

        int marks;

        try {

            marks = Integer.parseInt(markText);

        } catch (NumberFormatException ex) {

            showError("Marks must be numeric.");

            return;

        }

        if (marks < 0 || marks > 100) {

            showError("Marks must be between 0 and 100.");

            return;

        }

        Student student = new Student(name, marks);

        students.add(student);

        refreshRanks();

        calculateStatistics();

        txtName.clear();

        txtMarks.clear();

        txtName.requestFocus();

    }

    private Student findStudent(String name) {

        for (Student student : students) {

            if (student.getName().equalsIgnoreCase(name)) {

                return student;

            }

        }

        return null;

    }

    private boolean studentExists(String name) {

        return findStudent(name) != null;

    }
        @FXML
    private void removeStudent() {

        if (students.isEmpty()) {

            showError("There are no students to remove.");

            return;
        }

        String name = txtName.getText().trim();

        if (name.isEmpty()) {

            showError("Enter the student name to remove.");

            return;
        }

        Student student = findStudent(name);

        if (student == null) {

            showError("Student not found.");

            return;
        }

        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);

        confirm.setTitle("Remove Student");

        confirm.setHeaderText(null);

        confirm.setContentText(
                "Are you sure you want to remove "
                        + student.getName() + "?"
        );

        Optional<ButtonType> result = confirm.showAndWait();

        if (result.isPresent() && result.get() == ButtonType.OK) {

            students.remove(student);

            refreshRanks();

            calculateStatistics();

            txtName.clear();

            txtMarks.clear();

            txtSearch.clear();

            searchResultArea.clear();

            showInfo("Student removed successfully.");

        }

    }

    @FXML
    private void searchStudent() {

        if (students.isEmpty()) {

            showError("No student records available.");

            return;

        }

        String keyword = txtSearch.getText().trim();

        if (keyword.isEmpty()) {

            showError("Enter a student name to search.");

            return;

        }

        Student student = findStudent(keyword);

        if (student == null) {

            searchResultArea.setText(
                    "Student not found."
            );

            return;

        }

        StringBuilder builder = new StringBuilder();

        builder.append("Student Details\n");
        builder.append("----------------------------\n\n");

        builder.append("Name : ")
                .append(student.getName())
                .append("\n\n");

        builder.append("Marks : ")
                .append(student.getMarks())
                .append("\n\n");

        builder.append("Grade : ")
                .append(student.getGrade())
                .append("\n\n");

        builder.append("Result : ")
                .append(student.getResult())
                .append("\n\n");

        builder.append("Rank : ")
                .append(student.getRank());

        searchResultArea.setText(builder.toString());

        tableView.getSelectionModel().select(student);

        tableView.scrollTo(student);

    }

    private void clearInputs() {

        txtName.clear();

        txtMarks.clear();

        txtSearch.clear();

    }

    private void clearSearchArea() {

        searchResultArea.clear();

    }

    private boolean hasStudents() {

        return !students.isEmpty();

    }
        @FXML
    private void calculateStatistics() {

        if (students.isEmpty()) {

            clearStatistics();

            searchResultArea.setText("No student data available.");

            return;

        }

        double total = 0;

        int passCount = 0;

        int failCount = 0;

        int highest = students.get(0).getMarks();

        int lowest = students.get(0).getMarks();

        ObservableList<Integer> marksList =
                FXCollections.observableArrayList();

        for (Student student : students) {

            int marks = student.getMarks();

            total += marks;

            marksList.add(marks);

            if (marks > highest) {

                highest = marks;

            }

            if (marks < lowest) {

                lowest = marks;

            }

            if (marks >= 50) {

                passCount++;

            } else {

                failCount++;

            }

        }

        Collections.sort(marksList);

        double average = total / students.size();

        double median;

        int size = marksList.size();

        if (size % 2 == 0) {

            median = (marksList.get(size / 2 - 1)
                    + marksList.get(size / 2)) / 2.0;

        } else {

            median = marksList.get(size / 2);

        }

        lblAverage.setText(String.format("%.2f", average));

        lblMedian.setText(String.format("%.2f", median));

        lblHighest.setText(String.valueOf(highest));

        lblLowest.setText(String.valueOf(lowest));

        lblPass.setText(String.valueOf(passCount));

        lblFail.setText(String.valueOf(failCount));

    }

    private Student getHighestStudent() {

        if (students.isEmpty()) {

            return null;

        }

        Student highest = students.get(0);

        for (Student student : students) {

            if (student.getMarks() > highest.getMarks()) {

                highest = student;

            }

        }

        return highest;

    }

    private Student getLowestStudent() {

        if (students.isEmpty()) {

            return null;

        }

        Student lowest = students.get(0);

        for (Student student : students) {

            if (student.getMarks() < lowest.getMarks()) {

                lowest = student;

            }

        }

        return lowest;

    }

    private void updateHighlights() {

        Student highest = getHighestStudent();

        Student lowest = getLowestStudent();

        if (highest == null || lowest == null) {

            return;

        }

        searchResultArea.appendText(

                "\n\nTop Performer : "
                        + highest.getName()
                        + " ("
                        + highest.getMarks()
                        + ")"

        );

        searchResultArea.appendText(

                "\nLowest Performer : "
                        + lowest.getName()
                        + " ("
                        + lowest.getMarks()
                        + ")"

        );

    }
        private void refreshTable() {

        refreshRanks();

        tableView.refresh();

    }

    private void resetApplication() {

        students.clear();

        maximumStudents = 0;

        tableView.refresh();

        txtStudentCount.clear();

        clearInputs();

        clearSearchArea();

        clearStatistics();

    }

    private int getPassCount() {

        int count = 0;

        for (Student student : students) {

            if (student.getMarks() >= 50) {

                count++;

            }

        }

        return count;

    }

    private int getFailCount() {

        return students.size() - getPassCount();

    }

    private double getAverageMarks() {

        if (students.isEmpty()) {

            return 0;

        }

        double total = 0;

        for (Student student : students) {

            total += student.getMarks();

        }

        return total / students.size();

    }

    private int getHighestMarks() {

        if (students.isEmpty()) {

            return 0;

        }

        int highest = students.get(0).getMarks();

        for (Student student : students) {

            if (student.getMarks() > highest) {

                highest = student.getMarks();

            }

        }

        return highest;

    }

    private int getLowestMarks() {

        if (students.isEmpty()) {

            return 0;

        }

        int lowest = students.get(0).getMarks();

        for (Student student : students) {

            if (student.getMarks() < lowest) {

                lowest = student.getMarks();

            }

        }

        return lowest;

    }

}