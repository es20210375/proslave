/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package soperacije.menadzer;

import domen.Menadzer;
import soperacije.ApstraktnaGenerickaOperacija;

/**
 *
 * @author Emilija
 */
public class LoginSO extends ApstraktnaGenerickaOperacija{
    Menadzer m;
    @Override
    protected void preduslovi(Object param) throws Exception {
       
    }

    @Override
    protected void izvrsiOperaciju(Object objekat, String kljuc) throws Exception {
        Menadzer poslati=(Menadzer) objekat;
        m=(Menadzer) broker.getById(new Menadzer()," WHERE menadzer.ime='"+poslati.getIme()+"' AND menadzer.email= '"+poslati.getEmail()+"'" );
       
        System.out.println("soperacije.menadzer.LoginSO.izvrsiOperaciju()"+m);    
    }

    public Menadzer getM() {
        return m;
    }
    
}
