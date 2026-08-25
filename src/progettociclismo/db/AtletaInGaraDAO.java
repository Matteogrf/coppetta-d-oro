/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package progettociclismo.db;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import progettociclismo.AtletaInGara;
import progettociclismo.GaraBean;
import progettociclismo.MyLogger;

/**
 *
 * @author Teo
 */
public class AtletaInGaraDAO
{
    public static void inserisci( AtletaInGara atleta ) throws SQLException
    {
        if(exist(atleta)) return;
        Connection con = DBManager.getInstance().getCon();
        PreparedStatement ps = con.prepareStatement(new TAtletaInGara().codice_pr);
        ps.setString(1, atleta.getCe_gara());
        ps.setString(2, atleta.getCe_ciclista());
        ps.setString(3, atleta.getCategoria());
        ps.setInt(4, atleta.getRiserva());
        ps.setInt(5, atleta.getPosizione());
        ps.setInt(6, atleta.getPettorale());
        ps.setInt(7, atleta.getBatteria());
        ps.setString(8, atleta.getSocieta());
        ps.executeUpdate();
        ps.close();
        
       if(atleta.getSquadra()!=null)
            SquadraDAO.insertOrUpdate(atleta.getSquadra());
        
        if(atleta.getCiclista() != null)
            CiclistaDAO.insertOrUpdate(atleta.getCiclista());   
    }

    private static boolean exist(AtletaInGara atleta) throws SQLException
    {
        Connection con = DBManager.getInstance().getCon();
        PreparedStatement ps = con.prepareStatement(                
                " SELECT * FROM " + new TAtletaInGara().nome + 
                " WHERE " + TAtletaInGara.CE_GARA   + " = ?" +
                " AND " + TAtletaInGara.CE_CICLISTA + " = ?;");
        ps.setString(1, atleta.getCe_gara());
        ps.setString(2, atleta.getCe_ciclista());
        ResultSet rs = ps.executeQuery();
        return rs.next();
    }
    
    public static List<AtletaInGara> getPartecipanti( GaraBean gara )
    {
        List<AtletaInGara> atleti = new ArrayList<AtletaInGara>();
        try
        {
            Connection con = DBManager.getInstance().getCon();            
            PreparedStatement ps = con.prepareStatement(
                    " SELECT * FROM " + new TAtletaInGara().nome + 
                    " WHERE " + TAtletaInGara.CE_GARA +" = ? ;");
            ps.setString(1,gara.getCodice_gara());
            ResultSet rs = ps.executeQuery();
            while(rs.next())
            {
                atleti.add( getAtleta(rs,gara) );  
            }    
        }
        catch(Exception ex){ MyLogger.log("Errore caricamento partecipanti: "+ex.getMessage()); }
                 
        return atleti;
    }

