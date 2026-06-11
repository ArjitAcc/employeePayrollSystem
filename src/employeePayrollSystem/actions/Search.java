package employeePayrollSystem.actions;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

import employeePayrollSystem.employee.Employee;
import employeePayrollSystem.employee.Employee;


public class Search {
    public static void searchStudents(List<Employee> employees, HashMap<Integer, String> departmentMap, Integer Id) {
        if (Id < 1 || Id > employees.size()) {
            System.out.println("Student with ID " + Id + " does not exist.");
            return;
        }
        Employee employee = employees.get(Id - 1);
        System.out.println("ID: " + employee.getId());
        System.out.println("Name: " + employee.getName());
        System.out.println("Department: " + departmentMap.get(Id));
        
    }
}