package views;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;
import java.awt.BorderLayout;

public class EmployeeView extends JFrame {
    private JTextField txtEmployeeId, txtName, txtDepartment, txtRole, txtPhone, txtEmail;
    private JTextArea txtOutput;
    private JButton btnAdd, btnUpdate, btnDelete, btnView, btnBack;


    private List<Employee> employeeList ;
    
    
public EmployeeView() {
        setTitle("Employee Management");
        setSize(1000, 600); // Set the size of the window
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); 
        setLocationRelativeTo(null); 

      
        employeeList = new ArrayList<>();

      
        // Create the input panel
        JPanel inputPanel = new JPanel();
        inputPanel.setLayout(new GridLayout(6, 2, 20, 20)); // 6 rows, 2 columns, with gaps
        inputPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10)); // Add padding
        
      
        inputPanel.add(new JLabel("Employee ID:"));
        txtEmployeeId = new JTextField();
        inputPanel.add(txtEmployeeId);

        inputPanel.add(new JLabel("Name:"));
        txtName = new JTextField();
        inputPanel.add(txtName);

        inputPanel.add(new JLabel("Department:"));
        txtDepartment = new JTextField();
        inputPanel.add(txtDepartment);

        inputPanel.add(new JLabel("Role:"));
        txtRole = new JTextField();
        inputPanel.add(txtRole);

        inputPanel.add(new JLabel("Phone:"));
        txtPhone = new JTextField();
        inputPanel.add(txtPhone);

        inputPanel.add(new JLabel("Email:"));
        txtEmail = new JTextField();
        inputPanel.add(txtEmail);

      
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 20)); 

        btnAdd = new JButton("Add");
        btnUpdate = new JButton("Update");
        btnDelete = new JButton("Delete");
        btnView = new JButton("View All");
        btnBack = new JButton("Back");

        buttonPanel.add(btnAdd);
        buttonPanel.add(btnUpdate);
        buttonPanel.add(btnDelete);
        buttonPanel.add(btnView);
        buttonPanel.add(btnBack);

       
        txtOutput = new JTextArea(15, 50);
        txtOutput.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(txtOutput);
        scrollPane.setPreferredSize(new Dimension(200, 200));
        scrollPane.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10)); // Add padding

       
        setLayout(new BorderLayout());
        add(inputPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.SOUTH);
        add(buttonPanel, BorderLayout.CENTER);

        

        
        btnAdd.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                addEmployee();
            }
        });

        btnUpdate.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                updateEmployee();
            }
        });

        btnDelete.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                deleteEmployee();
            }
        });

        btnView.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                viewAllEmployees();
            }
        });
        
        btnBack.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose(); 
                new Main().setVisible(true);
    }
        });
}

    
    private void addEmployee() {
        String employeeId = txtEmployeeId.getText();
        String name = txtName.getText();
        String department = txtDepartment.getText();
        String role = txtRole.getText();
        String phone = txtPhone.getText();
        String email = txtEmail.getText();

        
        if (employeeId.isEmpty() || name.isEmpty() || department.isEmpty() || role.isEmpty() || phone.isEmpty() || email.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Input all fields!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        
        for (Employee emp : employeeList) {
            if (emp.getEmployeeId().equals(employeeId)) {
                JOptionPane.showMessageDialog(this, "Employee ID exists!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
        }

        
        Employee employee = new Employee(employeeId, name, department, role, phone, email);
        employeeList.add(employee);
        
        System.out.println("Employee added: " + employee);
        System.out.println("Updated List: " + employeeList);
        
        clearFields();
        JOptionPane.showMessageDialog(this, "Employee added !", "Success", JOptionPane.INFORMATION_MESSAGE);
    }

   
    private void updateEmployee() {
        String employeeId = txtEmployeeId.getText();

       
        Employee employee = findEmployeeById(employeeId);
        if (employee == null) {
            JOptionPane.showMessageDialog(this, "Employee not found!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

      
        employee.setName(txtName.getText());
        employee.setDepartment(txtDepartment.getText());
        employee.setRole(txtRole.getText());
        employee.setPhone(txtPhone.getText());
        employee.setEmail(txtEmail.getText());

      
        JOptionPane.showMessageDialog(this, "Employee updated!", "Success", JOptionPane.INFORMATION_MESSAGE);
    }

   
    private void deleteEmployee() {
        String employeeId = txtEmployeeId.getText();

       
        Employee employee = findEmployeeById(employeeId);
        if (employee == null) {
            JOptionPane.showMessageDialog(this, "Employee not found!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

       employeeList.remove(employee);

       clearFields();

      
        JOptionPane.showMessageDialog(this, "Employee deleted!", "Success", JOptionPane.INFORMATION_MESSAGE);
    }

    
    private void viewAllEmployees() {
        if (employeeList.isEmpty()) {
            txtOutput.setText("No employees found.");
            return;
        }

      
        StringBuilder output = new StringBuilder();
        for (Employee emp : employeeList) {
            output.append(emp.toString()).append("\n");
        }
        txtOutput.setText(output.toString());
    }

   
    private Employee findEmployeeById(String employeeId) {
        for (Employee emp : employeeList) {
            if (emp.getEmployeeId().equals(employeeId)) {
                return emp;
            }
        }
        return null;
    }

   
    private void clearFields() {
        txtEmployeeId.setText("");
        txtName.setText("");
        txtDepartment.setText("");
        txtRole.setText("");
        txtPhone.setText("");
        txtEmail.setText("");
    }

    private static class Main {

        public Main() {
        }

        private void setVisible(boolean b) {
            throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
        }
    }

 
    private class Employee {
        private String employeeId;
        private String name;
        private String department;
        private String role;
        private String phone;
        private String email;

        public Employee(String employeeId, String name, String department, String role, String phone, String email) {
            this.employeeId = employeeId;
            this.name = name;
            this.department = department;
            this.role = role;
            this.phone = phone;
            this.email = email;
        }

        public String getEmployeeId() {
            return employeeId;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getDepartment() {
            return department;
        }

        public void setDepartment(String department) {
            this.department = department;
        }

        public String getRole() {
            return role;
        }

        public void setRole(String role) {
            this.role = role;
        }

        public String getPhone() {
            return phone;
        }

        public void setPhone(String phone) {
            this.phone = phone;
        }

        public String getEmail() {
            return email;
        }

        public void setEmail(String email) {
            this.email = email;
        }

        @Override
        public String toString() {
            return String.format("ID: %s, Name: %s, Department: %s, Role: %s, Phone: %s, Email: %s",
                    employeeId, name, department, role, phone, email);
        }
    }

    public static void main(String[] args) {
     
        SwingUtilities.invokeLater(() -> {
            new EmployeeView().setVisible(true);
        });
    }
        }
                
       
                


    
    
    
