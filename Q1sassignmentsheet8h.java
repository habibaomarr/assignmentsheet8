/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.q1sassignmentsheet8h;

/**
 *
 * @author kenzy
 */
public class Q1sassignmentsheet8h {
    public static void main(String[] args) {
        Lecturer lecturer = new Lecturer(101, "Dr. Salma", 12000.0, "Computer Science", 4);
        AdministrativeEmployee admin = new AdministrativeEmployee(201, "Tarek", 8000.0, "Admissions", 40);

        lecturer.displayInfo();
        admin.displayInfo();

        System.out.println("Lecturer Salary: " + lecturer.calculateSalary());
        System.out.println("Admin Salary: " + admin.calculateSalary());

        System.out.println("Lecturer Salary with Bonus: " + lecturer.calculateSalary(1500.0));
        System.out.println("Admin Salary with Bonus: " + admin.calculateSalary(500.0));

        System.out.println(lecturer);
        System.out.println(admin);

        Employee polyEmployee = lecturer;
        System.out.println("Polymorphic Lecturer Salary: " + polyEmployee.calculateSalary());
    }
}
    
    

