/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package progettociclismo.gui;

import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;
import progettociclismo.AtletaInGara;
import progettociclismo.CiclistaBean;
import progettociclismo.SquadraBean;
import progettociclismo.db.AtletaInGaraDAO;

/**
 *
 * @author Teo
 */
final class IscrittiTableModel extends AbstractTableModel
{
    private final PannelloIscritti p;
    private final int numero_colonne = 7;
    String  columnName[]    = { "Nome", "Cognome", "Categoria", "Codice UCI", "Codice FCI", "Societa", "Partecipa" };
    Class   columnClasses[] = { String.class, String.class, String.class, String.class, String.class, String.class, Boolean.class };
    List<AtletaInGara> partecipanti;
    List<AtletaInGara> partecipantiFiltrati;
    String lastFilter;
    
    IscrittiTableModel(PannelloIscritti p)
    {
        this.p = p;
        partecipanti = p.c.gara.getPartecipanti();       
        partecipantiFiltrati = new ArrayList<AtletaInGara>(partecipanti.size()+( partecipanti.size() / 3 ));
        for( AtletaInGara a : partecipanti )
            partecipantiFiltrati.add(a);
    }

    public int getRowCount()
    {
        return partecipantiFiltrati.size();
    }

    public int getColumnCount()
    {
        return numero_colonne;
    }

    @Override
    public String getColumnName(int column)
    {
        return columnName[column];
    }

    @Override
    public boolean isCellEditable(int rowIndex, int columnIndex)
    {
        if(columnIndex == 6) return true;
        return false;
    }

    @Override
    public void setValueAt(Object aValue, int rowIndex, int columnIndex)
    {
        // Modifica di partecipa
        if(columnIndex == 6)
        {
            boolean val = (Boolean)aValue;
            AtletaInGara atleta = partecipantiFiltrati.get(rowIndex);
            atleta.setRiserva( (val)?0:1 );
            AtletaInGaraDAO.update(atleta);
            
            p.c.pannelloBeP.paint();
        }
    }   
    

    @Override
    public Class<?> getColumnClass(int columnIndex)
    {
        return columnClasses[columnIndex];
    } 

    public Object getValueAt(int rowIndex, int columnIndex)
    {
        CiclistaBean ciclista = partecipantiFiltrati.get(rowIndex).getCiclista();
        switch(columnIndex)
        {
            case 0 : return ciclista.getNome();    
            case 1 : return ciclista.getCognome(); 
            case 2 : return partecipantiFiltrati.get(rowIndex).getCategoria();
            case 3 : return ciclista.getCodice_uci();
            case 4 : return ciclista.getCodice_fci();
            case 5 :{ 
                        SquadraBean squadra = partecipantiFiltrati.get(rowIndex).getSquadra();
                        if( squadra == null ) return "SQUADRA SCONOSCIUTA";
                        else return squadra.getNome();
                    }
            case 6 : return (partecipantiFiltrati.get(rowIndex).getRiserva()==0);    
            default: return null;
        }
    }

    void filtraFullText(String text)
    {
        if(text == null )   return;
        if(text.equals("")) 
        {
            for( AtletaInGara a : partecipanti )
                partecipantiFiltrati.add(a);
        }
        partecipantiFiltrati = new ArrayList<AtletaInGara>();
        for(AtletaInGara a : partecipanti)
            if( match(a,text) ) partecipantiFiltrati.add(a);
        fireTableDataChanged();
        lastFilter = text;
    }

    private boolean match(AtletaInGara a, String pattern)
    {
        if(match(a.getCategoria(), pattern) )                   return true;
        CiclistaBean ciclistaBean = a.getCiclista();
        if(match( ciclistaBean.getNome(), pattern ))            return true;
        if(match( ciclistaBean.getCognome(), pattern ))         return true;
        if(match( ciclistaBean.getCodice_fci(), pattern ))      return true;
        if(match( ciclistaBean.getCodice_uci(), pattern ))      return true;
        
        
        if(a.getSquadra() == null)                              return false;
        if(match( a.getSquadra().getNome(), pattern ))          return true;        
        return false;
    }

    private boolean match(String categoria, String pattern)
    {
        String a = categoria.toLowerCase();
        String b = pattern.toLowerCase();
        return a.contains(b);
    }
    
    

    void deleteUser(int row)
    {
        AtletaInGara a = partecipantiFiltrati.remove(row);
        AtletaInGaraDAO.remove(a);
        partecipanti.remove(a);
        fireTableDataChanged();
        p.c.pannelloBeP.paint();
    }

    void aggiungiCorridore(AtletaInGara a)
    {
        partecipanti.add(a);
        filtraFullText(lastFilter);
        p.c.pannelloBeP.paint();
    }
    
    

}
