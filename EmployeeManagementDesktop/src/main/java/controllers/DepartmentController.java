package controllers;

import models.Department;
import models.Employee;
import views.DepartmentView;

class DepartmentController {
    
    private Department department;
    private DepartmentView view;
    
    public DepartmentController(Department department, DepartmentView view) {
        this.department = department;
        this.view = view;
    }
    
    public void addEmployeeToDepartment(Employee employee) {
        department.addEmployee(employee);
        view.displayAllEmployees(department.getEmployees());
    }
    
    public void removeEmployeeFromDepartment(int employeeId) {
        boolean removed = department.removeEmployeeById(employeeId);
        if (removed) {
            view.displayMessage("Employee removed successfully.");
        } else {
            view.displayMessage("Employee not found.");
        }
        view.displayAllEmployees(department.getEmployees());
    }
    
    public void displayAllEmployees() {
        view.displayAllEmployees(department.getEmployees());
    }
    
    public void generateEmployeePayroll(int employeeId, double hourlyRate, double hoursWorked) {
        department.generatePayroll(employeeId, hourlyRate, hoursWorked);
    }
}
