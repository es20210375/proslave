/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package domen;

import java.sql.ResultSet;
import java.util.Date;
import java.util.List;
import java.util.Objects;

/**
 *
 * @author Emilija
 */
public class ZaduzenjaMenadzera implements ApstraktniDomenskiObjekat{
    Menadzer menadzer;
    Zaduzenje zaduzenje;
    Date vremePocetkaVazenja;
    Date vremeZavrsetkaVazenja;

    public ZaduzenjaMenadzera() {
    }

    public ZaduzenjaMenadzera(Menadzer menadzer, Zaduzenje zaduzenje, Date vremePocetkaVazenja, Date vremeZavrsetkaVazenja) {
        this.menadzer = menadzer;
        this.zaduzenje = zaduzenje;
        this.vremePocetkaVazenja = vremePocetkaVazenja;
        this.vremeZavrsetkaVazenja = vremeZavrsetkaVazenja;
    }

    public Menadzer getMenadzer() {
        return menadzer;
    }

    public void setMenadzer(Menadzer menadzer) {
        this.menadzer = menadzer;
    }

    public Zaduzenje getZaduzenje() {
        return zaduzenje;
    }

    public void setZaduzenje(Zaduzenje zaduzenje) {
        this.zaduzenje = zaduzenje;
    }

    public Date getVremePocetkaVazenja() {
        return vremePocetkaVazenja;
    }

    public void setVremePocetkaVazenja(Date vremePocetkaVazenja) {
        this.vremePocetkaVazenja = vremePocetkaVazenja;
    }

    public Date getVremeZavrsetkaVazenja() {
        return vremeZavrsetkaVazenja;
    }

    public void setVremeZavrsetkaVazenja(Date vremeZavrsetkaVazenja) {
        this.vremeZavrsetkaVazenja = vremeZavrsetkaVazenja;
    }

    @Override
    public int hashCode() {
        int hash = 7;
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final ZaduzenjaMenadzera other = (ZaduzenjaMenadzera) obj;
        if (!Objects.equals(this.menadzer, other.menadzer)) {
            return false;
        }
        if (!Objects.equals(this.zaduzenje, other.zaduzenje)) {
            return false;
        }
        if (!Objects.equals(this.vremePocetkaVazenja, other.vremePocetkaVazenja)) {
            return false;
        }
        return Objects.equals(this.vremeZavrsetkaVazenja, other.vremeZavrsetkaVazenja);
    }

    @Override
    public String vratiNazivTabele() {
       return "zaduzenjemenadzera";
    }

    @Override
    public List<ApstraktniDomenskiObjekat> vratiListu(ResultSet rs) throws Exception {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public String vratiKoloneZaUbacivanje() {
         return "vremePocetkaVazenja,vremeZavrsetkaVazenja";
    }

    @Override
    public String vratiVrednostiZaUbacivanje() {
        return "'"+vremePocetkaVazenja+"','"+vremeZavrsetkaVazenja+"'";
    }

    @Override
    public String vratiPrimarniKljuc() {
        return "zaduzenjemenadzera.idMenadzera="+menadzer.getIdMenadzera()+" AND zaduzenjemenadzera.idZaduzenja="+zaduzenje.getIdZaduzenja();
    }

    @Override
    public ApstraktniDomenskiObjekat vratiObjekatIzRs(ResultSet rs) throws Exception {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public String vratiVrednostiZaIzmenu() {
         return "vremePocetkaVazenja='"+vremePocetkaVazenja+"', vremeZavrsetkaVazenja='"+vremeZavrsetkaVazenja+"'";
    }

    @Override
    public void postaviGenerisaniKljuc(int id) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
    
}
