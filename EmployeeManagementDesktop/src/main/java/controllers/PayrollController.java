package controllers;

import models.Employee;
import models.Payroll;
import views.PayrollView;

public class PayrollController {

    private Payroll payroll;
    private PayrollView view;

    // Constructor
    public PayrollController(Payroll payroll, PayrollView view) {
        this.payroll = payroll;
        this.view = view;
    }

    // Generate and display payroll
    public void generatePayroll(Employee employee, double hourlyRate, double hoursWorked) {
        // Create a new Payroll object for the employee
        payroll = new Payroll(employee, hourlyRate, hoursWorked);
        
        // Display the payroll information
        view.displayPayroll(payroll);
    }
}
