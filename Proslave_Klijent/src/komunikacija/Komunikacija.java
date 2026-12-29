/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package komunikacija;

import cordinator.Cordinator;
import domen.DomacinProslave;
import domen.Gost;
import domen.Menadzer;
import domen.NacinPlacanja;
import java.io.IOException;
import java.net.Socket;
import java.util.List;

/**
 *
 * @author Emilija
 */
public class Komunikacija {
     private Socket socket;
    private static Komunikacija instance;
    private Posiljalac posiljalac;
    private Primalac primalac;
    private Komunikacija() {
    }
    public static Komunikacija getInstance(){
        if(instance==null){
            instance=new Komunikacija();
        }return instance;
    }
    public void komunikacija(){
        try {
            socket=new Socket("localhost",9000);
            posiljalac=new Posiljalac(socket);
            primalac=new Primalac(socket);
        } catch (IOException ex) {
            System.out.println("Server nije povezan");
            ex.printStackTrace();
            
        }
        
    }

    public Menadzer logIn(String ime, String email) {
        Menadzer menadzer=new Menadzer(0, ime,null, null,email);
        Zahtev z=new Zahtev(menadzer, Operacija.LOGIN);
        posiljalac.posalji(z);
        Odgovor odg=(Odgovor) primalac.primi();
        System.out.println("komunikacija.Komunikacija.logIn()" + ((Menadzer)odg.getOdgovor()).toString());
       return  (Menadzer) odg.getOdgovor();
       
    }

    public boolean sacuvajGosta(Gost gost) {
        Zahtev z=new Zahtev(gost, Operacija.SACUVAJ_GOSTA);
        posiljalac.posalji(z);
        Odgovor odg=(Odgovor) primalac.primi();
        return (boolean) odg.getOdgovor();
    }

    public List<Gost> vratiListuSviGosti() {
       Zahtev z=new Zahtev(null, Operacija.VRATI_SVE_GOSTE); 
       posiljalac.posalji(z);
       Odgovor odg=(Odgovor) primalac.primi();
       return (List<Gost>) odg.getOdgovor();
    }

    public List<Gost> vratiListuSviGostiKriterijumIme(String unos) {
        Zahtev z=new Zahtev(unos,Operacija.VRATI_GOSTE_KRITERIJUM_IME);
        posiljalac.posalji(z);
        Odgovor odg=(Odgovor) primalac.primi();
       return (List<Gost>) odg.getOdgovor();
        
    }

    public List<Gost> vratiListuSviGostiKriterijumImePrezime(String unos) {
        Zahtev z=new Zahtev(unos,Operacija.VRATI_GOSTE_KRITERIJUM_IMEPREZIME);
        posiljalac.posalji(z);
        Odgovor odg=(Odgovor) primalac.primi();
       return (List<Gost>) odg.getOdgovor();
    }

    public List<NacinPlacanja> vratiSveNacinePlacanja() {
        Zahtev z=new Zahtev(null,Operacija.VRATI_SVE_NACINE_PLACANJA);
        posiljalac.posalji(z);
        Odgovor odg=(Odgovor) primalac.primi();
       return (List<NacinPlacanja>) odg.getOdgovor();
    }

    public boolean sacuvajDomacinaProslave(DomacinProslave domacin) {
       Zahtev z=new Zahtev(domacin, Operacija.SACUVAJ_DOMACINA_PROSLAVE);
        posiljalac.posalji(z);
        Odgovor odg=(Odgovor) primalac.primi();
        return (boolean) odg.getOdgovor();
    }

    public List<DomacinProslave> vratiSveDomacineProslave() {
        Zahtev z=new Zahtev(null,Operacija.VRATI_SVE_DOMACINE_PROSLAVE);
        posiljalac.posalji(z);
        Odgovor odg=(Odgovor) primalac.primi();
       return (List<DomacinProslave>) odg.getOdgovor();
    }

    public void izbrisiDomacina(DomacinProslave dp) {
        Zahtev z=new Zahtev(dp,Operacija.IZBRISI_DOMACINA_PROSLAVE);
        posiljalac.posalji(z);
        Odgovor odg=(Odgovor) primalac.primi();
    }

    public List<DomacinProslave> vratiSveDomacinePoKriterijumu(String unos) {
       Zahtev z=new Zahtev(unos,Operacija.VRATI_SVE_DOMACINE_PROSLAVE_PO_KRITERIJUMU);
        posiljalac.posalji(z);
        Odgovor odg=(Odgovor) primalac.primi();
       return (List<DomacinProslave>) odg.getOdgovor();
    }

    public void izmeniDomacinaProslave(DomacinProslave menjam) {
        Zahtev z=new Zahtev(menjam,Operacija.IZMENI_DOMACINA_PROSLAVE);
        posiljalac.posalji(z);
        Odgovor odg=(Odgovor) primalac.primi();
    }

    
}
