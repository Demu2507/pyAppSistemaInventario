
package modelo;

import java.text.DecimalFormat;

/**
 *
 * @author diego
 */
public class Usuario {
    private String nombre;
    private String apellido;
    private String direccion;
    private int celular;
    private String correo;
    private String user;
    private String contraseña;
    private String idrol;
    private String rol;
    private String estado;
        
    
    public Usuario() {
    }

    public Usuario(String nombre, String apellido, String direccion, int celular, String correo, String user, String contraseña, String idrol, String rol, String estado) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.direccion = direccion;
        this.celular = celular;
        this.correo = correo;
        this.user = user;
        this.contraseña = contraseña;
        this.idrol = idrol;
        this.rol = rol;
        this.estado = estado;
    }

    

    

    public String nombrescom(){
        return getNombre()+" "+getApellido();
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public int getCelular() {
        return celular;
    }

    public void setCelular(int celular) {
        this.celular = celular;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getUser() {
        return user;
    }

    public void setUser(String user) {
        this.user = user;
    }

    public String getContraseña() {
        return contraseña;
    }

    public void setContraseña(String contraseña) {
        this.contraseña = contraseña;
    }

    public String getIdrol() {
        return idrol;
    }

    public void setIdrol(String idrol) {
        this.idrol = idrol;
    }

    public String getRol() {
        return rol;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
    
 
    
    
}
