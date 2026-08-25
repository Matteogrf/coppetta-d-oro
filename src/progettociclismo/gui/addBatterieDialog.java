/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package progettociclismo.gui;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import progettociclismo.db.AtletaInGaraDAO;

/**
 *
 * @author Teo
 */
class addBatterieDialog extends JDialog
{

    public final PannelloBatterie panel;
    public IntegerField b_number;

    public addBatterieDialog(PannelloBatterie panel)
    {
        super(panel.c.parent, "Creazione Batterie" , true);
        this.panel = panel;
        
        this.setPreferredSize(new Dimension(400,130));
        JPanel p = new JPanel(new BorderLayout());        
        String nomeCategoria = (String)panel.categorie.getSelectedItem();
        int numeroAtleti = getNumeroAtleti(nomeCategoria);
        JPanel n = new JPanel();
        n.add( new JLabel( "In quante batterie vuoi suddividere la categoria "+nomeCategoria+"? ("+numeroAtleti+" Atleti)" ) );
        p.add(n,BorderLayout.NORTH);
        b_number = new IntegerField();
        b_number.setColumns(10);
        b_number.setText(numeroConsigliato(numeroAtleti));
        JPanel j = new JPanel();
        j.add(b_number);
        p.add(j, BorderLayout.CENTER);
        JButton accetta = new JButton("Dividi");
        JButton annulla = new JButton("Annulla");
        annulla.addActionListener(new annullaAl(this));
        accetta.addActionListener(new dividi(this));
        JPanel jp = new JPanel();
        jp.add(accetta);
        jp.add(annulla);
        p.add(jp,BorderLayout.SOUTH);
        this.setContentPane(p);
        this.pack();
        this.setLocationRelativeTo(panel);
        this.setVisible(true);
        
    }

    private int getNumeroAtleti(String nomeCategoria)
    {
        return AtletaInGaraDAO.getPartecipanti( panel.c.gara, nomeCategoria ).size();
    }

    private String numeroConsigliato(int numeroAtleti)
    {
        final int max = 42;
        int res = numeroAtleti / max;
        int resto = numeroAtleti % max;
        if ( resto == 0)
             return String.valueOf(res);
        else return String.valueOf(res + 1);
    }
    
    
    private static class annullaAl implements ActionListener
    {
        private final addBatterieDialog panel;
        public annullaAl(addBatterieDialog panel)
        {
            this.panel = panel;
        }

        public void actionPerformed(ActionEvent e)
        {
            panel.setVisible(false);
        }
    }
    
    
    private static class dividi implements ActionListener
    {
        private final addBatterieDialog panel;

        public dividi(addBatterieDialog panel)
        {
            this.panel = panel;
        }

        public void actionPerformed(ActionEvent e)
        {
            String n = panel.b_number.getText();
            if(n.equals("")) return;
            Integer n_batterie = Integer.parseInt(n);
            panel.panel.dividiBatterie(n_batterie);
            panel.setVisible(false);            
        }
    }

}
