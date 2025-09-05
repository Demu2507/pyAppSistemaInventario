
package dao;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;
import modelo.Producto;
import modelo.ProductoSKU;
import modelo.Proveedor;
import util.MySQLConexion;

public class NProducto { 
    public List<Producto> filtra(String pro){
    List<Producto> lis=new ArrayList();
    Connection cn=MySQLConexion.getConexion();
    try{
      String sql="select producto.codpro,producto.barrapro,producto.nompro,marca.nommar, producto.idprove,producto.preciopro,producto.estadopro"
              + " from producto INNER JOIN marca on marca.idmar=producto.idmar where nompro like ?";  
        PreparedStatement st=cn.prepareStatement(sql);
        st.setString(1, pro+"%");
        ResultSet rs=st.executeQuery();
        while(rs.next()){//leer cada fila de la tabla
            Producto p=new Producto();
            p.setCodpro(rs.getString(1));
            p.setBarrapro(rs.getString(2));
            p.setNomproducto(rs.getString(3));
            p.setMarcap(rs.getString(4));
            p.setNomprove(rs.getString(5));
            p.setPrecio(rs.getDouble(6));
            p.setEstadopro(rs.getString(7));
            lis.add(p); //el objeto prestamo de un cliente pasar a la lista
        }
    }catch(Exception ex){
        ex.printStackTrace();
    }
       return lis;
   } 
    
    public List<Producto> lisProductoxcate(String id){
        List<Producto> lis = new ArrayList();
        Connection cn=MySQLConexion.getConexion();
         try {
            String sql="SELECT codpro,barrapro,nompro,marca.nommar,preciopro,estadopro from producto join marca on marca.idmar=producto.idmar where idcate=?";
             PreparedStatement st=cn.prepareStatement(sql);
             st.setString(1, id); 
             ResultSet rs=st.executeQuery();
             while(rs.next()){
                 Producto pd= new Producto();
                 pd.setCodpro(rs.getString(1));
                 pd.setBarrapro(rs.getString(2));             
                 pd.setNomproducto(rs.getString(3));
                 pd.setMarcap(rs.getString(4));
                 pd.setPrecio(rs.getDouble(5));
                 pd.setEstadopro(rs.getString(6));
                 
                 lis.add(pd);
             }
        } catch (Exception e) {
        }
        
        return lis;
    }
    
    
    public List<Producto> lisProducto(){
       List<Producto> lis=new ArrayList();
       Connection cn=MySQLConexion.getConexion();
       try {
            String sql="select producto.codpro,producto.barrapro,producto.nompro,marca.NOMMAR, producto.idprove,producto.preciopro,producto.estadopro from producto INNER JOIN marca on marca.idmar=producto.idmar";
           PreparedStatement st= cn.prepareStatement(sql);
           ResultSet rs = st.executeQuery();
           while(rs.next()){
               Producto pr=new Producto();
               pr.setCodpro(rs.getString(1));
               pr.setBarrapro(rs.getString(2));
               pr.setNomproducto(rs.getString(3));
               pr.setMarcap(rs.getString(4));
               pr.setIdprove(rs.getString(5));
               pr.setPrecio(rs.getDouble(6));
               pr.setEstadopro(rs.getString(7));
              
               lis.add(pr);
               
           }
       } catch (Exception e) {
       }
           
       return lis;
   }
    
    
     public void adicion(Producto a){
     Connection cn=MySQLConexion.getConexion();
     try{
       String sql="{call spadiPro(?,?,?,?,?,?,?,?,?)}";  
       CallableStatement st=cn.prepareCall(sql);
       st.setString(1,a.getBarrapro());
       st.setString(2, a.getIdprove());
       st.setString(3, a.getIdcat());
       st.setString(4, a.getNomproducto());
       st.setString(5, a.getIdmarca());
       st.setDouble(6, a.getCostoi());
       st.setDouble(7, a.getPsigv());
       st.setDouble(8, a.Pfinal());
       st.setString(9,a.getEstadopro());
      
       st.executeUpdate();
     }catch(Exception ex){
         ex.printStackTrace();
     }
     }
     
