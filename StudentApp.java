package com.nt.main;

import com.nt.model.Student;
import com.nt.service.StudentService;
import com.nt.service.StudentServiceImpl;

import java.util.Scanner;

public class StudentApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentService service = new StudentServiceImpl();
        int choice;
        do {
            System.out.println("\n===== STUDENT REGISTRATION SYSTEM =====");
            System.out.println("1. Register Student");
            System.out.println("2. View All Students");
            System.out.println("3. View Student By ID");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");
            System.out.print("Enter Your Choice: ");
            choice = sc.nextInt();
            switch (choice) {
                case 1:
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Email: ");
                    String email = sc.nextLine();

                    System.out.print("Enter Course: ");
                    String course = sc.nextLine();

                    Student s = new Student(id, name, email, course);
                    service.addStudent(s);
                    System.out.println("Student Registered Successfully!");
                    break;

                case 2:
                    System.out.println("---- Student List ----");
                    for (Student st : service.getAllStudents()) {
                        System.out.println(st);
                    }
                    break;

                case 3:
                    System.out.print("Enter Student ID: ");
                    int sid = sc.nextInt();
                    Student st = service.getStudentById(sid);
                    if (st != null)
                        System.out.println(st);
                    else
                        System.out.println("Student Not Found!");
                    break;

                case 4:
                    System.out.print("Enter Student ID to Update: ");
                    int uid = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter New Name: ");
                    String nName = sc.nextLine();

                    System.out.print("Enter New Email: ");
                    String nEmail = sc.nextLine();

                    System.out.print("Enter New Course: ");
                    String nCourse = sc.nextLine();

                    boolean updated = service.updateStudent(uid, nName, nEmail, nCourse);
                    System.out.println(updated ? "Updated Successfully!" : "Student Not Found!");
                    break;

                case 5:
                    System.out.print("Enter Student ID to Delete: ");
                    int did = sc.nextInt();
                    boolean deleted = service.deleteStudent(did);
                    System.out.println(deleted ? "Deleted Successfully!" : "Student Not Found!");
                    break;

                case 6:
                    System.out.println("Exiting... Thank You!");
                    break;

                default:
                    System.out.println("Invalid Choice! Try Again.");
            }

        } while (choice != 6);

        sc.close();
    }
}
