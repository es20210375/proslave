/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package soperacije.domacinProslave;

import domen.DomacinProslave;
import soperacije.ApstraktnaGenerickaOperacija;

/**
 *
 * @author Emilija
 */
public class SacuvajDomacinaProslaveSO extends ApstraktnaGenerickaOperacija{
    boolean uspeh;
    @Override
    protected void preduslovi(Object param) throws Exception {
    }

    @Override
    protected void izvrsiOperaciju(Object objekat, String kljuc) throws Exception {
        DomacinProslave dp=(DomacinProslave) objekat;
        broker.add(dp);
        System.out.println("soperacije.domacinProslave.SacuvajDomacinaProslaveSO.izvrsiOperaciju()" + dp);
        uspeh=true;
    }

    public boolean isUspeh() {
        return uspeh;
    }
    
}
