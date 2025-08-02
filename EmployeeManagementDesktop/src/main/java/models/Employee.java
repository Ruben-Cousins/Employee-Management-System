package models;

public class Employee {
    
    private int employeeId;
    private String fullName;
    private String department;
    private String role;
    private String password;
    private String phone;
    private String email;
    
    public Employee(int employeeId, String fullName, String department, String role, String password, String phone, String email) {
        this.employeeId = employeeId;
        this.fullName = fullName;
        this.department = department;
        this.role = role;
        this.password = password;
        this.phone = phone;
        this.email = email;
    }
    
        public int getEmployeeId() {
        return employeeId;
    }

    public String getFullName() {
        return fullName;
    }

    public String getDepartment() {
        return department;
    }

    public String getRole() {
        return role;
    }

    public String getPhone() {
        return phone;
    }

    public String getEmail() {
        return email;
    }

    @Override
    public String toString() {
        return "Welcome " + fullName;
    }
}

    
