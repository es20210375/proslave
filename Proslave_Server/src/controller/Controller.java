/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import domen.Gost;
import domen.Menadzer;
import java.util.ArrayList;
import java.util.List;
import niti.ObradaKlijentskihZahteva;
import soperacije.gost.SacuvajGostaSO;
import soperacije.gost.VratiSveGosteSO;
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

    public boolean sacuvajGosta(Gost gost) throws Exception {
        SacuvajGostaSO sacuvajGosta=new SacuvajGostaSO();
        sacuvajGosta.izvrsi(gost, null);
        return sacuvajGosta.isUspeh();
        
    }

    public List<Gost> vratiSveGoste() throws Exception {
        VratiSveGosteSO vratiSveGosteSO=new VratiSveGosteSO();
        vratiSveGosteSO.izvrsi(null, null);
        return vratiSveGosteSO.getLista();
    }
    
}
