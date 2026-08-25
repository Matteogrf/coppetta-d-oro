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
import progettociclismo.db.AtletaInGaraDAO;

/**
 *
 * @author Teo
 */
public final class BatteriaTableModel extends AbstractTableModel
{
    private final PannelloBatterie p;
    private final int numero_colonne = 8;
    List<AtletaInGara> partecipanti;
    List<AtletaInGara> partecipantiFiltrati;
    
    String  columnName[]    = { "Pettorale", "Batteria","Nome","Cognome", "Categoria", "Societa", "Codice FCI", "Posizione Arrivo" };
    Class   columnClasses[] = { Integer.class, Integer.class, String.class, String.class, String.class, String.class, String.class, Integer.class};
    
    public BatteriaTableModel(PannelloBatterie p)
    {
        this.p = p;
        partecipanti = p.c.gara.getPartecipanti();
        partecipantiFiltrati = getCorridori();
    }

    public int getRowCount()
    {
        return partecipantiFiltrati.size();
    }

    public int getColumnCount()
    {
        return numero_colonne;
    }

    public Object getValueAt(int rowIndex, int columnIndex)
    {
        CiclistaBean c = partecipantiFiltrati.get(rowIndex).getCiclista();
        switch(columnIndex)
        {
            case 0  : return partecipantiFiltrati.get(rowIndex).getPettorale();
            case 1  : return partecipantiFiltrati.get(rowIndex).getBatteria();
            case 2  : return c.getNome();
            case 3  : return c.getCognome();
            case 4  : return partecipantiFiltrati.get(rowIndex).getCategoria();   
            case 5  : return partecipantiFiltrati.get(rowIndex).getSquadra().getNome();
            case 6  : return c.getCodice_fci();
            case 7  : return partecipantiFiltrati.get(rowIndex).getPosizione();                
            default : return null;
        }
    }

    @Override
    public Class<?> getColumnClass(int columnIndex)
    {
        return columnClasses[columnIndex];
    }

    @Override
    public String getColumnName(int column)
    {
        return columnName[column];
    }

    @Override
    public boolean isCellEditable(int rowIndex, int columnIndex)
    {
        if(columnIndex == 0) return true;
        if(columnIndex == 1) return true;
        if(columnIndex == 7) return true;
        return false;
    }

    private List<AtletaInGara> getCorridori()
    {
        List<AtletaInGara> l = new ArrayList<AtletaInGara>();
        for(AtletaInGara a : partecipanti)
        {
            if(a.getRiserva() == 0) l.add(a);
        }
        return l;
    }

    @Override
    public void setValueAt(Object aValue, int rowIndex, int columnIndex)
    {
        if(columnIndex == 0)
        {
            partecipantiFiltrati.get(rowIndex).setPettorale((Integer)aValue);
            AtletaInGaraDAO.updatePettorale(partecipantiFiltrati.get(rowIndex));
        }
        if(columnIndex == 1)
        {           
            partecipantiFiltrati.get(rowIndex).setBatteria((Integer)aValue);
            AtletaInGaraDAO.updateBatteria(partecipantiFiltrati.get(rowIndex));
            p.loadCategory( partecipantiFiltrati.get(rowIndex).getCategoria() );
        }
        if(columnIndex == 7)
        {           
            partecipantiFiltrati.get(rowIndex).setPosizione((Integer)aValue);
            AtletaInGaraDAO.fastUpdate(partecipantiFiltrati.get(rowIndex));
        }
        fireTableDataChanged();
    }

    
    
    void doFilter()
    {
        String  categoria = (String)p.categorie.getSelectedItem();
        Integer batteria  = (Integer)p.batterie.getSelectedItem();
       
        if(categoria == null) return;
        if(batteria == null) return;
       
        List<AtletaInGara> corridori = getCorridori();
        partecipantiFiltrati = new ArrayList<AtletaInGara>();
        for( AtletaInGara a : corridori )
        {
            if( (a.getCategoria().equals(categoria))&&(batteria.intValue() == a.getBatteria()) )
            {
                partecipantiFiltrati.add(a);                
            }               
        }    
        fireTableDataChanged();
    }

    boolean setPosizione(int pettorale, int p)
    {
        for( AtletaInGara a : partecipantiFiltrati )
        {
            if(a.getPettorale() == pettorale)
            {
                a.setPosizione(p);
                AtletaInGaraDAO.update(a);
                fireTableDataChanged();
                return true;
            } 
        }
        return false;
    }

}
