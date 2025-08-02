package views;

 
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;
import java.awt.BorderLayout;

public class PayrollView extends JFrame {
    private JTextField txtEmployeeId, txtSalary, txtPaymentDate;
    private JTextArea txtOutput;
    private JButton btnGeneratePayslip, btnViewHistory, btnBack;


    private List<Payroll> payrollList ;
    
    
public PayrollView() {
        setTitle("Payroll Management");
        setSize(1000, 600); // Set the size of the window
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); 
        setLocationRelativeTo(null); 

      
        payrollList = new ArrayList<>();

      
        // Create the input panel
        JPanel inputPanel = new JPanel();
        inputPanel.setLayout(new GridLayout(3, 2, 20, 20)); // 6 rows, 2 columns, with gaps
        inputPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10)); // Add padding
        
      
        inputPanel.add(new JLabel("Employee ID:"));
        txtEmployeeId = new JTextField();
        inputPanel.add(txtEmployeeId);

        inputPanel.add(new JLabel("Salary:"));
        txtSalary = new JTextField();
        inputPanel.add(txtSalary);

        inputPanel.add(new JLabel("Payment Date:"));
        txtPaymentDate = new JTextField();
        inputPanel.add(txtPaymentDate);

        

      
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 20)); 

        btnGeneratePayslip = new JButton("Generate Payslip");
        btnViewHistory = new JButton("View History");
        btnBack = new JButton("Back");

        buttonPanel.add(btnGeneratePayslip);
        buttonPanel.add(btnViewHistory);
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

        btnGeneratePayslip.addActionListener(this::generatePayslip);
        
        btnViewHistory.addActionListener(this::viewHistory);

 btnBack.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose(); 
                new Main().setVisible(true);
    }
        });

        
       
}

private JButton createStyledButton(String text, Color color) {
        JButton button = new JButton(text);
        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20)); // Add padding
        return button;
    }


private void generatePayslip(ActionEvent e){
    String employeeId = txtEmployeeId.getText();
    String salary = txtSalary.getText();
    String paymentDate = txtPaymentDate.getText();
    
    if(employeeId.isEmpty()|| salary.isEmpty() || paymentDate.isEmpty()){
        JOptionPane.showMessageDialog(this, "Inputs are required!","Error", JOptionPane.ERROR_MESSAGE);
        return;
    }
    
    Payroll payroll = new Payroll(employeeId, salary, paymentDate);
    payrollList.add(payroll);
    System.out.println("Payroll added: " + payroll);
    System.out.println("Updated payroll : " + payrollList);
   
    clearFields();
    JOptionPane.showMessageDialog(this, "Payslip generated!", "Success", JOptionPane.INFORMATION_MESSAGE);
}

private void viewHistory(ActionEvent e){
    if(payrollList.isEmpty()){
        txtOutput.setText("No payroll records found.");
        return;
    } else {
        System.out.println("Updated payroll : " + payrollList);
    }
    
    StringBuilder output = new StringBuilder();
    for(Payroll payroll : payrollList){output.append(payroll.toString()).append("\n");
    }
}

    // Helper method to clear input fields
    private void clearFields() {
        txtEmployeeId.setText("");
        txtSalary.setText("");
        txtPaymentDate.setText("");
    }

    public void displayPayroll(models.Payroll payroll) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    // Payroll class to represent payroll records
    private static class Payroll {
        private String employeeId;
        private String salary;
        private String paymentDate;

        public Payroll(String employeeId, String salary, String paymentDate) {
            this.employeeId = employeeId;
            this.salary = salary;
            this.paymentDate = paymentDate;
        }

        public String getEmployeeId() {
            return employeeId;
        }

        public String getSalary() {
            return salary;
        }

        public void setSalary(String salary) {
            this.salary = salary;
        }

        public String getPaymentDate() {
            return paymentDate;
        }

        public void setPaymentDate(String paymentDate) {
            this.paymentDate = paymentDate;
        }

        @Override
        public String toString() {
            return String.format("Employee ID: %s, Salary: %s, Payment Date: %s", employeeId, salary, paymentDate);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new PayrollView().setVisible(true);
        });
    }

    private static class Main {

        public Main() {
        }

        private void setVisible(boolean b) {
            throw new UnsupportedOperationException("Not supported yet.");
        }
    }
}
    
    