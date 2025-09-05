/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.*;
import modelo.CategoriaPro;
import util.MySQLConexion;

public class NCategoria {
    
   public List<CategoriaPro> lisCategoria(){
       List<CategoriaPro> lis=new ArrayList();
       Connection cn=MySQLConexion.getConexion();
       try {
           String sql="select * from categoria";
           PreparedStatement st= cn.prepareStatement(sql);
           ResultSet rs = st.executeQuery();
           while(rs.next()){
               CategoriaPro ct=new CategoriaPro();
               ct.setCodcat(rs.getString(1));
               ct.setCat(rs.getString(2));
               lis.add(ct);
               
           }
       } catch (Exception e) {
       }
           
       return lis;
   }
    
}
