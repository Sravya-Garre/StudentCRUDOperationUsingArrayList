package com.nt.service;
import com.nt.model.Student;
import java.util.List;

public interface StudentService {

    void addStudent(Student s);

    Student getStudentById(int id);

    List<Student> getAllStudents();

    boolean updateStudent(int id, String newName, String newEmail, String newCourse);

    boolean deleteStudent(int id);
}
