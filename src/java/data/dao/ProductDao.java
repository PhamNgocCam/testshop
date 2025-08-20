/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package data.dao;

import Model.Product;
import java.util.List;

/**
 *
 * @author NgocCam
 */
public interface ProductDao {
    public List<Product> findAll();
    public Product findProduct(int id_product);
}
