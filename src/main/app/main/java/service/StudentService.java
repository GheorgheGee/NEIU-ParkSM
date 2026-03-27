package main.app.java.crud.service;
import main.app.java.crud.StudentCRUD;
import main.app.java.crud.model.Student;

import java.sql.*;
import java.util.*;

public class StudentService {
    private final StudentCRUD crud = new StudentCRUD();

    public void addStudent(Student s) throws SQLException {
        crud.insert(s);
    }
    public List<Student> getAllStudents() throws SQLException {
        return crud.getAll();
    }
    public void deleteStudent(int studentID) throws SQLException {
        crud.delete(studentID);
    }
    public void updatePhoneNumber(int studentID, String newPhoneNumber) throws SQLException {
        crud.updatePhoneNumber(studentID, newPhoneNumber);
    }
    public void updateEmail(int studentID, String newEmail) throws SQLException {
        crud.updateEmail(studentID, newEmail);
    }
}