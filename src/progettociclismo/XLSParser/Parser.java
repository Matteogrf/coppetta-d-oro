/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package progettociclismo.XLSParser;

import java.io.File;
import java.sql.SQLException;
import jxl.*;
import progettociclismo.AtletaInGara;
import progettociclismo.CiclistaBean;
import progettociclismo.GaraBean;
import progettociclismo.MyLogger;
import progettociclismo.SquadraBean;

/**
 *
 * @author Teo
 */
public class Parser 
{        
    private static final int ID_GARA        = 0;
    private static final int NOME_GARA      = 1;    
    private static final int CODICE_FCI     = 2;
    private static final int CATEGORIA      = 3;
    private static final int CODICE_UCI     = 4;
    private static final int NOME_SOCIETA   = 5;
    private static final int COD_SOCIETA    = 6;
    private static final int COD_FISCALE    = 7;
    private static final int SESSO          = 8;
    private static final int DATA_NASCITA   = 9;
    private static final int NOTE           = 10;
    private static final int COGNOME        = 11;
    private static final int NOME           = 12;
    private static final int RISERVA        = 13;
    
    private static final String[] CAMPI = {"IdGara", "NomeGara", "CodiceFCI", "Categoria",
                        "CodiceUci", "NomeSocieta", "CodiceSocieta", "CodiceFiscale", "Sesso", 
                        "DataNascita", "Note", "Cognome", "Nome", "Riserva"};
    private static int[] COL_CAMPI = {0,0,0,0,0,0,0,0,0,0,0,0,0,0};
            
            
            
    public static GaraBean parseDocument(File f)
    {
        try
        {           
            Workbook workbook = Workbook.getWorkbook(f);
            Sheet sheet = workbook.getSheet(0);
            findColIds(sheet);
            GaraBean gara = new GaraBean();
                gara.setCodice_gara(      sheet.getRow(2)[ COL_CAMPI[ ID_GARA]].getContents() );
                gara.setNome_gara(        sheet.getRow(2)[ COL_CAMPI[ NOME_GARA]].getContents() );

            for(int i=2; i< sheet.getRows();i++)
                parseRow(sheet.getRow(i), gara);

            return gara;
        }
        catch (Exception ex)
        {
            MyLogger.log("Errore: "+ex.getLocalizedMessage());
            
            return null;
        }         
    }

    private static void findColIds(Sheet sheet) throws Exception
    {
        for(int i=0;i<CAMPI.length;i++)
        {
            Cell c = sheet.findCell(CAMPI[i]);
            if(c==null) throw new Exception("Colonna "+CAMPI[i]+" non trovata. Impossibile continuare");
            COL_CAMPI[i]=c.getColumn();
        }
    }

    private static void parseRow(Cell[] row, GaraBean gara) throws SQLException
    {
       
        AtletaInGara aig = new AtletaInGara();        
        aig.setGara(gara);
        aig.setCategoria(         row[ COL_CAMPI[ CATEGORIA]].getContents());       
        aig.setPettorale(0);
        aig.setPosizione(0);
        aig.setBatteria(1);
        int riserva = 0;
        if( row[ COL_CAMPI[ RISERVA]].getContents().equalsIgnoreCase("si") )
            riserva = 1;
        aig.setRiserva(riserva);

        SquadraBean squadra = new SquadraBean();
        squadra.setNome(           row[ COL_CAMPI[ NOME_SOCIETA ]].getContents() );
        squadra.setCodice_societa( row[ COL_CAMPI[ COD_SOCIETA ]].getContents() );

              
        CiclistaBean ciclista = new CiclistaBean(); 
        ciclista.setCodice_fci(     row[ COL_CAMPI[ CODICE_FCI ]].getContents() );
        ciclista.setCodice_fiscale( row[ COL_CAMPI[ COD_FISCALE ]].getContents() );
        ciclista.setCodice_uci(     row[ COL_CAMPI[ CODICE_UCI ]].getContents() );
        ciclista.setCognome(        row[ COL_CAMPI[ COGNOME ]].getContents() );
        ciclista.setData_nascita(   row[ COL_CAMPI[ DATA_NASCITA]].getContents());
        ciclista.setNome(           row[ COL_CAMPI[ NOME]].getContents());        
        ciclista.setSesso(          row[ COL_CAMPI[ SESSO]].getContents());

       aig.setSquadra(squadra);
        aig.setCiclista(ciclista);

        gara.addPartecipante(aig);
    }
}
