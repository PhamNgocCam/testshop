/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package data.dao;


import data.impl.Productimpl;
import data.impl.Categoryimpl;
import data.impl.Userimpl;

/**
 *
 * @author NgocCam
 */
public class database {
    public static CategoryDao getCategoryDao(){
        return new Categoryimpl();
    }
    public static ProductDao getProductDao(){
          return new Productimpl();
        }
    public static UserDao getUserDao(){
          return new Userimpl();
        }
}

