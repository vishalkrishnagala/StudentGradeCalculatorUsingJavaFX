# 🎓 Student Grade Management System

A modern JavaFX desktop application for managing student grades, calculating statistics, assigning grades, ranking students, and searching student records through an intuitive graphical interface.

---

## 📌 Overview

The Student Grade Management System is a JavaFX-based desktop application developed to simplify student grade management. The application allows users to enter student information, calculate academic statistics, search students, and display rankings in a clean and responsive interface.

The project follows the MVC (Model-View-Controller) architecture using JavaFX FXML.

---

## ✨ Features

### 👨‍🎓 Student Management

- Set maximum student limit
- Add new students
- Remove existing students
- Prevent duplicate student names
- Validate student marks (0–100)

### 📊 Statistics

- Average Marks
- Median Marks
- Highest Marks
- Lowest Marks
- Pass Count
- Fail Count

### 🏆 Ranking System

- Automatic ranking based on marks
- Dynamic sorting
- Grade calculation
- Pass/Fail status

### 🔍 Search

- Search student by name
- Display:
  - Name
  - Marks
  - Grade
  - Rank
  - Result

### 🎨 User Interface

- Modern JavaFX UI
- Dashboard layout
- Responsive design
- Professional CSS styling
- TableView for student records
- Statistics cards
- Alert dialogs
- Clean navigation

---

## 📷 Screens

The application contains:

- Dashboard
- Student Entry Panel
- Statistics Panel
- Student Table
- Search Panel

---

## 🏗️ Project Structure

```
StudentGradeManagementSystem/
│
├── src/
│   └── javaapplication1/
│       ├── FXML.fxml
│       ├── FXMLController.java
│       ├── Student.java
│       ├── NewStudentGradeCalculator.java
│       ├── StudentGradeCalculator.java
│       ├── fxml.css
│       └── appphoto.jpg
│
└── README.md
```

---

## 🛠 Technologies Used

- Java
- JavaFX
- FXML
- CSS
- Scene Builder (Optional)
- NetBeans / IntelliJ IDEA / Eclipse

---

## 📋 Requirements

- Java JDK 17 or above
- JavaFX SDK
- IDE with JavaFX support
- Scene Builder (Optional)

---

## 🚀 How to Run

### Clone the project

```bash
git clone https://github.com/yourusername/StudentGradeManagementSystem.git
```

### Open in IDE

Open the project in:

- NetBeans
- IntelliJ IDEA
- Eclipse

### Configure JavaFX

Add the JavaFX SDK to your project.

### Run

Execute:

```
NewStudentGradeCalculator.java
```

or

```
StudentGradeCalculator.java
```

depending on your configured launcher.

---

## 📚 Grading System

| Marks | Grade | Result |
|--------|-------|--------|
| 90–100 | A | Pass |
| 80–89 | B | Pass |
| 70–79 | C | Pass |
| 60–69 | D | Pass |
| 50–59 | F | Pass |
| 0–49 | F | Fail |

---

## 📊 Statistics Calculated

- Average
- Median
- Highest Marks
- Lowest Marks
- Student Ranking
- Pass Count
- Fail Count

---

## 📖 Application Workflow

1. Set the maximum number of students.
2. Enter student name.
3. Enter marks.
4. Add the student.
5. Repeat until all students are added.
6. Click **Calculate Statistics**.
7. View rankings and statistics.
8. Search or remove students when needed.

---

## 🎯 Learning Objectives

This project demonstrates:

- JavaFX GUI Development
- MVC Architecture
- FXML
- CSS Styling
- Object-Oriented Programming
- Collections
- Sorting Algorithms
- Searching
- Event Handling
- TableView
- Property Binding
- Data Validation

---

## 🔒 Input Validation

The application validates:

- Empty fields
- Duplicate student names
- Numeric marks only
- Marks between 0 and 100
- Student limit

---

## 📈 Future Improvements

- File Save/Open
- PDF Report Generation
- Excel Export
- Database Integration
- Login System
- Student Photos
- Charts & Graphs
- Dark Mode
- Attendance Management
- Subject-wise Marks
- GPA Calculation

---

## 👨‍💻 Author

Developed as a JavaFX academic project to demonstrate student management using Java, JavaFX, FXML, and CSS.

---

## 📄 License

This project is intended for educational purposes.

You are free to modify and use the project for learning and academic submissions.

---

## ⭐ Thank You

Thank you for exploring this project!

If you found it useful, consider giving it a ⭐ on GitHub.