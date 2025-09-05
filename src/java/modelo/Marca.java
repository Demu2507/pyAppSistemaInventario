    
package modelo;

import java.text.DecimalFormat;

public class Marca {
    private String idmarca;
    private String marca;
    private String idcate;
     private String nomcate;
    
    static int cuenta=1;
    DecimalFormat DEC= new DecimalFormat("001");
    public Marca() {
    }

    public Marca(String idmarca, String marca, String idcate,String nomcate) {
        this.idmarca = "M"+DEC.format(cuenta);
        this.marca = marca;
        this.idcate = idcate;
        cuenta++;
    }

    public String getIdmarca() {
        return idmarca;
    }

    public void setIdmarca(String idmarca) {
        this.idmarca = idmarca;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getIdcate() {
        return idcate;
    }

    public void setIdcate(String idcate) {
        this.idcate = idcate;
    }

    public String getNomcate() {
        return nomcate;
    }

    public void setNomcate(String nomcate) {
        this.nomcate = nomcate;
    }
    
    
}
