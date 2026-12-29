/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controllers;

import cordinator.Cordinator;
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
    DomacinProslave menjam;
    public SacuvajDomacinaProslaveController(KreirajDomacinaProslaveForma kdpf,DomacinProslave zaMenjanje) {
        this.kdpf = kdpf;
        menjam=zaMenjanje;
        pripremiFormu();
        actionLiseners(menjam);
        
    }

    public void otvoriFormu() {
        kdpf.setVisible(true);
    }

    private void actionLiseners(DomacinProslave menjam) {
       if(menjam==null){
           kdpf.getjButtonAzuriraj().setVisible(false);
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
       }else if(menjam!=null){
           kdpf.getjButtonSacuvaj().setVisible(false);
           kdpf.getjTextFieldIme().setText(menjam.getIme());
           kdpf.getjTextFieldPrezime().setText(menjam.getPrezime());
           kdpf.getjTextFieldKonTel().setText(menjam.getKontaktTel());
           kdpf.getjComboBox1().setSelectedItem(menjam.getNacinPlacanja());
           kdpf.addAzurirajActionLisener(new ActionListener() {
               @Override
               public void actionPerformed(ActionEvent e) {
                 azuriraj(e);
               }

               private void azuriraj(ActionEvent e) {
                   menjam.setIme(kdpf.getjTextFieldIme().getText());
                   menjam.setPrezime(kdpf.getjTextFieldPrezime().getText());
                   menjam.setKontaktTel(kdpf.getjTextFieldKonTel().getText());
                   menjam.setNacinPlacanja((NacinPlacanja) kdpf.getjComboBox1().getSelectedItem());
                   Komunikacija.getInstance().izmeniDomacinaProslave(menjam);
                   Cordinator.getInstance().getPretragaBrisanjeDomacinaController().pripremiFormu();
                   kdpf.dispose();
                   
                   
               }
           });
       }
    }

    private void pripremiFormu() {
  
    List<NacinPlacanja>lista=Komunikacija.getInstance().vratiSveNacinePlacanja();
        for (NacinPlacanja nacinPlacanja : lista) {
            kdpf.getjComboBox1().addItem(nacinPlacanja);
        }
    
    
    }
    
}
