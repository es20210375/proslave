/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package soperacije.domacinProslave;

import domen.DomacinProslave;
import java.util.List;
import soperacije.ApstraktnaGenerickaOperacija;

/**
 *
 * @author Emilija
 */
public class VratiSveDomacineProslaveSO extends ApstraktnaGenerickaOperacija{
    List<DomacinProslave>lista;
    @Override
    protected void preduslovi(Object param) throws Exception {
    }

    @Override
    protected void izvrsiOperaciju(Object objekat, String kljuc) throws Exception {
        lista=broker.getAll(new DomacinProslave(),"  JOIN nacinPlacanja ON domacinProslave.idNacinaPlacanja = nacinPlacanja.idNacinaPlacanja");
    }

    public List<DomacinProslave> getLista() {
        return lista;
    }
    
}
