/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import domen.DomacinProslave;
import domen.Gost;
import domen.Menadzer;
import domen.NacinPlacanja;
import java.util.ArrayList;
import java.util.List;
import niti.ObradaKlijentskihZahteva;
import soperacije.domacinProslave.IzbrisiDomacinaProslaveSO;
import soperacije.domacinProslave.IzmeniDomacinaProslaveSO;
import soperacije.domacinProslave.SacuvajDomacinaProslaveSO;
import soperacije.domacinProslave.VratiSveDomacineProslavePoKriterijumuSO;
import soperacije.domacinProslave.VratiSveDomacineProslaveSO;
import soperacije.gost.SacuvajGostaSO;
import soperacije.gost.VratiSveGosteKriterijumImeSO;
import soperacije.gost.VratiSveGosteSO;
import soperacije.gost.VratiSveGostekriterijumImePrezimeSO;
import soperacije.menadzer.LoginSO;
import soperacije.nacinPlacanja.VratiSveNacinePlacanjaSO;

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

    public List<Gost> vratiSveGosteKriterijumIme(String ime) throws Exception {
        VratiSveGosteKriterijumImeSO vsgki=new VratiSveGosteKriterijumImeSO();
        vsgki.izvrsi(ime, null);
        return vsgki.getLista();
    }

    public List<Gost> vratiSveGosteKriterijumImePrezime(String unos) throws Exception {
        VratiSveGostekriterijumImePrezimeSO vsgkip=new VratiSveGostekriterijumImePrezimeSO();
        vsgkip.izvrsi(unos, null);
        return vsgkip.getLista();
    }

    public List<NacinPlacanja> vratiSveNacinePlacanja() throws Exception {
       VratiSveNacinePlacanjaSO vsnpso=new VratiSveNacinePlacanjaSO();
          vsnpso.izvrsi(null, null);
          return vsnpso.getLista();
    }

    public boolean sacuvajDomacina(DomacinProslave domacin) throws Exception {
        SacuvajDomacinaProslaveSO sdpso=new SacuvajDomacinaProslaveSO();
        sdpso.izvrsi(domacin, null);
        return sdpso.isUspeh();
    }

    public List<DomacinProslave> vratiSveDomacineProslave() throws Exception {
        VratiSveDomacineProslaveSO vsdso=new VratiSveDomacineProslaveSO();
        vsdso.izvrsi(null, null);
        return vsdso.getLista();
    }

    public void izbrisiDomacina(DomacinProslave domacinBrisanje) throws Exception {
        IzbrisiDomacinaProslaveSO idpso=new IzbrisiDomacinaProslaveSO();
        idpso.izvrsi(domacinBrisanje, null);
    }

    public List<DomacinProslave> vratiSveDomacineProslavePoKriterijumu(Object parametar) throws Exception {
     VratiSveDomacineProslavePoKriterijumuSO vsdppk=new VratiSveDomacineProslavePoKriterijumuSO();
     vsdppk.izvrsi(parametar, null);
     return vsdppk.getLista();
    
    }

    public void izmeniDomacinaProslave(DomacinProslave izmena) throws Exception {
        IzmeniDomacinaProslaveSO idpso=new IzmeniDomacinaProslaveSO();
        idpso.izvrsi(izmena, null);
    }
    
}
