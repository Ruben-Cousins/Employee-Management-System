package models;
import java.util.ArrayList;
import java.util.List;

public class Department{
    private List<Employee> employees;
    
    public Department() {
        employees = new ArrayList<>();
        
        employees.add(new Employee(1, "Ruben Cousins", "IT", "Programmer", "123456", "0765583868", "reuben@gmail.com"));
        employees.add(new Employee(2, "Hugo du Preez", "IT", "Programmer", "246810", "074852963", "hugo@gmail.com"));
    }
    
    public void addEmployee(Employee employee) {
        employees.add(employee);
    }
    
    public List<Employee> getEmployees() {
        return employees;
    }
    
    public Employee findEmployeeById(int employeeId) {
        for (Employee employee : employees) {
            if (employee.getEmployeeId() == employeeId) {
                return employee;
            }
        }
        return null;
    }
    
    public boolean removeEmployeeById(int employeeId) {
        Employee employee = findEmployeeById(employeeId);
        if (employee != null) {
            employees.remove(employee);
            return true;
        }
        return false;
    }
    
    public void displayAllEmployees() {
        for (Employee employee : employees) {
            System.out.println(employee);
        }
    }
    
    public void generatePayroll(int employeeId, double hourlyRate, double hoursWorked) {
        Employee employee = findEmployeeById(employeeId);
        if (employee != null) {
            Payroll payroll = new Payroll(employee, hourlyRate, hoursWorked);
            payroll.displayPayroll();
        } else {
            System.out.println("Employee not found!");
        }
    }
    
}
