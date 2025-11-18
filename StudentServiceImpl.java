package com.nt.service;

import com.nt.model.Student;
import java.util.ArrayList;
import java.util.List;

public class StudentServiceImpl implements StudentService {

    private List<Student> students = new ArrayList<>();

    @Override
    public void addStudent(Student s) {
        students.add(s);
    }

    @Override
    public Student getStudentById(int id) {
        for (Student s : students) {
            if (s.getId() == id)
                return s;
        }
        return null;
    }

    @Override
    public List<Student> getAllStudents() {
        return students;
    }

    @Override
    public boolean updateStudent(int id, String newName, String newEmail, String newCourse) {
        Student s = getStudentById(id);
        if (s != null) {
            s.setName(newName);
            s.setEmail(newEmail);
            s.setCourse(newCourse);
            return true;
        }
        return false;
    }

    @Override
    public boolean deleteStudent(int id) {
        Student s = getStudentById(id);
        if (s != null) {
            students.remove(s);
            return true;
        }
        return false;
    }
}
