/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package progettociclismo;

import java.awt.Dimension;
import javax.swing.JFrame;
import progettociclismo.db.DBManager;
import progettociclismo.gui.MainPanel;

/**
 *
 * @author Groff Matteo
 */
public class ProgettoCiclismo extends JFrame
{

    public ProgettoCiclismo()
    {
        super();
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setVisible(true);  
        this.setContentPane(new MainPanel(this));
        this.setTitle("Gestione Gara");
        this.setPreferredSize(new Dimension(800,600));
        this.pack();
        this.setExtendedState(JFrame.MAXIMIZED_BOTH);
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args)
    {        
        DBManager.getInstance().checkDB();
        new ProgettoCiclismo();           
    }
}
