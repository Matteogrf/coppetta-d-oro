/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package progettociclismo.db;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import progettociclismo.CiclistaBean;
import progettociclismo.MyLogger;

/**
 *
 * @author Teo
 */
public class CiclistaDAO 
{
    public static void insert( CiclistaBean bean ) throws SQLException
    {
        if(checkYetInserted(bean)) return;
        Connection con = DBManager.getInstance().getCon();
        PreparedStatement ps = con.prepareStatement( new TCiclisti().codice_pr );
        ps.setString(1, bean.getCodice_fci());
        ps.setString(2, bean.getNome());
        ps.setString(3, bean.getCognome());       
        ps.setString(4, bean.getCodice_uci());
        ps.setString(5, bean.getCodice_fiscale());
        ps.setString(6, bean.getSesso());
        ps.setString(7, bean.getData_nascita());  
        ps.executeUpdate();        
        ps.close();       
    }
    
    public static void update( CiclistaBean bean ) throws SQLException
    {
        Connection con = DBManager.getInstance().getCon();
        PreparedStatement ps = con.prepareStatement(new TCiclisti().codice_update);
        ps.setString(1 , bean.getNome());
        ps.setString(2 , bean.getCognome());       
        ps.setString(3 , bean.getCodice_uci());
        ps.setString(4 , bean.getCodice_fiscale());
        ps.setString(5 , bean.getSesso());
        ps.setString(6 , bean.getData_nascita()); 
        ps.setString(7 , bean.getCodice_fci());
        ps.executeUpdate();
        ps.close();
        
    }
    
     private static boolean checkYetInserted(CiclistaBean bean) throws SQLException
    {
        Connection con = DBManager.getInstance().getCon();
        Statement st = con.createStatement();
        PreparedStatement ps = con.prepareStatement(
                "SELECT * FROM "+ new TCiclisti().nome+ 
                " WHERE "+TCiclisti.CODICE_FCI+" = ?;");
        ps.setString(1, bean.getCodice_fci());
        ResultSet rs = ps.executeQuery();
        boolean res = rs.next();
        rs.close();
        ps.close();
        return res;
    }
     
    public static List<CiclistaBean> getAll() throws SQLException 
    {        
        List<CiclistaBean> res= new ArrayList<CiclistaBean>();
        Connection con = DBManager.getInstance().getCon();
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM "+new TCiclisti().nome+";");
        
        while(rs.next())
            res.add( getCiclista(rs) );
        st.close();
        rs.close();
        return res;
    }

    public static CiclistaBean getCiclista(ResultSet rs) throws SQLException
    {
        CiclistaBean cb= new CiclistaBean();          
        
        cb.setCodice_fci(       rs.getString( TCiclisti.CODICE_FCI ));
        cb.setCodice_fiscale(   rs.getString( TCiclisti.CODICE_FISCALE ));
        cb.setCodice_uci(       rs.getString( TCiclisti.CODICE_UCI ));
        cb.setCognome(          rs.getString( TCiclisti.COGNOME ));
        cb.setData_nascita(     rs.getString( TCiclisti.DATA_NASCITA ));
        cb.setNome(             rs.getString( TCiclisti.NOME ));       
        cb.setSesso(            rs.getString( TCiclisti.SESSO ));       
        return cb;
    }

    public static CiclistaBean getCiclista(String codice_fci)
    {
        if(codice_fci == null) return null;
        try
        {
            Connection con = DBManager.getInstance().getCon();            
            PreparedStatement ps = con.prepareStatement(
                    "SELECT * FROM "+ new TCiclisti().nome+ 
                    " WHERE "+TCiclisti.CODICE_FCI+" = ?;");
            ps.setString(1, codice_fci);
            ResultSet rs = ps.executeQuery();
            if(!rs.next()) return null;
            return getCiclista(rs);
        }
        catch(Exception ex){
            MyLogger.log("Errore Caricamento ciclista: "+ex.getMessage());
            return null;
        }
        
        
    }

    public static void insertOrUpdate(CiclistaBean ciclista)
    {
        try
        {
            if(checkYetInserted(ciclista))
                 update(ciclista);
            else insert(ciclista);
        }
        catch (SQLException ex)
        {
            MyLogger.log("Insert Or Update: "+ex.getMessage());
        }
    }
}
