/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package progettociclismo;

import progettociclismo.db.SquadraDAO;

/**
 *
 * @author Teo
 */
public class CiclistaBean
{
    private String codice_fci;
    private String nome;
    private String cognome;
    private String codice_uci;
    private String codice_fiscale;
    private String sesso;
    private String data_nascita;
    
    
   
    public CiclistaBean()
    {
    } 


    public String getCodice_fci()
    {
        return codice_fci;
    }

    public String getCodice_fiscale()
    {
        return codice_fiscale;
    }

    public String getCodice_uci()
    {
        return codice_uci;
    }

    public String getCognome()
    {
        return cognome;
    }

    public String getData_nascita()
    {
        return data_nascita;
    }

    public String getNome()
    {
        return nome;
    }
  
    public String getSesso()
    {
        return sesso;
    }

    public void setCodice_fci(String codice_fci)
    {
        this.codice_fci = codice_fci;
    }

    public void setCodice_fiscale(String codice_fiscale)
    {
        this.codice_fiscale = codice_fiscale;
    }

    public void setCodice_uci(String codice_uci)
    {
        this.codice_uci = codice_uci;
    }

    public void setCognome(String cognome)
    {
        this.cognome = cognome;
    }

    public void setData_nascita(String data_nascita)
    {
        this.data_nascita = data_nascita;
    }

    public void setNome(String nome)
    {
        this.nome = nome;
    }
  
    public void setSesso(String sesso)
    {
        this.sesso = sesso;
    }
    
}
