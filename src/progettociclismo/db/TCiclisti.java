/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package progettociclismo.db;

/**
 *
 * @author Teo
 */
public class TCiclisti extends Tabella 
{
    public static final String CODICE_FCI   = "codice_fci";
    public static final String NOME         = "nome";
    public static final String COGNOME      = "cognome";    
    public static final String CODICE_UCI   = "codice_uci";
    public static final String CODICE_FISCALE = "codice_fiscale";
    public static final String SESSO        = "sesso";
    public static final String DATA_NASCITA = "data_nascita"; 
    
    public TCiclisti()
    {
        super.nome = "ciclisti";
        super.codice_create="create table if not exists "+nome+" "
                        + "("+CODICE_FCI    +" varchar(255) PRIMARY KEY,"
                        + NOME              +" varchar(255),"
                        + COGNOME           +" varchar(255),"                        
                        + CODICE_UCI        +" varchar(255),"
                        + CODICE_FISCALE    +" varchar(255),"
                        + SESSO             +" varchar(255),"
                        + DATA_NASCITA      +" varchar(255));";                      
                         
                        
        super.codice_drop="drop table if exists "+nome+";";
        super.codice_pr="insert into "+nome+" values (?,?,?,?,?,?,?);";
        super.codice_update="update "+nome+" "
                        + "set "+
                        NOME +" = ? ,"+
                        COGNOME +" = ? ,"+                        
                        CODICE_UCI +" = ? ,"+
                        CODICE_FISCALE +" = ? ,"+
                        SESSO +" = ? ,"+
                        DATA_NASCITA +" = ? "+ 
                        " where "+CODICE_FCI+"= ? ;";
    }    
}
