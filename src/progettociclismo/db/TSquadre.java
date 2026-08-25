/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package progettociclismo.db;

/**
 *
 * @author Teo
 */
public class TSquadre extends Tabella
{
    public static final String COD_SOCIETA = "cod";
    public static final String NOME        = "nome_societa"; 

    public TSquadre()
    {
        super.nome = "squadre";
        super.codice_drop = "drop table if exists "+nome+";";
        super.codice_create="create table if not exists "+nome+" "
                        + "("+COD_SOCIETA +" varchar(255) PRIMARY KEY,"
                        +NOME             +" varchar(255));";
        super.codice_pr="insert into "+nome+" values (?, ?);";
        super.codice_update="UPDATE "+super.nome
                           +" SET "+NOME +" = ? "
                           +" WHERE "+COD_SOCIETA + " = ? ;";
    }
    
}
