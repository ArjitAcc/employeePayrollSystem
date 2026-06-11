package employeePayrollSystem.actions;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

import employeePayrollSystem.employee.Employee;
import employeePayrollSystem.employee.Employee;


public class Display {
    public static void displayStudents(List<Employee> employees, HashMap<Integer, String> departmentMap) {
        for (Employee employee : employees) {
            System.out.println("ID: " + employee.getId());
            System.out.println("Name: " + employee.getName());
            System.out.println("Department: " + departmentMap.get(employee.getId()));
        }
    }
}
