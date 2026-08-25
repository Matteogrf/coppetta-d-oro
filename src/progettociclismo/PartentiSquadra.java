/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package progettociclismo;

/**
 *
 * @author Groff Matteo
 */
public class PartentiSquadra implements Comparable<PartentiSquadra>
{
    private SquadraBean squadra;
    private Integer m;
    private Integer f;

    public PartentiSquadra(SquadraBean squadra)
    {
        this.squadra = squadra;
        m = 0;
        f = 0;
    }

    public PartentiSquadra(SquadraBean squadra, Integer m, Integer f)
    {
        this.squadra = squadra;
        this.m = m;
        this.f = f;
    }

    public void setF(Integer f)
    {
        this.f = f;
    }

    public void setM(Integer m)
    {
        this.m = m;
    }

    public void setSquadra(SquadraBean squadra)
    {
        this.squadra = squadra;
    }

    public Integer getF()
    {
        return f;
    }

    public Integer getM()
    {
        return m;
    }

    public SquadraBean getSquadra()
    {
        return squadra;
    }
    
    public Integer getTotale()
    {
        return f+m;
    }
    
    public void incM()
    {
        m =  m+1;
    }
    
    public void incF()
    {
       f = f + 1;
    }

    public int compareTo(PartentiSquadra o)
    {
        return o.getTotale().compareTo(getTotale());
    }
}