      public Producto consulta(String codpro) {
        Producto p=null;
        Connection cn = MySQLConexion.getConexion();
        try {
            String sql="SELECT codpro,barrapro,idprove,nompro,idmar,costoi,presinigv,preciopro,estadopro FROM PRODUCTO where codpro=?"; 
            PreparedStatement st = cn.prepareStatement(sql);
            st.setString(1, codpro);
            ResultSet rs = st.executeQuery();//captura los datos devueltos por sql
            //leemos fila x fila
            if(rs.next()) {
                //pasar cada registro al arraylist  
                p = new Producto();
                p.setCodpro(rs.getString(1));
                p.setBarrapro(rs.getString(2));
                p.setIdprove(rs.getString(3));
                p.setNomproducto(rs.getString(4));
                p.setIdmarca(rs.getString(5));                        
                p.setCostoi(rs.getDouble(6));                        
                p.setPsigv(rs.getDouble(7));                        
                p.setPrecio(rs.getDouble(8));                        
                p.setEstadopro(rs.getString(9));                        
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return p;
    } 
    
    
    public void modifica(Producto p){
        Connection cn=MySQLConexion.getConexion();
        try{
            
            String sql="update producto set barrapro=?, nompro=?, idprove=?, idmar=?, costoi=?,presinigv=?,preciopro=?,estadopro=? where codpro=?";
            //prepara la instruccion sql que sera ejecutada mediante la conexion
            PreparedStatement st=cn.prepareStatement(sql);
            st.setString(1, p.getBarrapro());
            st.setString(2, p.getNomproducto());
            st.setString(3, p.getIdprove());
            st.setString(4, p.getIdmarca());
            st.setDouble(5, p.getCostoi());
            st.setDouble(6, p.getPsigv());
            st.setDouble(7, p.Pfinal());
            st.setString(8, p.getEstadopro());
            st.setString(9, p.getCodpro());
            st.executeUpdate();          
        }catch(Exception ex){
            ex.printStackTrace();
        }
    }
 
    
     public void modificagarantia(ProductoSKU p){
        Connection cn=MySQLConexion.getConexion();
        try{
            
            String sql="update skuproducto set estadop=?,detallepro=? where skupro=?";
            //prepara la instruccion sql que sera ejecutada mediante la conexion
            PreparedStatement st=cn.prepareStatement(sql);
            
            st.setString(1, p.getEstado());
            st.setString(2, p.getDetallepro());
            st.setString(3, p.getSkupro());
   
            st.executeUpdate();          
        }catch(Exception ex){
            ex.printStackTrace();
        }
    }
     public List<ProductoSKU> lisSKU(String id){
        List<ProductoSKU> lis = new ArrayList();
        Connection cn=MySQLConexion.getConexion();
         try {
            String sql="select skuproducto.skupro,producto.codpro,producto.barrapro,producto.nompro,marca.NOMMAR,producto.preciopro,skuproducto.estadop,tienda.nom from producto JOIN skuproducto on skuproducto.idpro=producto.codpro"
                    + " join marca on producto.idmar=marca.idmar join tienda on skuproducto.idtienda=tienda.idtienda where CODPRO=?;";
             PreparedStatement st=cn.prepareStatement(sql);
             st.setString(1, id); 
             ResultSet rs=st.executeQuery();
             while(rs.next()){
                 ProductoSKU ps= new ProductoSKU();
                 ps.setSkupro(rs.getString(1));
                 ps.setCodprod(rs.getString(2));
                 ps.setBarraproducto(rs.getString(3));
                 ps.setNompro(rs.getString(4));
                 ps.setMarcap(rs.getString(5));
                 ps.setPreciopro(rs.getDouble(6));
                 ps.setEstado(rs.getString(7));
                 ps.setLocal(rs.getString(8));
                 lis.add(ps);
             }
        } catch (Exception e) {
        }
        
        return lis;
    }
   
    public ProductoSKU consultaGarantia(String codp) {
        ProductoSKU pq=null;
        Connection cn = MySQLConexion.getConexion();
        try {
            String sql="SELECT skupro,producto.nompro,tienda.nom,estadop,detallepro from skuproducto join producto on skuproducto.idpro=producto.codpro join tienda on tienda.idtienda=skuproducto.idtienda where skupro=?"; 
            PreparedStatement st = cn.prepareStatement(sql);
            st.setString(1, codp);
            ResultSet rs = st.executeQuery();//captura los datos devueltos por sql
            //leemos fila x fila
            if(rs.next()) {
                //pasar cada registro al arraylist  
                pq = new ProductoSKU();
                pq.setSkupro(rs.getString(1));
                pq.setNompro(rs.getString(2));
                pq.setLocal(rs.getString(3));
                pq.setEstado(rs.getString(4));
                pq.setDetallepro(rs.getString(5));
                                      
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return pq;
    }
    public List<ProductoSKU> lisGarantia(){
       List<ProductoSKU> lis=new ArrayList();
       Connection cn=MySQLConexion.getConexion();
       try {
            String sql="SELECT skupro,producto.nompro,tienda.nom,estadop,detallepro from skuproducto join producto on skuproducto.idpro=producto.codpro join tienda on tienda.idtienda=skuproducto.idtienda where estadop='GARANTIA'";
           PreparedStatement st= cn.prepareStatement(sql);
           ResultSet rs = st.executeQuery();
           while(rs.next()){
               ProductoSKU pr=new ProductoSKU();
               pr.setSkupro(rs.getString(1));
               pr.setNompro(rs.getString(2));
               pr.setLocal(rs.getString(3));
               pr.setEstado(rs.getString(4));
               pr.setDetallepro(rs.getString(5));   
              
               lis.add(pr);
               
           }
       } catch (Exception e) {
       }
           
       return lis;
   }
    
    
    
}
