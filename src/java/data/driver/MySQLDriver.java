/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package data.driver;

import java.sql.Connection;
import data.utils.Constants;
import java.util.logging.Logger;
import java.util.logging.Level;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author NgocCam
 */
public class MySQLDriver {
    public static Connection getConnection(){
        try { 
              Class.forName("com.mysql.jdbc.Driver");
              try{
                  return DriverManager.getConnection(Constants.DB_URL,
                          Constants.USER,Constants.PASS);
              }catch (SQLException ex){
                  Logger.getLogger(MySQLDriver.class.getName()).log(Level.SEVERE, null, ex);
              }
        } catch (ClassNotFoundException ex) {
                Logger.getLogger(MySQLDriver.class.getName()).log(Level.SEVERE, null, ex);
        }
    return null;
    }
}
