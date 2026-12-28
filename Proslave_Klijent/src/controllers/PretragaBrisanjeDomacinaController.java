/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controllers;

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

    private void pripremiFormu() {
        Komunikacija.getInstance().komunikacija();
        List<DomacinProslave>lista=Komunikacija.getInstance().vratiSveDomacineProslave();
        TabelaSviDomaciniProslave model=new TabelaSviDomaciniProslave(lista);
        pbdf.getjTable1().setModel(model);
    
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
        Komunikacija.getInstance().komunikacija();
        Komunikacija.getInstance().izbrisiDomacina(dp);
        pripremiFormu();
        
        }
    });
    }
    
}
