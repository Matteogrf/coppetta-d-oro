/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package progettociclismo.gui;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;
import progettociclismo.AtletaInGara;
import progettociclismo.CiclistaBean;
import progettociclismo.SquadraBean;
import progettociclismo.db.AtletaInGaraDAO;
import progettociclismo.db.SquadraDAO;

/**
 *
 * @author Teo
 */
class EditDialog extends JDialog
{
    private final CiclistaBean ciclista;
    private final PannelloIscritti p;
    private boolean isNew = false;

    AtletaInGara a; 
    JTextField nome,cognome,codice_uci,data_nascita,codice_fiscale, cod_societa, nome_societa, categoria ;
    JComboBox sesso;
    public EditDialog(CiclistaBean ciclista, PannelloIscritti p)
    {
        super(p.c.parent,"Informazioni Utente",true);
        this.ciclista = ciclista;
        this.p = p;        
        build(); 
        this.pack();
        this.setLocationRelativeTo(p.c.parent);
        this.setVisible(true);        
    }

    private void build()
    {
        this.setVisible(false);
        
        nome    = new JTextField(ciclista.getNome());
        cognome = new JTextField(ciclista.getCognome());
        codice_uci = new JTextField(ciclista.getCodice_uci());
        data_nascita = new JTextField(ciclista.getData_nascita());
        codice_fiscale = new JTextField(ciclista.getCodice_fiscale());
        sesso = new JComboBox( new Object[]{"M","F"} );
        if(ciclista.getSesso() != null )
            sesso.setSelectedItem(ciclista.getSesso());
        
        a = AtletaInGaraDAO.getAtletaInGara( ciclista.getCodice_fci(), p.c.gara );        
        
        if(a == null)
        {            
            a = new AtletaInGara();
            a.setCiclista(ciclista);
            a.setGara(p.c.gara);
            a.setBatteria(1);
            a.setPettorale(0);
            a.setRiserva(0);
            a.setPosizione(0); 
            isNew = true;
        }
        if(a.getSquadra() != null)
        {
             nome_societa = new JTextField(a.getSquadra().getNome());
             cod_societa = new JTextField(a.getSocieta());
        }   
        else 
        {
             nome_societa = new JTextField();
             cod_societa = new JTextField(a.getSocieta());
         }     
        
        categoria = new JTextField();
        if(a.getCategoria() != null) categoria.setText(a.getCategoria());
        
        JPanel p = new JPanel(new BorderLayout());
        JPanel nord = new JPanel();
        nord.add(new JLabel("Informazioni riguardanti il ciclista: "+ciclista.getCodice_fci()));
        p.add(nord, BorderLayout.NORTH);
        
        JPanel c1 = new JPanel();
        JPanel center = new JPanel(new GridLayout(0, 2,5,5));
        center.setBorder(new EmptyBorder(10, 10, 10, 10));
        
        center.add(new JLabel("Nome"));
        center.add(nome);
        center.add(new JLabel("Cognome"));
        center.add(cognome);
        center.add(new JLabel("Codice UCI"));
        center.add(codice_uci);
         center.add(new JLabel("categoria"));
        center.add(categoria);  
        center.add(new JLabel("Data Nascita"));
        center.add(data_nascita);
        center.add(new JLabel("Codice Fiscale"));
        center.add(codice_fiscale);
        center.add(new JLabel("Cod Societa"));
        center.add(cod_societa);
        center.add(new JLabel("Nome Societa"));
        center.add(nome_societa);
        center.add(new JLabel("Sesso"));
        center.add(sesso);                
        
        c1.add(center);
        p.add(c1,BorderLayout.CENTER);
        
        JPanel sud = new JPanel();
        JButton annulla = new JButton("Annulla");
        JButton ok      = new JButton("OK");
        annulla.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) { annulla(); }});
        ok.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) { ok(); }});
        sud.add(ok);
        sud.add(annulla);
        p.add(sud,BorderLayout.SOUTH);
        this.setContentPane(p);
        
    }
    private void ok()
    {
        if(!checkValues()) return;
        ciclista.setNome(nome.getText().toUpperCase());
        ciclista.setCognome(cognome.getText().toUpperCase());
        ciclista.setData_nascita(data_nascita.getText().toUpperCase());
        ciclista.setSesso((String)sesso.getSelectedItem());
        ciclista.setCodice_uci(codice_uci.getText().toUpperCase());
        ciclista.setCodice_fiscale(codice_fiscale.getText().toUpperCase());
        
        
        a.setCategoria(categoria.getText().toUpperCase());
                        
        SquadraBean s = new SquadraBean();
        s.setCodice_societa(cod_societa.getText().toUpperCase());
        s.setNome(nome_societa.getText().toUpperCase());        

        a.setSquadra(s);
        a.setCiclista(ciclista);
        SquadraDAO.resetLastAddedId();
        AtletaInGaraDAO.insertOrUpdate(a);
        
        p.c.refresh(p.c.gara.getNome_gara());
        setVisible(false);       
        
    }
    
    private void annulla()
    {
        ciclista.setCodice_uci(null);
        this.setVisible(false);
    }

    private boolean checkValues()
    {
        List<JTextField> l = new ArrayList<JTextField>();
        l.add(nome);
        l.add(cognome);
        l.add(codice_uci);
        l.add(data_nascita);
        l.add(codice_fiscale);
        l.add(cod_societa);
        l.add(nome_societa);
        l.add(categoria);
        
        for( JTextField j : l )
            if( (j.getText()==null)||(j.getText().length() == 0) )
                return false;
        
        return true;
    }
}
