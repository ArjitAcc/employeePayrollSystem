package employeePayrollSystem.actions;
import java.util.HashMap;
import java.util.List;
import java.util.Scanner;

import employeePayrollSystem.employee.Employee;
import employeePayrollSystem.employee.FullTimeEmployee;
import employeePayrollSystem.employee.PartTimeEmployee;
import employeePayrollSystem.employee.Employee;

public class Create {
    public static void createStudent(List<Employee> employees, HashMap<Integer, String> departmentMap, Scanner scanner) {
        System.out.println("Enter employee type (fullTimeEmployee (0) / partTimeEmployee (1)):");
            int employeeType = Integer.parseInt(scanner.nextLine());
            if(employeeType != 0 && employeeType != 1) {
                System.out.println("Invalid student type. Please enter 0 for regular or 1 for scholarship.");
                return;
            }
            System.out.println("Enter Employee name:");
            String name = scanner.nextLine();
            if(employeeType == 1) {
                System.out.println("Enter employee hoursWorked:");
                Integer hoursWorked = Integer.parseInt(scanner.nextLine());
                System.out.println("Enter employee hourlyRate:");
                Integer hourlyRate = Integer.parseInt(scanner.nextLine());
                try {
                    PartTimeEmployee partTimeEmployee = new PartTimeEmployee(employees.size() + 1, name, hoursWorked, hourlyRate);
                    employees.add(partTimeEmployee);

                } catch (IllegalArgumentException e) {
                    System.out.println(e.getMessage());
                    return;
                }
            } else {
                System.out.println("Enter Employee Salary:");
                Integer salary = Integer.parseInt(scanner.nextLine());
                FullTimeEmployee regularStudent = new FullTimeEmployee(employees.size() + 1, name, salary);
                employees.add(regularStudent);
            }
            System.out.println("Enter Employee department:");
            String employeeDepartment = scanner.nextLine();
            departmentMap.put(employees.size(), employeeDepartment);
        }
}
