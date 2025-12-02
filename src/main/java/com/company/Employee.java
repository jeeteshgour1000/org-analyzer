package com.company;

import java.util.ArrayList;
import java.util.List;

public class Employee {

    private final String id;
    private final String firstName;
    private final String lastName;
    private final double salary;
    private final String managerId;

    private Employee manager;
    private final List<Employee> directReports = new ArrayList<>();

    public Employee(String id, String firstName, String lastName, double salary, String managerId) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.salary = salary;
        this.managerId = managerId;
    }

    public String getId() {
        return id;
    }

    public String getManagerId() {
        return managerId;
    }

    public String getFullName() {
        return firstName + " " + lastName;
    }

    public double getSalary() {
        return salary;
    }

    public Employee getManager() {
        return manager;
    }

    public void setManager(Employee manager) {
        this.manager = manager;
    }

    public List<Employee> getDirectReports() {
        return directReports;
    }
}
