/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package soperacije.nacinPlacanja;

import domen.NacinPlacanja;
import java.util.List;
import soperacije.ApstraktnaGenerickaOperacija;

/**
 *
 * @author Emilija
 */
public class VratiSveNacinePlacanjaSO extends ApstraktnaGenerickaOperacija{
    List<NacinPlacanja>lista;
    @Override
    protected void preduslovi(Object param) throws Exception {
         
    }

    @Override
    protected void izvrsiOperaciju(Object objekat, String kljuc) throws Exception {
        lista=broker.getAll(new NacinPlacanja(), null);
    }

    public List<NacinPlacanja> getLista() {
        return lista;
    }
    
}
