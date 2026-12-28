/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package soperacije.gost;

import domen.Gost;
import java.util.List;
import soperacije.ApstraktnaGenerickaOperacija;

/**
 *
 * @author Emilija
 */
public class VratiSveGostekriterijumImePrezimeSO extends ApstraktnaGenerickaOperacija{
       List<Gost>lista;
    @Override
    protected void preduslovi(Object param) throws Exception {
        
    }

    @Override
    protected void izvrsiOperaciju(Object objekat, String kljuc) throws Exception {
        String unos=(String) objekat;
        String [] imePrezime=unos.split(" ");
        lista=broker.getAll(new Gost()," WHERE gost.ime='"+imePrezime[0]+"' AND gost.prezime= '"+imePrezime[1]+"'");
        System.out.println("soperacije.gost.VratiSveGostekriterijumImePrezimeSO.izvrsiOperaciju()"+lista);
    }

    public List<Gost> getLista() {
        return lista;
    }
    
}
