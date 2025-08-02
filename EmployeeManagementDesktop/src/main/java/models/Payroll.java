package models;

public class Payroll {
    
    private Employee employee;
    private double hourlyRate;
    private double hoursWorked;
    
    public Payroll(Employee employee, double hourlyRate, double hoursWorked) {
        this.employee = employee;
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }
    
    public double calculateSalary() {
        return hourlyRate * hoursWorked;
    }
    
    public void displayPayroll() {
        System.out.println("Payroll for Employee: " + employee.getFullName());
        System.out.println("Employee ID: " + employee.getEmployeeId());
        System.out.println("Department: " + employee.getDepartment());
        System.out.println("Role: " + employee.getRole());
        System.out.println("Hourly Rate: " + hourlyRate);
        System.out.println("Hours Worked: " + hoursWorked);
        System.out.println("Total Salary: R" + calculateSalary());
    }
}
