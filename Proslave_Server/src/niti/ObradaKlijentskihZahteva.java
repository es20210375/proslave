/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package niti;

import controller.Controller;
import domen.DomacinProslave;
import domen.Gost;
import domen.Menadzer;
import domen.NacinPlacanja;
import java.io.Serializable;
import java.net.Socket;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import komunikacija.Odgovor;
import komunikacija.Posiljalac;
import komunikacija.Primalac;
import komunikacija.Zahtev;
import komunikacija.Operacija;

/**
 *
 * @author Emilija
 */
public class ObradaKlijentskihZahteva extends Thread{
    Socket socket;
    Posiljalac posiljalac;
    Primalac primalac;
    boolean kraj = false;

    public ObradaKlijentskihZahteva(Socket socket) {
        this.socket = socket;
        posiljalac = new Posiljalac(socket);
        primalac = new Primalac(socket);
    }

    @Override
    public void run() {
        while (!kraj) {            
            Zahtev zahtev=(Zahtev) primalac.primi();
            Odgovor odgovor=new Odgovor();
            try{
            switch (zahtev.getOperacija()) {
                
                case LOGIN:
                    Menadzer m=(Menadzer) zahtev.getParametar();
                
                   
                        Menadzer uloguj=Controller.getInstacne().login(m);
                    
                
                    odgovor.setOdgovor(uloguj);
                    break;
                case SACUVAJ_GOSTA:
                    Gost gost=(Gost) zahtev.getParametar();
                    boolean sacuvanGost=Controller.getInstacne().sacuvajGosta(gost);
                    odgovor.setOdgovor(sacuvanGost);
                    break;
                case VRATI_SVE_GOSTE:
                    List<Gost>lista;
                lista = Controller.getInstacne().vratiSveGoste();
                   odgovor.setOdgovor(lista);
                    break; 
                case VRATI_GOSTE_KRITERIJUM_IME:
                    String ime=(String) zahtev.getParametar();
                    List<Gost>listaKriterijumIme=Controller.getInstacne().vratiSveGosteKriterijumIme(ime);
                    odgovor.setOdgovor(listaKriterijumIme);
                    break;
                case VRATI_GOSTE_KRITERIJUM_IMEPREZIME:
                    String unos=(String) zahtev.getParametar();
                    List<Gost>listaKriterijumImePrezime=Controller.getInstacne().vratiSveGosteKriterijumImePrezime(unos);
                    odgovor.setOdgovor(listaKriterijumImePrezime);
                    break;
                case VRATI_SVE_NACINE_PLACANJA:
                    List<NacinPlacanja>listaNacina=Controller.getInstacne().vratiSveNacinePlacanja();
                    odgovor.setOdgovor(listaNacina);
                    break;
                case SACUVAJ_DOMACINA_PROSLAVE:
                    DomacinProslave domacin=(DomacinProslave) zahtev.getParametar();
                    boolean sacuvanDomacin=Controller.getInstacne().sacuvajDomacina(domacin);
                    odgovor.setOdgovor(sacuvanDomacin);
                    break;
                case VRATI_SVE_DOMACINE_PROSLAVE:
                    List<DomacinProslave>listaDomacina=Controller.getInstacne().vratiSveDomacineProslave();
                    odgovor.setOdgovor(listaDomacina);
                    break;
                case IZBRISI_DOMACINA_PROSLAVE:
                    DomacinProslave domacinBrisanje=(DomacinProslave) zahtev.getParametar();
                    Controller.getInstacne().izbrisiDomacina(domacinBrisanje);
                    odgovor.setOdgovor(null);
                    break;
                case VRATI_SVE_DOMACINE_PROSLAVE_PO_KRITERIJUMU:
                    String unos1=(String) zahtev.getParametar();
                    List<DomacinProslave>domacinPoKriterijumu=Controller.getInstacne().vratiSveDomacineProslavePoKriterijumu(unos1);
                    odgovor.setOdgovor(domacinPoKriterijumu);
                    break;
                case IZMENI_DOMACINA_PROSLAVE:
                    DomacinProslave izmena=(DomacinProslave) zahtev.getParametar();
                    Controller.getInstacne().izmeniDomacinaProslave(izmena);
                    odgovor.setOdgovor(null);
                    break;
                default:
                    throw new AssertionError();
                    
            }
            posiljalac.posalji(odgovor);
        } catch (Exception ex) {
                        Logger.getLogger(ObradaKlijentskihZahteva.class.getName()).log(Level.SEVERE, null, ex);
                    }
    }
    
    
    
}
}