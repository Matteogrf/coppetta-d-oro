/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package progettociclismo;

import progettociclismo.db.CiclistaDAO;
import progettociclismo.db.SquadraDAO;

/**
 *
 * @author Teo
 */
public class AtletaInGara implements Comparable<AtletaInGara>
{
    private String ce_gara;
    private String ce_ciclista;
    private String categoria;
    private String societa;
    private int riserva;
    private int posizione;
    private int pettorale;
    private int batteria;
    private GaraBean gara;
    private CiclistaBean ciclista;
    private SquadraBean squadra;

    public AtletaInGara() {
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public void setCiclista(CiclistaBean ciclista) {
        this.ciclista = ciclista;
        this.ce_ciclista = ciclista.getCodice_fci();
    }

    public SquadraBean getSquadra()
    {
        if(squadra == null)
        {
            squadra = SquadraDAO.getSquadra(societa);
        }
        return squadra;
    }       

    public void setGara(GaraBean gara) {
        this.gara = gara;
        this.ce_gara = gara.getCodice_gara();
    }

    public void setPettorale(int pettorale) {
        this.pettorale = pettorale;
    }

    public void setPosizione(int posizione) {
        this.posizione = posizione;
    }

    public void setRiserva(int riserva) {
        this.riserva = riserva;
    }

    public String getCategoria() {
        return categoria;
    }

    public int getBatteria()
    {
        return batteria;
    }

    public void setBatteria(int batteria)
    {
        this.batteria = batteria;
    }
    
    public CiclistaBean getCiclista() 
    {
        if(ciclista == null)
        {
           ciclista = CiclistaDAO.getCiclista(ce_ciclista);
        }
        return ciclista;
    }

    public String getSocieta()
    {
        return societa;
    }

    public void setSocieta(String societa)
    {
        this.societa = societa;
    }    
    
    public void setSquadra(SquadraBean squadra) 
    {
        this.squadra = squadra;
        this.societa = squadra.getCodice_societa();
    }
    
    public GaraBean getGara() {
        return gara;
    }

    public int getPettorale() {
        return pettorale;
    }

    public int getPosizione() {
        return posizione;
    }

    public int getRiserva() {
        return riserva;
    }

    public String getCe_ciclista() {
        
        return ce_ciclista;
    }

    public String getCe_gara() {
        return ce_gara;
    }

    public void setCe_ciclista(String ce_ciclista) {
        ciclista = null;
        this.ce_ciclista = ce_ciclista;
    }

    public void setCe_gara(String ce_gara) {
        this.ce_gara = ce_gara;
    }

    public int compareTo(AtletaInGara o)
    {
        return ((Integer)getPosizione()).compareTo((Integer)o.getPosizione());
    }    
}
