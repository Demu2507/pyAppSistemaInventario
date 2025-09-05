
package modelo;

import java.text.DecimalFormat;

/**
 *
 * @author diego
 */
public class Producto {
        private String codpro;
        private String barrapro;
        private String nomprove;
        private String idcat;
        private String nomproducto;
        private double costoi;
        private double psigv;
        private String idmarca;
        private String idprove;
        private String marcap;
        private double precio;
        private String estadopro;
        private String codcate;

    public Producto() {
    }

    public Producto(String codpro, String barrapro, String nomprove, String idcat, String nomproducto, double costoi, double psigv, String idmarca, String idprove, String marcap, double precio, String estadopro, String codcate) {
        this.codpro = codpro;
        this.barrapro = barrapro;
        this.nomprove = nomprove;
        this.idcat = idcat;
        this.nomproducto = nomproducto;
        this.costoi = costoi;
        this.psigv = psigv;
        this.idmarca = idmarca;
        this.idprove = idprove;
        this.marcap = marcap;
        this.precio = precio;
        this.estadopro = estadopro;
        this.codcate = codcate;
    }

    

    public double Pfinal(){
        return getPsigv()*0.18+getPsigv();
    }
    public String getCodpro() {
        return codpro;
    }

    public void setCodpro(String codpro) {
        this.codpro = codpro;
    }

    public String getBarrapro() {
        return barrapro;
    }

    public void setBarrapro(String barrapro) {
        this.barrapro = barrapro;
    }

    public String getNomprove() {
        return nomprove;
    }

    public void setNomprove(String nomprove) {
        this.nomprove = nomprove;
    }

    public String getIdcat() {
        return idcat;
    }

    public void setIdcat(String idcat) {
        this.idcat = idcat;
    }

    public String getNomproducto() {
        return nomproducto;
    }

    public void setNomproducto(String nomproducto) {
        this.nomproducto = nomproducto;
    }

    public String getIdmarca() {
        return idmarca;
    }

    public void setIdmarca(String idmarca) {
        this.idmarca = idmarca;
    }

    public String getIdprove() {
        return idprove;
    }

    public void setIdprove(String idprove) {
        this.idprove = idprove;
    }

    public String getMarcap() {
        return marcap;
    }

    public void setMarcap(String marcap) {
        this.marcap = marcap;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public String getEstadopro() {
        return estadopro;
    }

    public void setEstadopro(String estadopro) {
        this.estadopro = estadopro;
    }

    public String getCodcate() {
        return codcate;
    }

    public void setCodcate(String codcate) {
        this.codcate = codcate;
    }

    public double getCostoi() {
        return costoi;
    }

    public void setCostoi(double costoi) {
        this.costoi = costoi;
    }

    public double getPsigv() {
        return psigv;
    }

    public void setPsigv(double psigv) {
        this.psigv = psigv;
    }

    
    
}
