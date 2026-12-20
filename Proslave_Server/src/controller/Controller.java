/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import domen.Menadzer;
import java.util.ArrayList;
import java.util.List;
import niti.ObradaKlijentskihZahteva;
import soperacije.menadzer.LoginSO;

/**
 *
 * @author Emilija
 */
public class Controller {
    private static Controller instance;
    List<ObradaKlijentskihZahteva>okz=new ArrayList();

    private Controller() {
    }
    public static Controller getInstacne(){
        if(instance==null){
            instance=new Controller();
        }
        return instance;
    }

    public List<ObradaKlijentskihZahteva> getOkz() {
        return okz;
    }

    public Menadzer login(Menadzer m) throws Exception {
        LoginSO login=new LoginSO();
        login.izvrsi(m, null);
        return login.getM();
        
    }
    
}
