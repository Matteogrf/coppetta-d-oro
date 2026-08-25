/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package progettociclismo;

/**
 *
 * @author Teo
 */
public class SquadraBean 
{
    private String codice_societa;
    private String nome;

    public SquadraBean()
    {
    }

    public SquadraBean(String codice_societa, String nome)
    {
        this.codice_societa = codice_societa;
        this.nome = nome;
    }

    public void setCodice_societa(String codice_societa)
    {
        this.codice_societa = codice_societa;
    }

    public void setNome(String nome)
    {
        this.nome = nome;
    }

    public String getCodice_societa()
    {
        return codice_societa;
    }

    public String getNome()
    {
        return nome;
    }   
    
}
