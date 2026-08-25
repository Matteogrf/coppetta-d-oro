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
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import progettociclismo.AtletaInGara;
import progettociclismo.GaraBean;
import progettociclismo.MyLogger;
import progettociclismo.PartentiSquadra;
import progettociclismo.PunteggiSquadra;

/**
 *
 * @author Teo
 */
public class GaraDAO
{
        public static boolean exist( GaraBean gara ) throws SQLException
    {
        Connection con = DBManager.getInstance().getCon();        
        PreparedStatement ps = con.prepareStatement(
                "SELECT * FROM " + new TGara().nome + 
                " WHERE " + TGara.COD_GARA + " = ? "
               +" AND " + TGara.NOME       + " = ? ;");
        ps.setString(1, gara.getCodice_gara());
        ps.setString(2, gara.getNome_gara());
        ResultSet rs = ps.executeQuery();
        return rs.next();
    }

    public static void aggiungiGara(GaraBean gara) throws SQLException
        {
       
        if(exist(gara)) return;
       
        Connection con = DBManager.getInstance().getCon();
        con.setAutoCommit(false);

        PreparedStatement ps = con.prepareStatement(new TGara().codice_pr);
       
        ps.setString(1, gara.getCodice_gara());        
        ps.setString(2, gara.getNome_gara());
        ps.setString(3, gara.getSocieta_organizzatrice());
        ps.setString(4, gara.getData_gara());       
        ps.executeUpdate();
        ps.close();
        
        SquadraDAO.resetLastAddedId();        
        for( AtletaInGara aig : gara.getPartecipanti() )
            AtletaInGaraDAO.inserisci(aig);

        con.commit();
        DBManager.getInstance().commit();        
        SquadraDAO.resetLastAddedId();
    }

    public static List<String> getGare()
    {
        List<String> res = new ArrayList<String>();
        try
        {
            Connection con = DBManager.getInstance().getCon();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(" SELECT * FROM "+new TGara().nome+";");

            while(rs.next())
            {
                MyLogger.log("trovata "+rs.getString( TGara.NOME ));
                res.add(rs.getString( TGara.NOME ));
            }    
        }
        catch(Exception ex){MyLogger.log("Errore get gare: "+ex.getMessage());};
        return res;
    }

    public static GaraBean loadFromName(String name)
    {
        try
        {
            GaraBean g = new GaraBean();
            Connection con = DBManager.getInstance().getCon();            
            PreparedStatement ps = con.prepareStatement(
                    " SELECT * FROM "+new TGara().nome
                   +" WHERE "+ TGara.NOME+" = ?;");
            ps.setString(1, name);
            ResultSet rs = ps.executeQuery();
            if(!rs.next()) return null;
            g.setCodice_gara( rs.getString( TGara.COD_GARA ) );
            g.setData_gara( rs.getString( TGara.DATA ) );
            g.setSocieta_organizzatrice( rs.getString(TGara.SOCIETA) );
            g.setNome_gara(rs.getString( TGara.NOME));             
            g.setPartecipanti( AtletaInGaraDAO.getPartecipanti(g) );
            return g;
        }
        catch(Exception ex)
        {
            MyLogger.log("Errore loading gara: "+name+" -> "+ex.getMessage());
            return null;
        }
    }
    
     public static void update(GaraBean gara)
    {
        try
        {
            Connection con = DBManager.getInstance().getCon(); 
            PreparedStatement ps = con.prepareStatement(new TGara().codice_update);
            ps.setString(1, gara.getSocieta_organizzatrice());
            ps.setString(2, gara.getData_gara());
            ps.setString(3, gara.getCodice_gara());
            ps.executeUpdate();
            DBManager.getInstance().commit();                    
        }
        catch(Exception ex)
        {
            MyLogger.log("Errore updating gara: -> "+ex.getMessage());          
        }
    }

    public static void delete(GaraBean gara)
    {
       AtletaInGaraDAO.removeAll(gara.getCodice_gara());
       try
        {  
            Connection con = DBManager.getInstance().getCon();
            PreparedStatement ps = con.prepareStatement(""
                       +" DELETE FROM "+new TGara().nome
                       +" WHERE " + TGara.COD_GARA  + " = ?");
            ps.setString(1, gara.getCodice_gara());            
            ps.executeUpdate();
            DBManager.getInstance().commit();
        }
        catch(Exception ex)
        {
              MyLogger.log("DELETE GARA "+ex.getMessage());              
        }
        
    }

