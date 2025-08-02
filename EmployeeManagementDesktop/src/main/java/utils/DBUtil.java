package utils;

import java.sql.*;

public class DBUtil {
    
    public DBUtil(){}
    
    String username = "postgres";
    String pwd= "Kab72963";
    private static final String conURL = "jdbc:postgresql://localhost:5433/employee_management";
    private static final String DRIVER = "org.postgresql.Driver";
    
    Connection con;
    
    public Connection getCon() throws ClassNotFoundException{
        try{
            Class.forName(DRIVER);
            this.con = DriverManager.getConnection(conURL, username, pwd);
            if (this.con != null) {
                System.out.println("Connected to database");
            }
        } catch (SQLException ex) {
            System.out.println("Could not connect: " + ex.getMessage());
        }
        return con;
        
    }
public void add(String employee_id, String full_name, String department, String role, String phone, String email) throws ClassNotFoundException{
        Connection conn;
        PreparedStatement pstmt;
        try {
            conn = getCon();
            
            pstmt = conn.prepareStatement("INSERT INTO employee (employee_id, full_name, department, role, password, phone, email) VALUES (?, ?, ?, ?, ?, ?)");
            pstmt.setString(1, employee_id);
            pstmt.setString(2, full_name);
            pstmt.setString(3, department);
            pstmt.setString(4, role);
            pstmt.setString(5, phone);
            pstmt.setString(6, email);
            
            
            pstmt.executeUpdate();
        } catch (SQLException ex) {
            System.out.println("Could not add data: " + ex.getMessage());
        }
    }    
    }