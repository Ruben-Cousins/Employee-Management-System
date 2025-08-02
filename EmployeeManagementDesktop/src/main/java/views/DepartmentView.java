package views;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;
import java.awt.BorderLayout;
import models.Employee;

public class DepartmentView extends JFrame {
    private JTextField txtDepartmentId, txtDepartmentName;
    private JTextArea txtOutput;
    private JButton btnAdd, btnUpdate, btnDelete, btnView, btnBack;


    private List<Department> departmentList ;
    
    
public DepartmentView() {
        setTitle("Department Management");
        setSize(600, 400); // Set the size of the window
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); 
        setLocationRelativeTo(null); 

      
        departmentList = new ArrayList<>();

      
        // Create the input panel
        JPanel inputPanel = new JPanel();
        inputPanel.setLayout(new GridLayout(2, 2, 20, 20)); // 6 rows, 2 columns, with gaps
        inputPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10)); // Add padding
        
      
        inputPanel.add(new JLabel("Department ID:"));
        txtDepartmentId = new JTextField();
        inputPanel.add(txtDepartmentId);

        inputPanel.add(new JLabel("Department Name:"));
        txtDepartmentName = new JTextField();
        inputPanel.add(txtDepartmentName);

        

      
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

       
        txtOutput = new JTextArea();
        txtOutput.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(txtOutput);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10)); // Add padding

       
        setLayout(new BorderLayout());
        add(inputPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.SOUTH);
        add(buttonPanel, BorderLayout.CENTER);

        

        
        btnAdd.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                addDepartment();
            }
        });

        btnUpdate.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                updateDepartment();
            }
        });

        btnDelete.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                deleteDepartment();
            }
        });

        btnView.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                viewAllDepartment();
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

    
    private void addDepartment() {
        String departmentId = txtDepartmentId.getText();
        String departmentName = txtDepartmentName.getText();
        
        
        if (departmentId.isEmpty() || departmentName.isEmpty()){
            JOptionPane.showMessageDialog(this, "Input all fields!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        
        for (Department dept : departmentList) {
            if (dept.getDepartmentId().equals(departmentId)) {
                JOptionPane.showMessageDialog(this, "Departement ID exists!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
        }

        
        Department department = new Department(departmentId, departmentName);
        departmentList.add(department);

        System.out.println("Department Added: " + department);
        System.out.println("Updated List: " + departmentList);
        
        clearFields();
        JOptionPane.showMessageDialog(this, "Department added !", "Success", JOptionPane.INFORMATION_MESSAGE);
    }

   
    private void updateDepartment() {
        String departmentId = txtDepartmentId.getText();

       
        Department department = findDepartmentById(departmentId);
        if (department == null) {
            JOptionPane.showMessageDialog(this, "Department not found!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

      
        department.setDepartmentName(txtDepartmentName.getText());
        
      
        JOptionPane.showMessageDialog(this, "Department updated!", "Success", JOptionPane.INFORMATION_MESSAGE);
    }

   
    private void deleteDepartment() {
        String departmentId = txtDepartmentId.getText();
        
        Department department = findDepartmentById(departmentId);

        if (department == null) {
            JOptionPane.showMessageDialog(this, "Department not found!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

       departmentList.remove(department);

       clearFields();

      
        JOptionPane.showMessageDialog(this, "Department deleted!", "Success", JOptionPane.INFORMATION_MESSAGE);
    }

    
    private void viewAllDepartment() {
        if (departmentList.isEmpty()) {
            txtOutput.setText("No departments found.");
            return;
        }

      
        StringBuilder output = new StringBuilder("Departments:\n");
        for (Department dept: departmentList) {
            output.append(dept.toString()).append("\n");
        }
        txtOutput.setText(output.toString());
    }

   
    private Department findDepartmentById(String departmentId) {
        for (Department dept : departmentList) {
            if (dept.getDepartmentId().equals(departmentId)) {
                return dept;
            }
        }
        return null;
    }

   
    private void clearFields() {
        txtDepartmentId.setText("");
        txtDepartmentName.setText("");
        
    }

    public void displayAllEmployees(List<Employee> employees) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    public void displayMessage(String employee_removed_successfully) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    private static class Main {

        public Main() {
        }

        private void setVisible(boolean b) {
            throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
        }
    }

 
    private class Department {
        private String departmentId;
        private String departmentName;
        

        public Department(String departmentId, String departmentName) {
            this.departmentId = departmentId;
            this.departmentName = departmentName;
          
        }

        public String getDepartmentId() {
            return departmentId;
        }

        public String getDepartmentName() {
            return departmentName;
        }

        public void setDepartmentName(String departmentName) {
            this.departmentName = departmentName;
        }

        

        @Override
        public String toString() {
            return String.format("ID: %s, Name: %s", departmentId, departmentName); 
                   
        }
    }

    public static void main(String[] args) {
      SwingUtilities.invokeLater(() -> {
            new DepartmentView().setVisible(true);
        });
    }
        }