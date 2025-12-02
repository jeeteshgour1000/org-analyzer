package com.company;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class App {

    public static void main(String[] args) {
        if (args.length != 1) {
            System.out.println("Usage: java -jar org-analyzer-1.0-SNAPSHOT.jar <employees.csv>");
            return;
        }

        String filePath = args[0];

        try {
            List<Employee> employees = loadEmployees(filePath);

            OrganizationAnalyzer analyzer = new OrganizationAnalyzer(employees);
            analyzer.buildHierarchy();

            analyzer.printManagerSalaryReport();
            System.out.println();
            analyzer.printReportingDepthReport(4);

        } catch (IOException e) {
            System.err.println("could not read file" + e.getMessage());
        } catch (NumberFormatException e) {
            System.err.println("invalid salary value" + e.getMessage());
        }
    }

    static List<Employee> loadEmployees(String filePath) throws IOException {
        List<String> lines = Files.readAllLines(Paths.get(filePath));
        List<Employee> employees = new ArrayList<>();

        boolean header = true;
        for (String line : lines) {
            if (header) {
                header = false;
                continue;
            }
            if (line == null || line.trim().isEmpty()) {
                continue;
            }

            String[] parts = line.split(",", -1);
            if (parts.length < 5) {
                continue;
            }

            String id = parts[0].trim();
            String firstName = parts[1].trim();
            String lastName = parts[2].trim();
            String salaryText = parts[3].trim();
            String managerId = parts[4].trim();

            if (managerId.isEmpty()) {
                managerId = null;
            }

            double salary = Double.parseDouble(salaryText);
            employees.add(new Employee(id, firstName, lastName, salary, managerId));
        }

        return employees;
    }
}
