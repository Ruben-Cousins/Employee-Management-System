package controllers;

import models.Employee;

class EmployeeController {
    
    private Employee employee;
    private EmployeeView view;
    
    public EmployeeController(Employee employee, EmployeeView view) {
        this.employee = employee;
        this.view = view;
    }
    
    
    public void addNewEmployee() {
        Employee newEmployee = view.promptNewEmployee();
        
        this.employee = newEmployee;
        
        view.displayEmployee(newEmployee);
    }
    
    public void updateEmployee() { 
        Employee updatedEmployee = view.promptUpdatedEmployee(employee);
        this.employee = updatedEmployee;
    }
    
    public void deleteEmployee () {
        boolean confirmDelete = view.promptDeleteEmployee(employee);
        if (confirmDelete) {
            this.employee = null;
            view.displayMessage("Employee deleted");
        } else {
            view.displayMessage("Employee delete cancelled");
        }
    }
    
    public void displayEmployee() {
        view.displayEmployee(employee);
    }

    private static class EmployeeView {

        public EmployeeView() {
        }

        private Employee promptNewEmployee() {
            throw new UnsupportedOperationException("Not supported yet."); 
        }

        private void displayEmployee(Employee newEmployee) {
            throw new UnsupportedOperationException("Not supported yet."); 
        }

        private Employee promptUpdatedEmployee(Employee employee) {
            throw new UnsupportedOperationException("Not supported yet."); 
        }

        private boolean promptDeleteEmployee(Employee employee) {
            throw new UnsupportedOperationException("Not supported yet."); 
        }

        private void displayMessage(String employee_deleted) {
            throw new UnsupportedOperationException("Not supported yet."); 
        }
    }
}
