/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package progettociclismo.gui;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

/**
 *
 * @author Teo
 */
class OrdineArrivoBatteria extends JDialog implements ActionListener
{

    private final PannelloBatterie pannello;
    private JPanel p;
    private IntegerField pos;
    private IntegerField nPett;
    JButton inserisci;

    public OrdineArrivoBatteria(PannelloBatterie pannello)
    {
        super(pannello.c.parent, true);       
        this.pannello = pannello;
        addContentPanel();
        this.setPreferredSize(new Dimension(400,150));
        this.pack();
        this.setLocationRelativeTo(pannello);
    }

    public void actionPerformed(ActionEvent e)
    {
        this.setVisible(true);
        pos.setText("1");       
        this.setTitle("Ordine Arrivo per la categoria "+(String)pannello.categorie.getSelectedItem()+
                     " Batteria "+(Integer)pannello.batterie.getSelectedItem());
        nPett.requestFocus();        
    }

    private void addContentPanel()
    {
        p = new JPanel(new BorderLayout());
        this.setContentPane(p);
        JPanel n = new JPanel();
        n.add(new JLabel("Inserisci il numero pettorale in ordine di arrivo"));
        p.add(n,BorderLayout.NORTH);
        
        JPanel c = new JPanel();        
        c.add(new JLabel("Pettorale"));
        nPett = new IntegerField(5);
        nPett.addKeyListener( new myKeyListener(this) );
        c.add(nPett);
        c.add(new JLabel("Posizione"));
        pos = new IntegerField(4);
        pos.setText("1");
        pos.addKeyListener(new myKeyListener(this));
        c.add(pos);
        p.add(c,BorderLayout.CENTER);
        
        JPanel s = new JPanel();
        inserisci = new JButton("Inserisci");
        inserisci.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) { add(); }  });
        
        JButton fine = new JButton("Fine");
        fine.addActionListener(new ActionListener() 
                {   public void actionPerformed(ActionEvent e)  { setVisible(false) ;}});
        s.add(inserisci);
        s.add(fine);
        p.add(s,BorderLayout.SOUTH);
    }
    
    void add()
    {
        String posi = pos.getText();
        if(posi.equals("")) return;
        int p = Integer.parseInt(posi);
        String pett = nPett.getText();
        if(pett.equals("")) return;
        int pettorale = Integer.parseInt(pett);
        boolean setted = ((BatteriaTableModel)pannello.table.getModel()).setPosizione(pettorale,p);
        if(setted)
        {
            pos.setText(String.valueOf(p+1));
        }    
        else
        {
            JOptionPane.showMessageDialog(this.p, "Il pettorale: "+pett+" non è presente in questa batteria", 
                                                  "Attenzion3", JOptionPane.WARNING_MESSAGE);
        }
        nPett.requestFocus();
        nPett.setSelectionStart(0);
        nPett.setSelectionEnd(nPett.getText().length());
    }
    
    
    private static class myKeyListener implements KeyListener
    {
        private final OrdineArrivoBatteria p;

        private myKeyListener(OrdineArrivoBatteria p)
        {
            this.p = p;            
        }
        public void keyTyped(KeyEvent e)
        {}

        public void keyPressed(KeyEvent e)
        {
            if(e.getKeyCode() == KeyEvent.VK_ENTER )
             p.inserisci.doClick();
        }

        public void keyReleased(KeyEvent e)
        { }
    }

}
