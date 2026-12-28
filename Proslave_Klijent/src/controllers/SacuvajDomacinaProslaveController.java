/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controllers;

import domen.DomacinProslave;
import domen.Gost;
import domen.NacinPlacanja;
import forme.KreirajDomacinaProslaveForma;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import javax.swing.JOptionPane;
import komunikacija.Komunikacija;

/**
 *
 * @author Emilija
 */
public class SacuvajDomacinaProslaveController {
    KreirajDomacinaProslaveForma kdpf;
    String mood;
    public SacuvajDomacinaProslaveController(KreirajDomacinaProslaveForma kdpf,String mood) {
        this.kdpf = kdpf;
        this.mood=mood;
        actionLiseners(mood);
        pripremiFormu();
        
    }

    public void otvoriFormu() {
        kdpf.setVisible(true);
    }

    private void actionLiseners(String mood) {
       if(mood.equals("kreiraj")){
           kdpf.addKreirajActionLisener(new ActionListener() {
               @Override
               public void actionPerformed(ActionEvent e) {
                  kreiraj(e);
               }

               private void kreiraj(ActionEvent e) {
                   String ime=kdpf.getjTextFieldIme().getText().trim();
                String prezime=kdpf.getjTextFieldPrezime().getText().trim();
                String konTel=kdpf.getjTextFieldKonTel().getText().trim();
                NacinPlacanja nacin=(NacinPlacanja) kdpf.getjComboBox1().getSelectedItem();
                DomacinProslave domacin=new DomacinProslave(-1,ime,prezime,konTel,nacin);
                Komunikacija.getInstance().komunikacija();
               boolean uspeh= Komunikacija.getInstance().sacuvajDomacinaProslave(domacin);
               if(uspeh){
                   JOptionPane.showMessageDialog(kdpf, "Uspesno ste sacuvali domacina", "Uspeh",JOptionPane.INFORMATION_MESSAGE);
                   
               }else{
                   JOptionPane.showMessageDialog(kdpf, "Niste uspeli da dodate domacina", "Greska",JOptionPane.ERROR_MESSAGE);
               }
               kdpf.getjTextFieldIme().setText("");
               kdpf.getjTextFieldPrezime().setText("");
               kdpf.getjTextFieldKonTel().setText("");
               }
           });
       }
    }

    private void pripremiFormu() {
    Komunikacija.getInstance().komunikacija();
    List<NacinPlacanja>lista=Komunikacija.getInstance().vratiSveNacinePlacanja();
        for (NacinPlacanja nacinPlacanja : lista) {
            kdpf.getjComboBox1().addItem(nacinPlacanja);
        }
    
    
    }
    
}
