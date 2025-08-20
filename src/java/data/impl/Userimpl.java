/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package data.impl;

import Model.User;
import data.dao.UserDao;
import data.driver.MySQLDriver;
import data.utils.API;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.sql.ResultSet;

/**
 *
 * @author NgocCam
 */
public class Userimpl implements UserDao {
    Connection con = MySQLDriver.getConnection();
    public User find(String emailphone, String password){
        String sql;
        if(emailphone.contains("@"))
            sql = "select * from users where email='"+emailphone+"' "
                    + "and password ='"+API.getMd5(password)+"'";
        else sql = "select * from users where phone='"+emailphone+"' "
                    + "and password ='"+API.getMd5(password)+"'";
        try {
            PreparedStatement sttm = con.prepareStatement(sql);
            ResultSet rs = sttm.executeQuery();
            if(rs.next()){
                int id = rs.getInt("id");
                String  name = rs.getString("name");
                String  email = rs.getString("email");
                String  phone = rs.getString("phone");
                String  pass = rs.getString("password");
                String  role = rs.getString("role");
                return new User(id,name,email,phone,pass,role);
            }
        } catch (SQLException ex) {
            Logger.getLogger(Userimpl.class.getName()).log(Level.SEVERE, null, ex);
        }
        return null;
    }
    public User findUser(String emailphone){
        String sql;
        if(emailphone.contains("@"))
            sql = "select * from users where email='"+emailphone+"'";
        else sql = "select * from users where phone='"+emailphone+"'";
        try {
            PreparedStatement sttm = con.prepareStatement(sql);
            ResultSet rs = sttm.executeQuery();
            if(rs.next()){
                int id = rs.getInt("id");
                String  name = rs.getString("name");
                String  email = rs.getString("email");
                String  phone = rs.getString("phone");
                String  pass = rs.getString("password");
                String  role = rs.getString("role");
                return new User(id,name,email,phone,pass,role);
            }
        } catch (SQLException ex) {
            Logger.getLogger(Userimpl.class.getName()).log(Level.SEVERE, null, ex);
        }
        return null;
    }
    public void insertUser(String name, String email,String phone, String password){
        String Sql = "insert into users(name,email,phone,password, role) values('"+name+"','"+email+"','"+phone+"','"+password+"','')";
        try{
            PreparedStatement sttm = con.prepareStatement(Sql);
            sttm.execute();
        }catch(SQLException e){
            e.printStackTrace();
        }
    }
}
