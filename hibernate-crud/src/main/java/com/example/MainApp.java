package com.example;

import com.example.dao.StudentDAO;
import com.example.entity.Student;

public class MainApp {

    public static void main(String[] args) {

        StudentDAO dao = new StudentDAO();

        // CREATE
        Student s1 = new Student("RAMA", "Hyderabad");
        dao.saveStudent(s1);

        System.out.println("Generated ID: " + s1.getId());

        // READ
        int id = s1.getId();
        Student fetched = dao.getStudent(id);

        if (fetched != null) {
            System.out.println("Fetched: " 
                + fetched.getName() + ", " + fetched.getCity());
        } else {
            System.out.println("Student NOT FOUND");
        }

        // UPDATE
        fetched.setCity("Vijayawada");
        dao.updateStudent(fetched);

        System.out.println("Updated Successfully");

        // DELETE (keep commented for now)
        // dao.deleteStudent(fetched.getId());
    }
}
