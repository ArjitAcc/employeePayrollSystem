
package employeePayrollSystem.employee;

public class PartTimeEmployee extends Employee {
    private Integer hoursWorked, hourlyRate;

    public PartTimeEmployee(Integer id, String name, Integer hoursWorked, Integer hourlyRate) throws IllegalArgumentException {
        this.empId = id;
        this.name = name;
        this.hoursWorked = hoursWorked;
        this.hourlyRate = hourlyRate;
    }

    @Override
    protected Integer calculateSalary() {
        return hoursWorked*hourlyRate;
    }
    
}
