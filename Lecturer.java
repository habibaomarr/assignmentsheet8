/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.q1sassignmentsheet8h;

/**
 *
 * @author kenzy
 */
  public class Lecturer extends Employee {
    private String specialization;
    private int numberOfCourses;

    public Lecturer(int employeeId, String name, double basicSalary, String specialization, int numberOfCourses) {
        super(employeeId, name, basicSalary);
        this.specialization = specialization;
        this.numberOfCourses = numberOfCourses;
    }

    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    public int getNumberOfCourses() {
        return numberOfCourses;
    }

    public void setNumberOfCourses(int numberOfCourses) {
        this.numberOfCourses = numberOfCourses;
    }

    @Override
    public double calculateSalary() {
        return getBasicSalary() + (numberOfCourses * 1000.0);
    }

    @Override
    public void displayInfo() {
        System.out.println("ID: " + getEmployeeId() + ", Name: " + getName() + ", Basic Salary: " + getBasicSalary()
                + ", Specialization: " + specialization + ", Courses: " + numberOfCourses);
    }

    @Override
    public String toString() {
        return "Lecturer [ID=" + getEmployeeId() + ", Name=" + getName() + ", Basic Salary=" + getBasicSalary()
                + ", Specialization=" + specialization + ", Courses=" + numberOfCourses + "]";
    }
}  

