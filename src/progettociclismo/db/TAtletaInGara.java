/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package progettociclismo.db;

/**
 *
 * @author Teo
 */
public class TAtletaInGara extends Tabella
{
    public static final String CE_GARA     = "ce_gara";
    public static final String CE_CICLISTA = "corridore";
    public static final String CATEGORIA   = "categoria";
    public static final String RISERVA     = "riserva";
    public static final String POSIZIONE   = "posizione";
    public static final String PETTORALE   = "pettorale";
    public static final String BATTERIA    = "batteria"; 
    public static final String SOCIETA     = "societa"; 

    public TAtletaInGara()
    {
        super.nome = "atleta_in_gara";
        super.codice_drop = "drop table if exists "+nome+";";
        super.codice_create="create table if not exists "+nome+" "
                        + "("+CE_GARA     + " varchar(255) not null,"
                        +CE_CICLISTA      +" varchar(255) not null,"
                        +CATEGORIA        +" varchar(255),"
                        +RISERVA          +" INTEGER,"
                        +POSIZIONE        +" INTEGER,"
                        +PETTORALE        +" INTEGER,"
                        +BATTERIA         +" INTEGER,"
                        +SOCIETA          +" varchar(255));";
        super.codice_pr="insert into "+nome+" values (?, ?, ?, ?, ?, ?, ? , ?);";
        super.codice_update="update "+nome+" "
                        + "set "+
                        RISERVA +" = ? ,"+
                        POSIZIONE +" = ? ,"+                        
                        PETTORALE +" = ? ,"+
                        BATTERIA  +" = ? ," +
                        CATEGORIA +" = ? ," +
                        SOCIETA   +" = ?" +  
                        " where "+CE_GARA+"= ? AND "+CE_CICLISTA+" = ? ;";
    }
    
    
    
}
