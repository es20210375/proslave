/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controllers;

import cordinator.Cordinator;
import domen.DomacinProslave;
import forme.PretragaBrisanjeDomacinForma;
import forme.TabelaSviDomaciniProslave;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import javax.swing.JOptionPane;
import komunikacija.Komunikacija;

/**
 *
 * @author Emilija
 */
public class PretragaBrisanjeDomacinaController {
    PretragaBrisanjeDomacinForma pbdf;

    public PretragaBrisanjeDomacinaController(PretragaBrisanjeDomacinForma pbdf) {
        this.pbdf = pbdf;
        pripremiFormu();
        actionLiseners();
    }

    public void otvoriFormu() {
       pbdf.setVisible(true);
    }

    public void pripremiFormu() {
       
        List<DomacinProslave>lista=Komunikacija.getInstance().vratiSveDomacineProslave();
        TabelaSviDomaciniProslave model=new TabelaSviDomaciniProslave(lista);
        pbdf.getjTable1().setModel(model);
        pbdf.getjTextFieldImePretraga().setText(" ");
    
    }

    private void actionLiseners() {
    pbdf.addObrisiActionLisener(new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
        obrisi(e);
        }

        private void obrisi(ActionEvent e) {
        int id=pbdf.getjTable1().getSelectedRow();
         if (id == -1) {
        JOptionPane.showMessageDialog(pbdf, "Izaberite domacina!");
        return;
    }
        TabelaSviDomaciniProslave model=(TabelaSviDomaciniProslave) pbdf.getjTable1().getModel();
        DomacinProslave dp=model.getLista().get(id);
        Komunikacija.getInstance().izbrisiDomacina(dp);
        pripremiFormu();
        
        }
    });
    pbdf.addPretraziActionLisener(new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
            pretrazi(e);
        }

        private void pretrazi(ActionEvent e) {
           String unos=pbdf.getjTextFieldImePretraga().getText().trim();
       
           List<DomacinProslave>listaPoKriterijumu=Komunikacija.getInstance().vratiSveDomacinePoKriterijumu(unos);
           if(listaPoKriterijumu.isEmpty()){
               JOptionPane.showMessageDialog(pbdf, "Nije moguce pronaci domacina proslave po zadatom kriterijumu", "Greska", JOptionPane.ERROR_MESSAGE);
           }else{
               TabelaSviDomaciniProslave model=new TabelaSviDomaciniProslave(listaPoKriterijumu);
              pbdf.getjTable1().setModel(model);
           }
        }
    });
    pbdf.addResetujActionLisener(new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
            resetuj(e);
        }

        private void resetuj(ActionEvent e) {
        pripremiFormu();
        }
    });
    pbdf.addAzurirajActionLisener(new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
             int id=pbdf.getjTable1().getSelectedRow();
         if (id == -1) {
        JOptionPane.showMessageDialog(pbdf, "Izaberite domacina!");
        return;
           }
        TabelaSviDomaciniProslave model=(TabelaSviDomaciniProslave) pbdf.getjTable1().getModel();
        DomacinProslave dp=model.getLista().get(id);
            Cordinator.getInstance().otvoriKreirajDomacinaProslaveFormu(dp);
            
        }
    });
    }
    
}
