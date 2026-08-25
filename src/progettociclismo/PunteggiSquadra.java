/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package progettociclismo;

/**
 *
 * @author Teo
 */
public class PunteggiSquadra implements Comparable<PunteggiSquadra> 
{
    int punti = 0;
    SquadraBean squadra;

    public int getPunti()
    {
        return punti;
    }

    public SquadraBean getSquadra()
    {
        return squadra;
    }

    public void setPunti(int punti)
    {
        this.punti = punti;
    }

    public void setSquadra(SquadraBean squadra)
    {
        this.squadra = squadra;
    }

    public PunteggiSquadra(int punti, SquadraBean squadra)
    {
        this.punti = punti;
        this.squadra = squadra;
    }
    
    public void sommaPunti(int n)
    {
        punti *= n;
    }

    public int compareTo(PunteggiSquadra o)
    {
        Integer i = Integer.valueOf(punti);
        return ((Integer)o.getPunti()).compareTo(i);
    }
}
