package com.company;

import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;

class AppTest {

    @Test
    void hierarchyLinksManagersAndReports() {
        Employee ceo = new Employee("1", "Jeet", "Ceo", 120000, null);
        Employee dev1 = new Employee("2", "Akashya", "Dev", 60000, "1");
        Employee dev2 = new Employee("3", "Neel", "Dev", 62000, "1");

        List<Employee> employees = Arrays.asList(ceo, dev1, dev2);

        OrganizationAnalyzer analyzer = new OrganizationAnalyzer(employees);
        analyzer.buildHierarchy();

        assertEquals(ceo, dev1.getManager());
        assertEquals(ceo, dev2.getManager());
        assertEquals(2, ceo.getDirectReports().size());
    }

    @Test
    void managerDepthCalculatedCorrectly() {
        Employee ceo = new Employee("1", "Jeet", "Ceo", 120000, null);
        Employee manager = new Employee("2", "Akashya", "Manager", 80000, "1");
        Employee staff = new Employee("3", "Neel", "Staff", 50000, "2");

        List<Employee> employees = Arrays.asList(ceo, manager, staff);

        OrganizationAnalyzer analyzer = new OrganizationAnalyzer(employees);
        analyzer.buildHierarchy();

        assertEquals(2, analyzer.countManagersUpToTop(staff));
        assertEquals(1, analyzer.countManagersUpToTop(manager));
        assertEquals(0, analyzer.countManagersUpToTop(ceo));
    }
}
