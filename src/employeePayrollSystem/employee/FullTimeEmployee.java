package employeePayrollSystem.employee;

public class FullTimeEmployee extends Employee {
    private Integer monthlySalary;

    public FullTimeEmployee(Integer id, String name, Integer monthlySalary) {
        this.empId = id;
        this.name = name;
        this.monthlySalary = monthlySalary;
    }

    @Override
    protected Integer calculateSalary() {
        return monthlySalary;
    }
    
}
