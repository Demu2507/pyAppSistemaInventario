/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import modelo.CategoriaPro;
import modelo.Marca;
import util.MySQLConexion;

/**
 *
 * @author diego
 */
public class Nmarca {
    public List<Marca> lisMarca(){
       List<Marca> lis=new ArrayList();
       Connection cn=MySQLConexion.getConexion();
       try {
           String sql="select * from marca";
           PreparedStatement st= cn.prepareStatement(sql);
           ResultSet rs = st.executeQuery();
           while(rs.next()){
               Marca mr=new Marca();
               mr.setIdmarca(rs.getString(1));
               mr.setMarca(rs.getString(2));
               lis.add(mr);
               
           }
       } catch (Exception e) {
       }
           
       return lis;
   }
}
