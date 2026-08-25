
package progettociclismo.gui;

import java.awt.BorderLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import progettociclismo.AtletaInGara;
import progettociclismo.MyLogger;
import progettociclismo.PDFCreator;

/**
 *
 * @author Teo
 */
class CPartenzaSquadreDialog extends JDialog
{
    private MainPanel panel;
    private JComboBox squadre;
    
    public CPartenzaSquadreDialog(MainPanel panel)
    {
        super(panel.parent, "Partenza Squadra",true);
        this.panel = panel;
        JPanel p = new JPanel(new BorderLayout());
        JPanel cP = new JPanel();
        cP.add(new JLabel("Scegli la Societa: "));
        squadre = new JComboBox(getSquadre(panel));
        cP.add(squadre);
        p.add(cP, BorderLayout.CENTER);
        JButton ok = new JButton("OK");
        ok.addActionListener(new ActionListener() { public void actionPerformed(ActionEvent e)
            {   creaListaPartentiPerSquadra();  }});
        JPanel jp = new JPanel();
        jp.add(ok);
        p.add(jp, BorderLayout.SOUTH);
        this.setContentPane(p);
        this.setLocationRelativeTo(panel.cPanel);
        this.pack();
        this.setVisible(true);
        
    }

    private static Object[] getSquadre(MainPanel panel)
    {
        Set<String> s = new HashSet<String>();
        List<AtletaInGara> p = panel.cPanel.gara.getPartecipanti();
        for(AtletaInGara a : p)
            s.add( a.getSquadra().getNome() );
        Object[] a = s.toArray();
        Arrays.sort(a);
        return a;
    }
    
    private void creaListaPartentiPerSquadra()
    {
        try
        {            
            String squadra = (String)squadre.getSelectedItem();
            PDFCreator c = new PDFCreator(new File("ListaPartenti_"+squadra.replaceAll(" ", "_") +".pdf"));
            c.creaOrdinePartenzaSquadra(squadra, panel.cPanel.gara);                              
            c.finish();
        }
        catch (Exception ex)
        {
            MyLogger.log("Crea Lista Partecipanti: "+ex.getMessage());
        }
    }
}
