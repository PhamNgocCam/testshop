/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package data.impl;

import Model.Category;
import java.sql.ResultSet;
import java.sql.Connection;
import data.dao.CategoryDao;
import data.driver.MySQLDriver;
import java.util.ArrayList;
import java.util.List;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.logging.Logger;
import java.util.logging.Level;

/**
 *
 * @author NgocCam
 */
public class Categoryimpl implements CategoryDao {
    Connection con = MySQLDriver.getConnection();

    @Override
    public List<Category> findAll() {
        List<Category> ListCategory = new ArrayList<>();
        String sql = "SELECT * FROM categories";
        try {
            PreparedStatement sttm = con.prepareStatement(sql);      
            ResultSet rs = sttm.executeQuery();
            
            while (rs.next()){
                int id = rs.getInt("id");
                String name = rs.getString("name");
                ListCategory.add(new Category(id, name));
            }
        } catch (SQLException ex) {
            Logger.getLogger(Category.class.getName()).log(Level.SEVERE, null, ex);
        }
        return ListCategory;
    }

    @Override
    public boolean insert(Category category) {
        return true;
    }

    @Override
    public boolean update(Category category) {
                return true;
    }

    @Override
    public boolean delete(int id) {
        return true;
    }

    @Override
    public Category findid(int id) {        
        return null;

    }
    
    
}
