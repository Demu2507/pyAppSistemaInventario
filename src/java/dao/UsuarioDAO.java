
package dao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import util.MySQLConexion;
import modelo.Usuario;
import modelo.Validar;
import util.Conexion;
public class UsuarioDAO implements Validar{
Connection con;
    Conexion cn= new Conexion();
PreparedStatement ps;
ResultSet rs;
int r=0;
    @Override
    public int validar(Usuario u) {
        int r=0;
        String sql="select * from usuario where usuario=? and contraseña=?";
        try {
            con=cn.getConnection();
            ps=con.prepareStatement(sql);
            ps.setString(1, u.getUser());
            ps.setString(2, u.getContraseña());
            rs=ps.executeQuery();
            while(rs.next()){
                r=r+1;
                u.setUser(rs.getString("usuario"));
                u.setContraseña(rs.getString("contraseña"));
                
            }
            if(r==1){
                return 1;
            }else{
                return 0;
            }
        } catch (Exception e) {
            return 0;
        }
          
        
    }
  
    
        
    
}
