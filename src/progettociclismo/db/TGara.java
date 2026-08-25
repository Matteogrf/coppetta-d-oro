/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package progettociclismo.db;

/**
 *
 * @author Teo
 */
public class TGara extends Tabella
{
    public static final String COD_GARA     = "cod";
    public static final String NOME         = "nome_gara"; 
    public static final String SOCIETA      = "nome_socita";
    public static final String DATA         = "data";
    
    public TGara()
    {
        super.nome = "gare";
        super.codice_drop = "drop table if exists "+nome+";";
        super.codice_create="create table if not exists "+nome+" "
                        + "("+COD_GARA+ " varchar(255) PRIMARY KEY,"
                        +NOME             +" varchar(255),"
                        +SOCIETA          +" varchar(255),"
                        +DATA             +" varchar(255));";
        super.codice_pr="insert into "+nome+" values (?, ?, ?, ?);";
        super.codice_update=" update "+nome 
                            +" set "+SOCIETA+" = ? , "
                            + DATA +" = ? "
                            + " where "+COD_GARA+" = ? ;";
    }
}
