/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.q1sassignmentsheet8h;

/**
 *
 * @author kenzy
 */
    public class AdministrativeEmployee extends Employee {
    private String department;
    private int workingHours;

    public AdministrativeEmployee(int employeeId, String name, double basicSalary, String department, int workingHours) {
        super(employeeId, name, basicSalary);
        this.department = department;
        this.workingHours = workingHours;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public int getWorkingHours() {
        return workingHours;
    }

    public void setWorkingHours(int workingHours) {
        this.workingHours = workingHours;
    }

    @Override
    public double calculateSalary() {
        return getBasicSalary() + (workingHours * 50.0);
    }

    @Override
    public void displayInfo() {
        System.out.println("ID: " + getEmployeeId() + ", Name: " + getName() + ", Basic Salary: " + getBasicSalary()
                + ", Department: " + department + ", Working Hours: " + workingHours);
    }

    @Override
    public String toString() {
        return "AdministrativeEmployee [ID=" + getEmployeeId() + ", Name=" + getName() + ", Basic Salary="
                + getBasicSalary() + ", Department=" + department + ", Working Hours=" + workingHours + "]";
    }
}

