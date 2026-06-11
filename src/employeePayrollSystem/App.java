package employeePayrollSystem;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Scanner;
import employeePayrollSystem.actions.Create;
import employeePayrollSystem.actions.Display;
import employeePayrollSystem.actions.Search;
import employeePayrollSystem.employee.Employee;

public class App {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<Employee> employees = new ArrayList<>();
        HashMap<Integer, String> departmentMap = new HashMap<>();

        while(true){
            System.out.println("Do you want to end the program? (yes (y) / no (anything else)):");
            String wantsToEnd = scanner.nextLine();
            System.out.println(wantsToEnd.equals("y"));
            if(!wantsToEnd.equalsIgnoreCase("yes") && !wantsToEnd.equalsIgnoreCase("y")) {
                System.out.println("Exiting the program.");
                break;
            }
            System.out.println("Select 0 to add an employee, 1 to display all employees, 2 to search a student using ID:");
            int action = Integer.parseInt(scanner.nextLine());
            if(action < 0 || action > 2) {
                System.out.println("Invalid action. Please select a valid option.");
                continue;
            }
            if(action == 0) {
                Create.createStudent(employees, departmentMap, scanner);
            } else if(action == 1) {
                Display.displayStudents(employees, departmentMap);
            } else if(action == 2) {
                System.out.println("Enter student ID to search:");
                int Id = Integer.parseInt(scanner.nextLine());
                Search.searchStudents(employees, departmentMap, Id);
            }
            
        }
        scanner.close();
    }
}
