/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package progettociclismo.db;

import java.sql.*;
import java.util.logging.Level;
import java.util.logging.Logger;
import progettociclismo.MyLogger;
/**
 *
 * @author Teo
 */
public final class DBManager 
{
    private static DBManager instance;  
    private Connection con;
    private DBManager()
    {
        try
        {
            Class.forName("org.sqlite.JDBC");
            con = DriverManager.getConnection("jdbc:sqlite:ciclisti.db");
            con.setAutoCommit(true);           
        }
        catch (Exception ex) {MyLogger.log(ex.getMessage());}
    }
    
    public static DBManager getInstance()
    {
        if(instance == null) instance = new DBManager();
        return instance;
    }

    public Connection getCon()
    {
        try
        {
           // Class.forName("org.sqlite.JDBC");
           // return DriverManager.getConnection("jdbc:sqlite:ciclisti.db");
            return con;
        }
        catch (Exception ex) {MyLogger.log(ex.getMessage());
        }
        return con;
    }    
    
    @Override
    protected void finalize() throws Throwable
    {        
        try{ con.close(); } catch(Exception ex) { MyLogger.log(ex.getMessage()); }
        super.finalize();
    }  
    
    /** Controlla la consistenza del database. Creando e sistemando le tabelle se non sono a posto */
    public void checkDB()
    {
         try
        {
            Statement st = con.createStatement();
            
            st.executeUpdate(new TCiclisti().codice_create);            
            st.executeUpdate(new TSquadre().codice_create);
            st.executeUpdate(new TGara().codice_create);
            st.executeUpdate(new TAtletaInGara().codice_create);
        }
        catch (SQLException ex)  { MyLogger.log(ex.getMessage());
         }  
    }
    
    public void commit()
    {
        try

        {           
            con.close();
            instance = null;
            this.getInstance();
        }
        catch (SQLException ex)
        {
           MyLogger.log("Errore commit: "+ex.getMessage());
        }
    }
    
    /** Cancella i dati presenti nel database */
    public void clearDB()
    {
        try
        {
            Statement st = con.createStatement();
            
            st.executeUpdate(new TCiclisti().codice_drop );
            st.executeUpdate(new TSquadre().codice_drop);
            st.executeUpdate(new TGara().codice_drop);
            st.executeUpdate(new TAtletaInGara().codice_drop);
            
            st.executeUpdate(new TCiclisti().codice_create);
            st.executeUpdate(new TSquadre().codice_create);
            st.executeUpdate(new TGara().codice_create);
            st.executeUpdate(new TAtletaInGara().codice_create);
        }
        catch (SQLException ex)  { MyLogger.log(ex.getMessage());    }        
    }
    
}
