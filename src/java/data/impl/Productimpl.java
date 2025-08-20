/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package data.impl;

import Model.Product;
import data.dao.ProductDao;
import java.sql.ResultSet;
import java.sql.Connection;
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
public class Productimpl implements ProductDao {

    Connection con = MySQLDriver.getConnection();

    @Override
    public List<Product> findAll() {
        List<Product> ListProduct = new ArrayList<>();
        String sql = "SELECT * FROM products";
        try {
            PreparedStatement sttm = con.prepareStatement(sql);      
            ResultSet rs = sttm.executeQuery();
            
            while (rs.next()){
                int id = rs.getInt("id");
                String name = rs.getString("name");
                String image = rs.getString("image");
                double price = rs.getDouble("price");
                int quantity = rs.getInt("quantity");
                boolean status = rs.getBoolean("status");
                int id_category = rs.getInt("id_category");
                ListProduct.add(new Product(id, name, image, price, quantity, status,id_category));
            }
        } catch (SQLException ex) {
            Logger.getLogger(Product.class.getName()).log(Level.SEVERE, null, ex);
        }
        return ListProduct;
    }
    
    @Override
    public Product findProduct(int id_product){
        String sql = "select * from products where id =" +id_product;
        try {
            PreparedStatement sttm = con.prepareStatement(sql);
            ResultSet rs = sttm.executeQuery();
            if(rs.next()) return new Product(rs);
        } catch (SQLException ex) {
            Logger.getLogger(Productimpl.class.getName()).log(Level.SEVERE, null, ex);
        } 
        return null;
    }
}