    private static AtletaInGara getAtleta(ResultSet rs, GaraBean garaBean) throws SQLException
    {
        AtletaInGara atletaInGara = new AtletaInGara();
        atletaInGara.setCategoria( rs.getString(TAtletaInGara.CATEGORIA) );
        atletaInGara.setCe_ciclista(rs.getString( TAtletaInGara.CE_CICLISTA ));
        atletaInGara.setGara(garaBean);
        atletaInGara.setPettorale(   rs.getInt( TAtletaInGara.PETTORALE ));
        atletaInGara.setPosizione(   rs.getInt( TAtletaInGara.POSIZIONE));
        atletaInGara.setRiserva(     rs.getInt( TAtletaInGara.RISERVA));
        atletaInGara.setBatteria(    rs.getInt( TAtletaInGara.BATTERIA)); 
        atletaInGara.setSocieta(     rs.getString( TAtletaInGara.SOCIETA) );
        return atletaInGara;
    }
     public static void fastUpdate(AtletaInGara atleta)
     {
        try
        {
            Connection con = DBManager.getInstance().getCon();
            PreparedStatement ps = con.prepareStatement(new TAtletaInGara().codice_update);
            ps.setInt(1, atleta.getRiserva());
            ps.setInt(2, atleta.getPosizione());
            ps.setInt(3, atleta.getPettorale());
            ps.setInt(4, atleta.getBatteria());
            ps.setString(5, atleta.getCategoria());
            ps.setString(6, atleta.getSocieta());
            ps.setString(7, atleta.getCe_gara());
            ps.setString(8, atleta.getCe_ciclista());
            int res = ps.executeUpdate();
            ps.close();
        }
        catch(Exception ex)
        {
            MyLogger.log("Errore update atleti in gara: "+ex.getMessage());
        }
    }
    public static void update(AtletaInGara atleta)
    {
        try
        {  
            Connection con = DBManager.getInstance().getCon();            
            PreparedStatement ps = con.prepareStatement(new TAtletaInGara().codice_update);
            ps.setInt(1, atleta.getRiserva());
            ps.setInt(2, atleta.getPosizione());            
            ps.setInt(3, atleta.getPettorale());
            ps.setInt(4, atleta.getBatteria());
            ps.setString(5, atleta.getCategoria());
            ps.setString(6, atleta.getSocieta()); 
            ps.setString(7, atleta.getCe_gara());
            ps.setString(8, atleta.getCe_ciclista());
            int res = ps.executeUpdate();
            ps.close();            
            if(atleta.getCiclista() != null)
                CiclistaDAO.insertOrUpdate(atleta.getCiclista());
            
            if(atleta.getGara() != null)
                SquadraDAO.insertOrUpdate(atleta.getSquadra());
        }
        catch(Exception ex)
        {
            MyLogger.log("Errore update atleti in gara: "+ex.getMessage());            
        }
    }

    public static List<String> getCategorie(GaraBean gara)
    {
        List<String> l = new ArrayList<String>(20);
        try
        {
            Connection con = DBManager.getInstance().getCon();  
            PreparedStatement ps = con.prepareStatement(
                    "SELECT DISTINCT "+TAtletaInGara.CATEGORIA+
                    " FROM "+new TAtletaInGara().nome
                   +" WHERE "+TAtletaInGara.CE_GARA+" = ? ;" );
            ps.setString(1, gara.getCodice_gara());
            ResultSet rs = ps.executeQuery();
            
            while(rs.next())
                l.add( rs.getString( TAtletaInGara.CATEGORIA ) );             
        }
        catch( Exception ex )
        {
            MyLogger.log("Errore selecting categorie: "+ex.getMessage());
        }
        return l;
    }

    public static List<Integer> getBatterie(GaraBean gara, String name)
    {
        List<Integer> l = new ArrayList<Integer>();
        if(name == null ) return l;
        try
        {
            Connection con = DBManager.getInstance().getCon();  
            PreparedStatement ps = con.prepareStatement(
                    "SELECT DISTINCT "+TAtletaInGara.BATTERIA+
                    " FROM "+new TAtletaInGara().nome
                   +" WHERE "+TAtletaInGara.CE_GARA+" = ? "
                   +" AND "+TAtletaInGara.CATEGORIA+" = ? ;" );
            
            ps.setString(1, gara.getCodice_gara());
            ps.setString(2, name);
            ResultSet rs = ps.executeQuery();
            while(rs.next())
            {               
                l.add( rs.getInt(TAtletaInGara.BATTERIA) );             
            }    
        }
        catch( Exception ex )
        {
            MyLogger.log("Errore selecting categorie: "+ex.getMessage());
        }
        return l;
    }

    public static List<AtletaInGara> getPartecipanti(GaraBean gara, String nomeCategoria)
    {
        List<AtletaInGara> atleti = new ArrayList<AtletaInGara>();
        try
        {
            Connection con = DBManager.getInstance().getCon();            
            PreparedStatement ps = con.prepareStatement(
                    " SELECT * FROM " + new TAtletaInGara().nome + 
                    " WHERE " + TAtletaInGara.CE_GARA +" = ? "
                   +" AND "   + TAtletaInGara.CATEGORIA+" = ? "
                   +" ORDER BY "+ TAtletaInGara.PETTORALE +";");
            ps.setString(1,gara.getCodice_gara());
            ps.setString(2, nomeCategoria);
            ResultSet rs = ps.executeQuery();
            while(rs.next())
                atleti.add( getAtleta(rs,gara) );            
        }
        catch(Exception ex){ MyLogger.log("Errore caricamento partecipanti: "+ex.getMessage()); }
                 
        return atleti;
    }

