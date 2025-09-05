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
import modelo.Marca;
import modelo.Proveedor;
import util.MySQLConexion;

/**
 *
 * @author diego
 */
public class NProveedor {
        public List<Proveedor> lisProveedor(){
       List<Proveedor> lis=new ArrayList();
       Connection cn=MySQLConexion.getConexion();
       try {
           String sql="select * from proveedor";
           PreparedStatement st= cn.prepareStatement(sql);
           ResultSet rs = st.executeQuery();
           while(rs.next()){
               Proveedor pr=new Proveedor();
               pr.setIdprov(rs.getString(1));
               pr.setRuc(rs.getString(2));
               pr.setNomprove(rs.getString(3));
               pr.setPgweb(rs.getString(4));
               pr.setDirección(rs.getString(5));
               pr.setTelefono(rs.getInt(6)) ;
               lis.add(pr);
               
           }
       } catch (Exception e) {
       }
           
       return lis;
   }
    
    
    
}
