/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package data.dao;

import Model.Category;
import java.util.List;

/**
 *
 * @author NgocCam
 */
public interface CategoryDao {
    public List<Category> findAll();
    public boolean insert (Category category);
    public boolean update (Category category);
    public boolean delete (int id);
    public Category findid(int id);
}
