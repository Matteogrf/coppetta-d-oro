/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package progettociclismo.gui;

import com.itextpdf.text.DocumentException;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.sql.SQLException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.ListSelectionModel;
import javax.swing.border.EmptyBorder;
import progettociclismo.AtletaInGara;
import progettociclismo.MyLogger;
import progettociclismo.PDFCreator;
import progettociclismo.db.AtletaInGaraDAO;
import progettociclismo.db.DBManager;

/**
 *
 * @author Teo
 */
class PannelloBatterie extends JPanel {

    final CenterPanel c;
    JTable table;
    JComboBox categorie;
    JComboBox batterie;
    JButton creaBatterie;
    JButton cancellaBatterie;
    JButton assegnaPettorali;
    JButton ordineArrivo;
    JPanel cPanel;

    public PannelloBatterie(CenterPanel c)
    {
        super(new BorderLayout());
        this.c = c;        
        paint();
    }

    public void paint()
    {
        removeAll();        
        buildTable();
        buildSelector();
        addButton();
    }

    private void buildTable()
    {
        table = new JTable( new BatteriaTableModel(this));
        table.setAutoCreateRowSorter(true);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);        
        JScrollPane pane = new JScrollPane(table);
        cPanel = new JPanel(new BorderLayout());
        cPanel.add(pane, BorderLayout.CENTER);
        this.add(cPanel, BorderLayout.CENTER);
    }

    private void buildSelector()
    {       
        List<String> cat = AtletaInGaraDAO.getCategorie(c.gara);
        categorie = new JComboBox(cat.toArray());
        categorie.addActionListener(new ActionListener() { public void actionPerformed(ActionEvent e) {  loadCategory((String)categorie.getSelectedItem());} });
                       
        JPanel up = new JPanel();
        batterie = new JComboBox();
        batterie.addActionListener(new ActionListener() { public void actionPerformed(ActionEvent e) {  ((BatteriaTableModel)table.getModel()).doFilter();} });
        up.add(new JLabel("Categorie"));
        up.add(categorie);
        up.add(new JLabel("Batteria"));        
        up.add(batterie);
        loadCategory(cat.get(0));
        cPanel.add(up, BorderLayout.NORTH);
    }
     
    public void loadCategory(String name)
    {
        batterie.removeAllItems();
        List<Integer> bat = AtletaInGaraDAO.getBatterie(c.gara, name);
        for(Integer i : bat) batterie.addItem(i);        
        ((BatteriaTableModel)table.getModel()).doFilter();
    }

    private void addButton()
    {
        creaBatterie = new JButton("Crea Batterie");
        creaBatterie.addActionListener(new ActionListener() { 
            public void actionPerformed(ActionEvent e)  { addBatterie(); }});
        cancellaBatterie = new JButton("Cancella batterie");
        cancellaBatterie.addActionListener(new CancellaBatteria(this));
        assegnaPettorali = new JButton("Assegna Pettorali");
        assegnaPettorali.addActionListener(new AssegnaPettorali(this));
        ordineArrivo = new JButton("Inscerisci ordine arrivo");
        ordineArrivo.addActionListener(new OrdineArrivoBatteria(this));
        
        JButton stordineArrivo = new JButton("Stampa Ordine Arrivo");
        stordineArrivo.addActionListener( new ActionListener() {
            public void actionPerformed(ActionEvent e) { stampaOrdineArrivo(); }} );
        
        JButton partenza     = new JButton("Stampa partenza");
        partenza.addActionListener( new ActionListener() {
            public void actionPerformed(ActionEvent e) { stampaOrdinePartenza(); }} );
        
        JPanel bPanel = new JPanel(new GridLayout(0,1,5,20));
        
        bPanel.setBorder(new EmptyBorder(50, 20, 20, 20));
        bPanel.add(ordineArrivo);
        bPanel.add(assegnaPettorali);
        bPanel.add(creaBatterie);
        bPanel.add(cancellaBatterie);
        bPanel.add(stordineArrivo);
        bPanel.add(partenza);
        JPanel p = new JPanel();
        p.add(bPanel);
        this.add(p, BorderLayout.EAST);

    }
    
    private void addBatterie()
    {
        new addBatterieDialog(this);
    }

    void dividiBatterie(int n)
    {
        try
        {
            MyLogger.log("Creazione batteria in corso");
            String categoria = (String) categorie.getSelectedItem();
            List<AtletaInGara> partecipanti = c.gara.getPartecipanti();
            int batteria = 1;
            DBManager.getInstance().getCon().setAutoCommit(false);
            for (AtletaInGara a : partecipanti) {
                if (a.getCategoria().equals(categoria)) {
                    a.setBatteria(batteria);
                    AtletaInGaraDAO.updateBatteria(a);
                    batteria = (batteria % n) + 1;
                }
            }
            DBManager.getInstance().getCon().commit();
            loadCategory(categoria);
        }
        catch (SQLException ex)
        {
            MyLogger.log("Errore nell'aggiornamento delle batteria: "+ex.getMessage());
        }
    }
    
    
    private static class CancellaBatteria implements ActionListener
    {
        private final PannelloBatterie pannello;
        public CancellaBatteria(PannelloBatterie pannello)
        {
            this.pannello = pannello;
        }

        public void actionPerformed(ActionEvent e)
        {
            try 
            {
                int action = JOptionPane.showConfirmDialog(pannello, "Sei sicuro di voler resettare le batterie?", "Conferma", JOptionPane.OK_CANCEL_OPTION);
                if (action == JOptionPane.CANCEL_OPTION) {
                    return;
                }
                String categoria = (String) pannello.categorie.getSelectedItem();
                List<AtletaInGara> partecipanti = pannello.c.gara.getPartecipanti();
                DBManager.getInstance().getCon().setAutoCommit(false);
                for (AtletaInGara a : partecipanti) {
                    if (a.getCategoria().equals(categoria)) {
                        a.setBatteria(1);
                        AtletaInGaraDAO.updateBatteria(a);
                    }
                }
                DBManager.getInstance().getCon().commit();               
                pannello.loadCategory(categoria);
            }
            catch (SQLException ex)
            {
                 MyLogger.log("Errore nell'aggiornamento delle batteria: "+ex.getMessage());
            }
        }
    }
    
    public static class AssegnaPettorali implements ActionListener
    {
        public int inizio;        
        private final PannelloBatterie pannello;
        public AssegnaPettorali(PannelloBatterie pannello)
        {
            this.pannello = pannello;
        }

        public void actionPerformed(ActionEvent e)
        {
            try
            {
                String n = (String) JOptionPane.showInputDialog(pannello,
                                        "Numero iniziale di assegnazione pettorali", 
                                        "Assegnazione Pettorali", 
                                        JOptionPane.QUESTION_MESSAGE, 
                                        null, null, 1);
                try
                {
                    inizio = Integer.parseInt(n);
                } 
                catch (NumberFormatException ex)
                {
                    return;
                }
                String categoria = (String) pannello.categorie.getSelectedItem();
                int batteria = (Integer) pannello.batterie.getSelectedItem();
                List<AtletaInGara> partecipanti = pannello.c.gara.getPartecipanti();
                DBManager.getInstance().getCon().setAutoCommit(false);
                for (AtletaInGara a : partecipanti) {
                    if ((a.getCategoria().equals(categoria)) && (a.getBatteria() == batteria)) {
                        a.setPettorale(inizio);
                        AtletaInGaraDAO.updatePettorale(a);
                        inizio++;
                    }
                }
                DBManager.getInstance().getCon().commit();
                DBManager.getInstance().commit();
                pannello.loadCategory(categoria);
            }
            catch (SQLException ex)
            {
               MyLogger.log("Errore nell'aggiornamento dei pettorali: "+ex.getMessage()); 
            }
        }
    }

    private void stampaOrdineArrivo()
    {
        try
        {
            List<AtletaInGara> l = ((BatteriaTableModel)table.getModel()).partecipantiFiltrati;
            PDFCreator pdf = new PDFCreator(new File("OrdineArrivoCategoria"+(String)categorie.getSelectedItem()
                    +"_"+String.valueOf((Integer)batterie.getSelectedItem()+".pdf")));
            pdf.creaClassifica(l, c.gara);
            pdf.finish();
        }
        catch (DocumentException ex)
        {
            MyLogger.log(ex.getMessage());
        }
    }
    
    private void stampaOrdinePartenza()
    {
        try
        {
            List<AtletaInGara> l = ((BatteriaTableModel)table.getModel()).partecipantiFiltrati;
            PDFCreator pdf = new PDFCreator(new File("PartenzaCategoria"+(String)categorie.getSelectedItem()
                    +"_"+String.valueOf((Integer)batterie.getSelectedItem()+".pdf")));
            pdf.creaOrdinePartenza(l, c.gara);
            pdf.finish();
        }
        catch (DocumentException ex)
        {
            MyLogger.log(ex.getMessage());
        }
    }
}
