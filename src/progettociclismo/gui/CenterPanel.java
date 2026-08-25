/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package progettociclismo.gui;

import java.awt.Component;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JTabbedPane;
import progettociclismo.GaraBean;
import progettociclismo.db.GaraDAO;

/**
 *
 * @author Teo
 */
public final class CenterPanel extends JTabbedPane
{
    public JPanel pannelloIscritti;
    public JPanel pannelloClassifiche;
    public PannelloBatterie pannelloBeP;
    public GaraBean gara;
    public final JFrame parent;
    
    public CenterPanel(JFrame parent)
    {
        this.parent = parent;
        
    }
    void refresh(String name)
    {
        this.removeAll();
        gara = GaraDAO.loadFromName(name);
        this.addTab("Elenco Iscritti", createPannelloIscritti());
        this.addTab("Batterie e Classufiche", createBatterieEPettorali());
        this.addTab("Impostazioni Gara",creaImpostazioniGara());
     }

    private Component createPannelloIscritti()
    {
        pannelloIscritti = new PannelloIscritti(this);
        return pannelloIscritti;
    }
    
    private Component createBatterieEPettorali()
    {
       pannelloBeP = new PannelloBatterie(this);
       return pannelloBeP;
    }

    private Component creaImpostazioniGara()
    {
        return new PannelloGara(gara, this);
    }

    void garaDeleted()
    {
        removeAll();
        ((MainPanel)this.getParent()).aggiungiGare();
        ((MainPanel)this.getParent()).visualizza.setVisible(false);
    }
   
}
