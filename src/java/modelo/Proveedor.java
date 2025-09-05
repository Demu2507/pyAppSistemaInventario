/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package modelo;

import java.text.DecimalFormat;

/**
 *
 * @author diego
 */
public class Proveedor {
    private String idprov;
    private String nomprove;
    private String ruc;
    private String pgweb;
    private String dirección;
    private int telefono;
    
    static int cuenta=1;
    DecimalFormat DEC = new DecimalFormat("000");
    
    public Proveedor() {
    }

    public Proveedor(String idprov,String nomprove ,String ruc, String pgweb, String dirección, int telefono) {
        this.idprov = "PRO"+DEC.format(cuenta);
        this.nomprove=nomprove;
        this.ruc = ruc;
        this.pgweb = pgweb;
        this.dirección = dirección;
        this.telefono = telefono;
        cuenta++;
    }

    public String getIdprov() {
        return idprov;
    }

    public void setIdprov(String idprov) {
        this.idprov = idprov;
    }

    public String getRuc() {
        return ruc;
    }

    public void setRuc(String ruc) {
        this.ruc = ruc;
    }

    public String getPgweb() {
        return pgweb;
    }

    public void setPgweb(String pgweb) {
        this.pgweb = pgweb;
    }

    public String getDirección() {
        return dirección;
    }

    public void setDirección(String dirección) {
        this.dirección = dirección;
    }

    public int getTelefono() {
        return telefono;
    }

    public void setTelefono(int telefono) {
        this.telefono = telefono;
    }

    public String getNomprove() {
        return nomprove;
    }

    public void setNomprove(String nomprove) {
        this.nomprove = nomprove;
    }
    
    
            
}
