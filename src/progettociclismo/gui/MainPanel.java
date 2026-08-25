/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package progettociclismo.gui;

import com.itextpdf.text.DocumentException;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.io.File;
import java.sql.SQLException;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.KeyStroke;
import javax.swing.border.LineBorder;
import javax.swing.border.TitledBorder;
import javax.swing.filechooser.FileFilter;
import progettociclismo.GaraBean;
import progettociclismo.MyLogger;
import progettociclismo.PDFCreator;
import progettociclismo.XLSParser.Parser;
import progettociclismo.db.DBManager;
import progettociclismo.db.GaraDAO;

/**
 *
 * @author Teo
 */
public class MainPanel extends JPanel
{
    JMenuBar menuBar;
    JMenu    fileMenu;
    CenterPanel cPanel;
    JFrame parent;
    JTextArea msgConsole;
    JMenu visualizza ;
    public MainPanel( JFrame parent )
    {
        super(new BorderLayout());
        addMenu();
        this.parent = parent;
        cPanel= new CenterPanel(parent);
        this.add(cPanel, BorderLayout.CENTER);
        msgConsole = new JTextArea();
        msgConsole.setRows(4);        
        msgConsole.setEditable(false);
        MyLogger.init(msgConsole);
        MyLogger.log("Avvio completato...");
        JScrollPane msgPane = new JScrollPane(msgConsole);
        msgPane.setBorder(new TitledBorder(new LineBorder(Color.BLACK), "Console"));       
        this.add(msgPane, BorderLayout.SOUTH);
    }

