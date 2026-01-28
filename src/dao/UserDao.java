/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;
import model.User;
import javax.swing.JOptionPane;
import java.sql.*;
/**
 *
 * @author amenu
 */

public class UserDao {
    public static void save(User user){
        String query="insert into user(name,email,mobileNumber,address,password,securityQuestion,answer,status) value('"+user.getName()+"','"+user.getEmail()+"','"+user.getMobileNumber()+"','"+user.getAddress()+"','"+user.getPassword()+"','"+user.getSecurityQuestion()+"','"+user.getAnswer()+"',false)";
        DbOperations.setDataOrDelete(query, "Registred Successfully! Wait for Admin Approval");
    }
    
    public static User login(String email,String password)
    {
        User user=null;
        try{
            ResultSet rs = DbOperations.getData(
    "SELECT email, status AS userStatus FROM user " +
    "WHERE email='" + email + "' AND password='" + password + "'"
);

            if (rs.next()) {
             user = new User();
             user.setEmail(rs.getString("email"));
             user.setStatus(rs.getBoolean("userStatus")); // ✅ now compiles
}

       }
        catch(Exception e){
            JOptionPane.showMessageDialog(null,e);
        }
        return user;    
    }
}
