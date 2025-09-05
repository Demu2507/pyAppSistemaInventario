
package modelo;

import java.text.DecimalFormat;

/**
 *
 * @author diego
 */
public class CategoriaPro {
    private String codcat;
    private String cat;
    static int cuenta=1;
    private DecimalFormat DEC=new DecimalFormat("000");
    
    public CategoriaPro() {
    }

    public CategoriaPro(String codcat, String cat) {
        this.codcat = "C"+DEC.format(cuenta);
        this.cat = cat;
        cuenta++;
    }

    public String getCodcat() {
        return codcat;
    }

    public void setCodcat(String codcat) {
        this.codcat = codcat;
    }

    public String getCat() {
        return cat;
    }

    public void setCat(String cat) {
        this.cat = cat;
    }
    

}
