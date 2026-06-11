package employeePayrollSystem.employee;

public abstract class Employee {
    protected Integer empId;
    protected String name;
    
    public String getName() {
        return name;
    }
    public Integer getId() {
        return empId;
    }


    protected abstract Integer calculateSalary();
    public void displayDetails() {
        System.out.println("ID: " + empId);
        System.out.println("Name: " + name);
        System.out.println("Fee: " + calculateSalary());
    }

}