    private void addMenu()
    {
        menuBar  = new JMenuBar();
        fileMenu = new JMenu("File");
        fileMenu.setMnemonic(KeyEvent.VK_F);
        JMenuItem loadFile = new JMenuItem("Nuova gara",KeyEvent.VK_L);
        loadFile.addActionListener( new ActionListener() { public void actionPerformed(ActionEvent e)
                                    { nuovaGara(); }});
        loadFile.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_L,ActionEvent.ALT_MASK));
        
        JMenuItem exit = new JMenuItem("Esci",KeyEvent.VK_E);
        exit.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_E,ActionEvent.ALT_MASK));
        exit.addActionListener(new ActionListener() { public void actionPerformed(ActionEvent e)  { parent.dispose(); }});        
        fileMenu.add(loadFile);
        fileMenu.add(exit);
        menuBar.add(fileMenu);
        aggiungiGare();
        
        visualizza = new JMenu("Visualizza");
        JMenuItem cSquadre = new JMenuItem("Classifica a Squadre", KeyEvent.VK_R);
        cSquadre.setAccelerator( KeyStroke.getKeyStroke(KeyEvent.VK_R, ActionEvent.ALT_MASK) );
        cSquadre.addActionListener( new ActionListener() {
            public void actionPerformed(ActionEvent e) { ClassificaASquadre(); }   } );
        visualizza.add(cSquadre);
        
        JMenuItem cPartenzaSquadre = new JMenuItem("Partenza Per Societa", KeyEvent.VK_E);
        cPartenzaSquadre.setAccelerator( KeyStroke.getKeyStroke(KeyEvent.VK_E, ActionEvent.ALT_MASK) );
        cPartenzaSquadre.addActionListener( new ActionListener() {
            public void actionPerformed(ActionEvent e) { CPartenzaSquadre(); }   } );
        visualizza.add(cPartenzaSquadre);
        
        JMenuItem cPartentiSquadre = new JMenuItem("Classifica per Partenti", KeyEvent.VK_P);
        cPartentiSquadre.setAccelerator( KeyStroke.getKeyStroke(KeyEvent.VK_P, ActionEvent.ALT_MASK) );
        cPartentiSquadre.addActionListener( new ActionListener() {
            public void actionPerformed(ActionEvent e) { CPartentiSquadre(); }   } );
        visualizza.add(cPartentiSquadre);
        
        visualizza.setVisible(false);
        menuBar.add(visualizza);
        
        JMenu about = new JMenu("Info");
        JMenuItem ab = new JMenuItem("About", KeyEvent.VK_A);
        ab.setAccelerator( KeyStroke.getKeyStroke(KeyEvent.VK_A, ActionEvent.ALT_MASK) );
        ab.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e)
            {
                JOptionPane.showMessageDialog(parent, "Realizzato da Matteo Groff ( matteogrf@gmail.com / 3492889390 )\n"
                        + " Versione 1. Agosto 2011 ");
            }
        });
        about.add(ab);
        menuBar.add(about);
        this.add(menuBar, BorderLayout.NORTH);
    }
                
    private void nuovaGara()
    {
        try
        {
            JFileChooser jfc = new JFileChooser();
            jfc.setAcceptAllFileFilterUsed(false);
            jfc.setDialogTitle("Aggiunta di una nuova gara");
            jfc.addChoosableFileFilter(new FileFilter() 
                    {
                        @Override
                        public boolean accept(File f)
                        {
                            if(f.isDirectory()) return true;
                            String extension = f.getName().substring( f.getName().lastIndexOf('.')+1 );
                            if(extension.equalsIgnoreCase("xls")) return true;
                            return false;
                        }
                        @Override
                        public String getDescription()
                        { return "xsl" ;}
                    });
            int res = jfc.showOpenDialog(this);
            if(res==JFileChooser.APPROVE_OPTION)
            {
                MyLogger.log("Caricamento dati in corso...");                
                File file = jfc.getSelectedFile();  
                GaraBean gara = Parser.parseDocument(file);
                if( !GaraDAO.exist(gara) )
                {
                    creaNuovaGara(gara);
                }
                else
                {
                    MyLogger.log("Gara gia esistente, cancellarla prima di ricaricarla");
                }               
                MyLogger.log("Caricamento dati completato...");
                DBManager.getInstance().commit();
            }
        }
        catch (Exception ex)   
        {
            MyLogger.log("Errore nuova gara: "+ex.getMessage());
            ex.printStackTrace();
        }   
    }

    private void creaNuovaGara(GaraBean gara)
    {
        try
        {
            GaraDAO.aggiungiGara(gara);
            fileMenu.remove(selezionaGara);
            aggiungiGare();
            loadGara(gara.getNome_gara());
        } 
        catch (SQLException ex)
        {
            System.out.println(ex.getMessage());
            MyLogger.log("Errore crea nuova gara: "+ex.getMessage());
        }
    }

    JMenuItem selezionaGara;
    public void aggiungiGare()
    {                 
        if(selezionaGara != null )fileMenu.remove(selezionaGara);
        selezionaGara = new JMenu("Carica Gara"); 
        for( final String s : GaraDAO.getGare() )
        {            
            JMenuItem jm = new JMenuItem(s);
            jm.addActionListener( new ActionListener()
            {
                public void actionPerformed(ActionEvent e)
                { loadGara(s); };
            } );
            selezionaGara.add(jm);
        }
        fileMenu.add(selezionaGara);
    }

    private void loadGara(String name)
    {
        MyLogger.log("Caricamento di: "+name);
        cPanel.refresh(name);
        visualizza.setVisible(true);
    }
    
    private void ClassificaASquadre()
    {
        try
        {
            PDFCreator pdf = new PDFCreator(new File("ClassificaASquadre.pdf"));
            pdf.creaClassificaASquadre(cPanel.gara);
            pdf.finish();
        }
        catch (DocumentException ex)
        {
            MyLogger.log("Errore Classifica a Squadre: "+ex.getMessage());
        }
    }
    
    private void CPartenzaSquadre()
    {
        new CPartenzaSquadreDialog(this);
    }
    
     private void CPartentiSquadre()
    {
         try
        {
            PDFCreator pdf = new PDFCreator(new File("ClassificaPerPartenti.pdf"));
            pdf.creaClassificaPartenti(cPanel.gara);
            pdf.finish();
        }
        catch (DocumentException ex)
        {
            MyLogger.log("Errore Classifica per Partenti: "+ex.getMessage());
        }
    }
}
