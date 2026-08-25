/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package progettociclismo.gui;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.border.EmptyBorder;
import progettociclismo.CiclistaBean;
import progettociclismo.db.CiclistaDAO;

/**
 *
 * @author Teo
 */
final class PannelloIscritti extends JPanel
{

    CenterPanel c;
    JTextField cerca;
    public JTable table;

    public PannelloIscritti(CenterPanel aThis)
    {
        super(new BorderLayout());
        c = aThis;
        paint();
    }

    public void paint()
    {
        removeAll();
        buildTable();
        buildCerca();
        buildButtons();
    }

    private void buildTable()
    {
        table = new JTable(new IscrittiTableModel(this));
        table.setAutoCreateRowSorter(true);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane pane = new JScrollPane(table);
        this.add(pane, BorderLayout.CENTER);
    }

    private void buildCerca()
    {
        cerca = new JTextField(10);
        cerca.addKeyListener(new KeyListener() 
       
        {

            public void keyTyped(KeyEvent e)
            {
            }

            public void keyPressed(KeyEvent e)
            {
            }

            public void keyReleased(KeyEvent e)
            {
                filtra();
            }
        });
        JPanel p = new JPanel();
        p.add(new JLabel("Cerca"));
        p.add(cerca);
        this.add(p, BorderLayout.SOUTH);
    }

    private void filtra()
    {
        ((IscrittiTableModel) table.getModel()).filtraFullText(cerca.getText());
    }

    private void buildButtons()
    {
        JPanel p = new JPanel();
        JPanel bPanel = new JPanel(new GridLayout(0, 1, 5, 20));
        bPanel.setBorder(new EmptyBorder(50, 20, 20, 20));

        JButton cancella = new JButton("Cancella");
        JButton aggiungi = new JButton("Aggiugi/Modifica");

        cancella.addActionListener(new ActionListener() 
                
        {

            public void actionPerformed(ActionEvent e)
            {
                deleteUser();
            }
        });
        aggiungi.addActionListener(new ActionListener() 
                
        {

            public void actionPerformed(ActionEvent e)
            {
                addUser();
            }
        });

        bPanel.add(aggiungi);
        bPanel.add(cancella);

        p.add(bPanel);
        this.add(p, BorderLayout.EAST);
    }

    private void addUser()
    {
        int sRow = table.getSelectedRow();
        sRow = table.convertRowIndexToModel(sRow);
        String cFCI;
        if (sRow >= 0)
            cFCI  = (String) table.getModel().getValueAt(sRow, 4);
        else cFCI = "";
        String codiceFCI = (String) JOptionPane.showInputDialog(
                c.parent,
                "Inserisci il codice FCI del ciclista",
                "Aggiungi / Modifica",
                JOptionPane.QUESTION_MESSAGE, null, null, cFCI);
        if ((codiceFCI != null) && (codiceFCI.length() > 0))
        {
            CiclistaBean ciclista = CiclistaDAO.getCiclista(codiceFCI);
            if (ciclista == null)
            {
                ciclista = new CiclistaBean();
                ciclista.setCodice_fci(codiceFCI);
            }
            new EditDialog(ciclista, this);
            if (ciclista.getCodice_fci() == null)
            {
                return;
            }
            paint();
            c.pannelloBeP.paint();
        }
    }

    private void deleteUser()
    {
        int n = JOptionPane.showConfirmDialog(
                c.parent,
                "Vuoi veramente cancellare questo utente?",
                "Cancellazione Utente",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE);
        if(n == JOptionPane.YES_OPTION)
        {
            int row = table.getSelectedRow();
            if (row == -1)
            {
                return;
            }
            row = table.convertRowIndexToModel(row);
            ((IscrittiTableModel) table.getModel()).deleteUser(row);
        }
    }
}
