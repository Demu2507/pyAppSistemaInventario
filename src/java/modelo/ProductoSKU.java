/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package modelo;

/**
 *
 * @author diego
 */
public class ProductoSKU {
    private String skupro;
    private String codprod;
    private String barraproducto;
    private String categoria;
    private String nompro;
    private String marcap;
    private double preciopro;
    private String local;
    private String estado;
    private String detallepro;
    
    public ProductoSKU() {
    }

    public ProductoSKU(String skupro, String codprod, String barraproducto, String categoria, String nompro, String marcap, double preciopro, String local, String estado, String detallepro) {
        this.skupro = skupro;
        this.codprod = codprod;
        this.barraproducto = barraproducto;
        this.categoria = categoria;
        this.nompro = nompro;
        this.marcap = marcap;
        this.preciopro = preciopro;
        this.local = local;
        this.estado = estado;
        this.detallepro = detallepro;
    }

   

    

    

    public String getSkupro() {
        return skupro;
    }

    public void setSkupro(String skupro) {
        this.skupro = skupro;
    }

    public String getBarraproducto() {
        return barraproducto;
    }

    public void setBarraproducto(String barraproducto) {
        this.barraproducto = barraproducto;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public String getNompro() {
        return nompro;
    }

    public void setNompro(String nompro) {
        this.nompro = nompro;
    }

    public double getPreciopro() {
        return preciopro;
    }

    public void setPreciopro(double preciopro) {
        this.preciopro = preciopro;
    }

    public String getLocal() {
        return local;
    }

    public void setLocal(String local) {
        this.local = local;
    }

    public String getCodprod() {
        return codprod;
    }

    public void setCodprod(String codprod) {
        this.codprod = codprod;
    }

    public String getMarcap() {
        return marcap;
    }

    public void setMarcap(String marcap) {
        this.marcap = marcap;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getDetallepro() {
        return detallepro;
    }

    public void setDetallepro(String detallepro) {
        this.detallepro = detallepro;
    }
    
}
