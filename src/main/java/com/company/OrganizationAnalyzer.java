package com.company;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class OrganizationAnalyzer {

    private final List<Employee> employees;
    private final Map<String, Employee> employeesById = new HashMap<>();

    public OrganizationAnalyzer(List<Employee> employees) {
        this.employees = employees;
    }

    public void buildHierarchy() {
        for (Employee employee : employees) {
            employeesById.put(employee.getId(), employee);
        }

        for (Employee employee : employees) {
            String managerId = employee.getManagerId();
            if (managerId == null) {
                continue;
            }

            Employee manager = employeesById.get(managerId);
            if (manager == null) {
                continue;
            }

            employee.setManager(manager);
            manager.getDirectReports().add(employee);
        }
    }

    public void printManagerSalaryReport() {
        System.out.println("Managers earning less than they should-");
        for (Employee manager : employees) {
            if (manager.getDirectReports().isEmpty()) {
                continue;
            }

            double average = averageDirectReportSalary(manager);
            double minAllowed = average * 1.20;
           

            if (manager.getSalary() < minAllowed) {
                double difference = minAllowed - manager.getSalary();
                System.out.printf(
                        "- %s (%s): under by %.2f (manager %.2f, avg reports %.2f)%n",
                        manager.getFullName(),
                        manager.getId(),
                        difference,
                        manager.getSalary(),
                        average
                );
            }
        }

        System.out.println();
        System.out.println("Managers earning more than they should-");
        for (Employee manager : employees) {
            if (manager.getDirectReports().isEmpty()) {
                continue;
            }

            double average = averageDirectReportSalary(manager);
            
            double maxAllowed = average * 1.50;

            if (manager.getSalary() > maxAllowed) {
                double difference = manager.getSalary() - maxAllowed;
                System.out.printf(
                        "- %s (%s): over by %.2f (manager %.2f, avg reports %.2f)%n",
                        manager.getFullName(),
                        manager.getId(),
                        difference,
                        manager.getSalary(),
                        average
                );
            }
        }
    }

    public void printReportingDepthReport(int maxManagersBetweenEmployeeAndCeo) {
        System.out.println("Employees with more than " + maxManagersBetweenEmployeeAndCeo
                + " managers between them and CEO:");

        for (Employee employee : employees) {
            int levelsToCeo = countManagersUpToTop(employee);
            if (levelsToCeo <= 0) {
                continue;
            }

            int managersBetween = Math.max(0, levelsToCeo - 1);
            if (managersBetween > maxManagersBetweenEmployeeAndCeo) {
                int extra = managersBetween - maxManagersBetweenEmployeeAndCeo;
                System.out.printf(
                        "- %s (%s): %d managers between (exceeds by %d)%n",
                        employee.getFullName(),
                        employee.getId(),
                        managersBetween,
                        extra
                );
            }
        }
    }

    double averageDirectReportSalary(Employee manager) {
        return manager.getDirectReports().stream()
                .mapToDouble(Employee::getSalary)
                .average()
                .orElse(0.0);
    }

    int countManagersUpToTop(Employee employee) {
        int count = 0;
        Employee current = employee.getManager();
        while (current != null) {
            count++;
            current = current.getManager();
        }
        return count;
    }
}