    public static List<PunteggiSquadra> getClassificaASquadre(GaraBean gara)
    {
        Map<String,Integer> l = new HashMap<String, Integer>();
        List<String> categorie = AtletaInGaraDAO.getCategorie(gara);
        List<AtletaInGara> partecipanti = gara.getPartecipanti();
        List<Integer> batterie;
        for(String categoria : categorie)
        {
            batterie = getBatterie(categoria, partecipanti);
            for(int batteria : batterie)            
                classificaSquadre(l, partecipanti, categoria, batteria);            
        }              
        return creaClassifica(l);
    }

    private static List<Integer> getBatterie(String categoria, List<AtletaInGara> partecipanti)
    {
        List<Integer> l = new ArrayList<Integer>();
       for( AtletaInGara a : partecipanti )
        {
            if( a.getCategoria().equals(categoria) )
            {
                int batteria  = a.getBatteria();
                if(! l.contains(batteria))
                    l.add(batteria);
            }
        }
       return l;
    }

    private static void classificaSquadre(Map<String, Integer> l, List<AtletaInGara> partecipanti, String categoria, int batteria)
    {
        List<AtletaInGara> membriBatteriaOrdinati = getMembriOrdinati(partecipanti, categoria, batteria);
        int positionBonus = 5;
        int nPartecipanti = membriBatteriaOrdinati.size();
        
        if(nPartecipanti > 15 ) positionBonus = 7;
        if(nPartecipanti > 30 ) positionBonus = 10;
        
        String cd;
        Integer punteggio;
        for(AtletaInGara a : membriBatteriaOrdinati)
        {
          
          cd = a.getSocieta();      
          if( ( punteggio = l.get(cd) ) == null) punteggio = 0;
          if(a.getPosizione() != 0)
          { 
            punteggio = punteggio + positionBonus;
            punteggio = punteggio + 1;
            if(positionBonus > 0) positionBonus--;
          }            
          else
          {
              punteggio = punteggio + 1;
          }
          l.put(cd, punteggio);         
        }
    }

   
    private static List<PunteggiSquadra> creaClassifica(Map<String, Integer> m)
    {
        List<PunteggiSquadra> l = new ArrayList<PunteggiSquadra>();
        for( Entry<String, Integer> e : m.entrySet() )       
            l.add(new PunteggiSquadra( e.getValue(), SquadraDAO.getSquadra(e.getKey()) ));
       
        Collections.sort(l);
        return l;
    }

    private static List<AtletaInGara> getMembriOrdinati(List<AtletaInGara> partecipanti, String categoria, int batteria)
    {
        List<AtletaInGara> l = new ArrayList<AtletaInGara>();
        for(AtletaInGara a : partecipanti)
        {
            if( a.getCategoria().equals(categoria) && ( a.getBatteria() == batteria ) && ( a.getRiserva() == 0 ) )
                l.add(a);
        }
        Collections.sort(l);
        return l;
    }

    public static List<PartentiSquadra> getClassificaPerPartenti(GaraBean gara)
    {
        Map<String, PartentiSquadra> map = new HashMap<String, PartentiSquadra>();
        String soc;
        PartentiSquadra s;
        for(AtletaInGara a : gara.getPartecipanti())
        {
            if(a.getRiserva() == 1) continue;
            soc = a.getSocieta();
            s = map.get(soc);
            if(s == null)
               s = new PartentiSquadra( SquadraDAO.getSquadra(soc));
            
            if(a.getCiclista().getSesso().equalsIgnoreCase("M"))
                 s.incM();
            else s.incF();
            
            map.put(soc, s);
        }   
                List<PartentiSquadra> l = new ArrayList<PartentiSquadra>();
        for( Entry<String, PartentiSquadra> e : map.entrySet() )
            l.add(e.getValue());
        
        Collections.sort(l);
        return l;
    }
    

}