    public static void remove(AtletaInGara atleta)
    {
        try
        {  
            Connection con = DBManager.getInstance().getCon();
            PreparedStatement ps = con.prepareStatement(""
                       +" DELETE FROM "+new TAtletaInGara().nome
                       +" WHERE " + TAtletaInGara.CE_GARA   + " = ?"
                       +" AND " + TAtletaInGara.CE_CICLISTA + " = ?;");
            ps.setString(1, atleta.getCe_gara());
            ps.setString(2, atleta.getCe_ciclista());
            ps.executeUpdate();
            DBManager.getInstance().commit();
        }
        catch(Exception ex)
        {
              MyLogger.log("REMOVE: "+ex.getMessage());              
        }
    }

        public static void removeAll(String gara)
    {
        try
        {  
            Connection con = DBManager.getInstance().getCon();
            PreparedStatement ps = con.prepareStatement(""
                       +" DELETE FROM "+new TAtletaInGara().nome
                       +" WHERE " + TAtletaInGara.CE_GARA   + " = ? ;");
            ps.setString(1, gara);            
            ps.executeUpdate();
            DBManager.getInstance().commit();
        }
        catch(Exception ex)
        {
              MyLogger.log("REMOVE ALL "+ex.getMessage());              
        }
    }
    
    public static void insertOrUpdate(AtletaInGara a)
    {
        try
        {
            if(exist(a)) update(a);
            else inserisci(a);
        }
        catch (SQLException ex)
        {
            MyLogger.log("InsertOrUpdate"+ex.getMessage());
        }
    }

    public static AtletaInGara getAtletaInGara(String codice_uci,  GaraBean gara)
    {
         try
        {
            Connection con = DBManager.getInstance().getCon();            
            PreparedStatement ps = con.prepareStatement(
                    " SELECT * FROM " + new TAtletaInGara().nome + 
                    " WHERE " + TAtletaInGara.CE_GARA +" = ? "
                   +" AND "   + TAtletaInGara.CE_CICLISTA+" = ? ;");
                  
            ps.setString(1,gara.getCodice_gara());
            ps.setString(2, codice_uci);
            ResultSet rs = ps.executeQuery();
            if(!rs.next()) return null;
            else return getAtleta(rs, gara);
            
        }
        catch(Exception ex){ MyLogger.log("Errore caricamento partecipanti: "+ex.getMessage()); return null; }
    }

    public static void updatePettorale(AtletaInGara a)
    {
        try
        {
            Connection con = DBManager.getInstance().getCon();
            PreparedStatement ps = con.prepareStatement( "UPDATE "+ new TAtletaInGara().nome
                                                + " SET "+ TAtletaInGara.PETTORALE + " = ?"
                                                + " WHERE "+ TAtletaInGara.CE_CICLISTA + " = ?"
                                                + " AND " + TAtletaInGara.CE_GARA + " = ?;");
            ps.setInt(1, a.getPettorale());
            ps.setString(2, a.getCe_ciclista());
            ps.setString(3, a.getCe_gara());
            ps.executeUpdate();
            ps.close();
        }
       catch(Exception ex)
        {
           MyLogger.log("Errore assegnazione pettorali: "+ex.getMessage());
       }
    }

    public static void updateBatteria(AtletaInGara a) {
         try
        {
            Connection con = DBManager.getInstance().getCon();
            PreparedStatement ps = con.prepareStatement( "UPDATE "+ new TAtletaInGara().nome
                                                + " SET "+ TAtletaInGara.BATTERIA + " = ?"
                                                + " WHERE "+ TAtletaInGara.CE_CICLISTA + " = ?"
                                                + " AND " + TAtletaInGara.CE_GARA + " = ?;");
            ps.setInt(1, a.getBatteria());
            ps.setString(2, a.getCe_ciclista());
            ps.setString(3, a.getCe_gara());
            ps.executeUpdate();
            ps.close();
        }
       catch(Exception ex)
        {
           MyLogger.log("Errore assegnazione batteria: "+ex.getMessage());
       }
    }
}
