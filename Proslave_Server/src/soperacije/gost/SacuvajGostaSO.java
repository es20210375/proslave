/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package soperacije.gost;

import domen.Gost;
import soperacije.ApstraktnaGenerickaOperacija;

/**
 *
 * @author Emilija
 */
public class SacuvajGostaSO extends ApstraktnaGenerickaOperacija{
    boolean uspeh;
    @Override
    protected void preduslovi(Object param) throws Exception {
        
    }

    @Override
    protected void izvrsiOperaciju(Object objekat, String kljuc) throws Exception {
         Gost g=(Gost) objekat;
         broker.add(g);
         System.out.println("soperacije.gost.SacuvajGostaSO.izvrsiOperaciju() "+g);
         uspeh=true;
    }

    public boolean isUspeh() {
        return uspeh;
    }
    
}
