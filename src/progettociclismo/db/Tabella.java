/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package progettociclismo.db;

/**
 *
 * @author Teo
 */
public abstract class Tabella 
{
    protected String nome;
    protected String codice_create;
    protected String codice_drop;
    protected String codice_update;
    // Prepared Statement
    protected String codice_pr;

    public String getCodice_create()
    {
        return codice_create;
    }

    public String getNome()
    {
        return nome;
    }

    public String getCodice_drop()
    {
        return codice_drop;
    } 
}
