/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package progettociclismo.gui;

import java.awt.BorderLayout;
import java.awt.Frame;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Hashtable;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import progettociclismo.GaraBean;
import progettociclismo.db.GaraDAO;

/**
 *
 * @author Teo
 */
class PannelloGara extends JPanel
{

    JTextField nome,data;
    private final CenterPanel c;
    
    public PannelloGara(final GaraBean gara, CenterPanel c)
    {        
        super(new BorderLayout());        
        JPanel p = new JPanel();        
        JPanel bPanel = new JPanel(new GridLayout(0,2,15,15));        
        nome = new JTextField(gara.getSocieta_organizzatrice());
        data = new JTextField(gara.getData_gara());
        bPanel.add(new JLabel("Codice Gara:"));
        bPanel.add(new JLabel(gara.getCodice_gara()));
        bPanel.add(new JLabel("Nome Gara"));
        bPanel.add(new JLabel(gara.getNome_gara()));
        bPanel.add(new JLabel("Societa Organizzatrice:")); 
        bPanel.add(nome);
        bPanel.add(new JLabel("Data Gara:"));       
        bPanel.add(data);        
        p.add(bPanel);        
        this.add(p,BorderLayout.CENTER);
        
        JButton salva = new JButton("Salva");
        salva.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e){  salva(gara);   }
        });
        
            
       JButton cancella = new JButton("Elimina Gara");  
       cancella.addActionListener(new ActionListener() {
           public void actionPerformed(ActionEvent e){  elimina(gara);   }
        });
       bPanel.add( salva );
       bPanel.add( cancella );
        this.c = c;
              
    }
    
    private void salva(GaraBean gara)
    {
        gara.setSocieta_organizzatrice(nome.getText());
        gara.setData_gara(data.getText());
        GaraDAO.update(gara);
    }
    
    private void elimina(GaraBean gara)
    {
        int res = JOptionPane.showConfirmDialog(this,  
                                              "Sei Sicuro di voler Cancellare questa gara?",
                                              "Attenzione",
                                              JOptionPane.OK_CANCEL_OPTION,
                                              JOptionPane.WARNING_MESSAGE
                                              );
        if(res == JOptionPane.OK_OPTION )
        {            
            GaraDAO.delete(gara);
            c.garaDeleted();
        }               
    }  

}
