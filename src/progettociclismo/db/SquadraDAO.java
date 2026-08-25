/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package progettociclismo.db;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import progettociclismo.MyLogger;
import progettociclismo.SquadraBean;

/**
 *
 * @author Teo
 */
public class SquadraDAO 
{
    private static String lastAddedId="";
    public static void insert(SquadraBean bean) throws SQLException
    {
        if( lastAddedId.equals(bean.getCodice_societa()) || checkYetInserted(bean)) return;
        
        Connection con = DBManager.getInstance().getCon();
        PreparedStatement ps = con.prepareStatement( new TSquadre().codice_pr );
        ps.setString(1, bean.getCodice_societa());
        ps.setString(2, bean.getNome());
        ps.executeUpdate();
        ps.close();
        // DBManager.getInstance().commit();
        lastAddedId = bean.getCodice_societa();
    }

    public static void resetLastAddedId()
    {
        lastAddedId="";
    }

    private static boolean checkYetInserted(SquadraBean bean) throws SQLException
    {
        Connection con = DBManager.getInstance().getCon();
        PreparedStatement ps = con.prepareStatement( 
                "SELECT * FROM "+ new TSquadre().nome+ 
               " WHERE "+TSquadre.COD_SOCIETA+" = ?;");
        ps.setString(1, bean.getCodice_societa());
        ResultSet rs = ps.executeQuery();
        return rs.next();
    }

    public static SquadraBean getSquadra(String cod_societa)
    {
        if(cod_societa == null) return null;
        try
        {
            Connection con = DBManager.getInstance().getCon();
            PreparedStatement st = con.prepareStatement("SELECT * FROM "+ new TSquadre().nome+ 
                                                        " WHERE "+TSquadre.COD_SOCIETA+" = ?;");   
            st.setString(1, cod_societa);
            ResultSet rs = st.executeQuery();       
            if(!rs.next()) 
            {
                System.out.println("Squadra "+cod_societa+" non trovata perke?");
                return null;
            }
            return getSquadra(rs);
        }
        catch(Exception ex)
        {            
            MyLogger.log("Errore get Squadra: "+ex.getMessage());
            return null;
        }
    }

    public static SquadraBean getSquadra(ResultSet rs) throws SQLException
    {
        SquadraBean sb = new SquadraBean();
        sb.setNome( rs.getString( TSquadre.NOME ) );
        sb.setCodice_societa(rs.getString(TSquadre.COD_SOCIETA));
        return sb;
    }

    public static void insertOrUpdate(SquadraBean s)
    {
        try
        {
            if(lastAddedId.equals(s.getCodice_societa())) return;
                
            if(checkYetInserted(s))
                update(s);
           else insert(s);
        }
        catch (SQLException ex)
        {
            MyLogger.log("Insert or Update squadra: "+ex.getMessage());
        }
    }
    

    private static void update(SquadraBean s)
    {
        try
        {             
             Connection con = DBManager.getInstance().getCon();
             PreparedStatement ps = con.prepareStatement(new TSquadre().codice_update);            
             ps.setString(1, s.getNome());                         
             ps.setString(2, s.getCodice_societa());
             ps.executeUpdate();             
        }
        catch(Exception ex)
        {
            MyLogger.log("Update Squadra error: "+ex.getMessage());
        }
    }
}
