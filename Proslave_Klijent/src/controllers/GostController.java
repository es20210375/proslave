/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controllers;

import domen.Gost;
import forme.GostForma;
import forme.TabelaSviGosti;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import javax.swing.JOptionPane;
import komunikacija.Komunikacija;

/**
 *
 * @author Emilija
 */
public class GostController {
    GostForma gostF;

    public GostController(GostForma gostF) {
        this.gostF = gostF;
        actionLiseners();
        pripremiFormu();
    }

    public void otvoriFormu() {
       gostF.setVisible(true);
    }

    private void actionLiseners() {
        gostF.addKreirajActionLisener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                kreiraj(e);
            }

            private void kreiraj(ActionEvent e) {
                String ime=gostF.getjTextFieldIme().getText().trim();
                String prezime=gostF.getjTextFieldPrezime().getText().trim();
                String konTel=gostF.getjTextFieldKonTel().getText().trim();
                Gost gost=new Gost(-1,ime,prezime,konTel);
                Komunikacija.getInstance().komunikacija();
               boolean uspeh= Komunikacija.getInstance().sacuvajGosta(gost);
               if(uspeh){
                   JOptionPane.showMessageDialog(gostF, "Uspesno ste sacuvali gosta", "Uspeh",JOptionPane.INFORMATION_MESSAGE);
                   
               }else{
                   JOptionPane.showMessageDialog(gostF, "Niste uspeli da dodate gosta", "Greska",JOptionPane.ERROR_MESSAGE);
               }
               gostF.getjTextFieldIme().setText("");
               gostF.getjTextFieldPrezime().setText("");
               gostF.getjTextFieldKonTel().setText("");
               pripremiFormu();
            }
        });
        gostF.addPretraziActionLisener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
               pretrazi(e);
            }

            private void pretrazi(ActionEvent e) {
                String unos=gostF.getjTextFieldImePrezime().getText();
                String [] niz=unos.split(" ");
                if(niz.length==1){
                    Komunikacija.getInstance().komunikacija();
                  List<Gost>listaKriterijumIme= Komunikacija.getInstance().vratiListuSviGostiKriterijumIme(unos);
                  if(listaKriterijumIme!=null){
                      TabelaSviGosti model=new TabelaSviGosti(listaKriterijumIme);
                      gostF.getjTable1().setModel(model);
                  }else{
                      JOptionPane.showMessageDialog(gostF, "Nije moguce pronaci gosta po zadatom kriterijumu", "Greska", JOptionPane.ERROR_MESSAGE);
                  }
                }else if(niz.length==2){
                    Komunikacija.getInstance().komunikacija();
                  List<Gost>listaKriterijumImePrezime= Komunikacija.getInstance().vratiListuSviGostiKriterijumImePrezime(unos);
                  if(listaKriterijumImePrezime!=null){
                      TabelaSviGosti model=new TabelaSviGosti(listaKriterijumImePrezime);
                      gostF.getjTable1().setModel(model);
                  }else{
                      JOptionPane.showMessageDialog(gostF, "Nije moguce pronaci gosta po zadatom kriterijumu", "Greska", JOptionPane.ERROR_MESSAGE);
                  }
                }else{
                    JOptionPane.showMessageDialog(gostF, "Nije moguce pronaci gosta po zadatom kriterijumu", "Greska", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
        gostF.addResetujActionLisener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
               resetuj(e);
            }

            private void resetuj(ActionEvent e) {
                pripremiFormu();
            }
        });
    }

    private void pripremiFormu() {
        Komunikacija.getInstance().komunikacija();
         List<Gost>lista=Komunikacija.getInstance().vratiListuSviGosti();
         TabelaSviGosti model=new TabelaSviGosti(lista);
         gostF.getjTable1().setModel(model);
         gostF.getjTextFieldImePrezime().setText(" ");
    }
    
}
