/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package progettociclismo;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Teo
 */
public class GaraBean 
{
    private String codice_gara;
    private String nome_gara;
    private String societa_organizzatrice = "";
    private String data_gara = "";

    private List<AtletaInGara> partecipanti;

    public GaraBean()
    {
        partecipanti = new ArrayList<AtletaInGara>(100);
    }

    public GaraBean(String codice_gara, String nome_gara)
    {
        this.codice_gara = codice_gara;
        this.nome_gara = nome_gara;
    }

    public void setCodice_gara(String codice_gara)
    {
        this.codice_gara = codice_gara;
    }

    public void setNome_gara(String nome_gara)
    {
        this.nome_gara = nome_gara;
    }

    public String getCodice_gara()
    {
        return codice_gara;
    }

    public String getNome_gara()
    {
        return nome_gara;
    }

    public String getSocieta_organizzatrice() {
        return societa_organizzatrice;
    }

    public void setSocieta_organizzatrice(String societa_organizzatrice) {
        this.societa_organizzatrice = societa_organizzatrice;
    }

    public String getData_gara() {
        return data_gara;
    }

    public void setData_gara(String data_gara) {
        this.data_gara = data_gara;
    }

    public List<AtletaInGara> getPartecipanti() {
        return partecipanti;
    }

    public void addPartecipante( AtletaInGara atleta)
    {
        partecipanti.add(atleta);
    }

    public void setPartecipanti(List<AtletaInGara> partecipanti)
    {
        this.partecipanti = partecipanti;
    }
    
    
}
