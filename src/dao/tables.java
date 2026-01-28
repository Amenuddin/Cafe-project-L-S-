/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import javax.swing.JOptionPane;


/**
 *
 * @author amenu
 */
public class tables {
    public static void main(String[]args){
         try{
             String userTable ="create table user(id int AUTO_INCREMENT primary key, name varchar(200),email varchar(200),mobileNumber varchar(200),address varchar(200),password varchar(200),securityQuestion varchar(200),answer varchar(200),status boolean default false,UNIQUE (email))";
             String adminTable="insert into user(name,email,mobileNumber,address,password,securityQuestion,answer,status) values('Admin','admin@gmail.com','9392354293','Vijayawada','1234','my role','admin',true)";
            DbOperations.setDataOrDelete(userTable,"User Table Created Successfully");
             DbOperations.setDataOrDelete(adminTable,"Admin details added Successfully");
            }catch(Exception e){
             JOptionPane.showMessageDialog(null,e);
         }
    }
}
