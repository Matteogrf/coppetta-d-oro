/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package progettociclismo;

import javax.swing.JTextArea;

/**
 *
 * @author Teo
 */
public class MyLogger 
{
    private static JTextArea console;
    
    public static void init( JTextArea console )
    {
        MyLogger.console = console;
    }
    
    public static void log(String msg)
    {
        if(console == null) return;
        console.append(msg+"\n");
        console.validate();
        console.repaint();
    }
}
