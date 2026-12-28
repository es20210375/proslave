/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package domen;

import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 *
 * @author Emilija
 */
public class DomacinProslave implements ApstraktniDomenskiObjekat{
    private int idDomacina;
    private String ime;
    private String prezime;
    private String kontaktTel;
    NacinPlacanja nacinPlacanja;

    public DomacinProslave() {
    }

    public DomacinProslave(int idDomacina, String ime, String prezime, String kontaktTel, NacinPlacanja nacinPlacanja) {
        this.idDomacina = idDomacina;
        this.ime = ime;
        this.prezime = prezime;
        this.kontaktTel = kontaktTel;
        this.nacinPlacanja = nacinPlacanja;
    }

    public int getIdDomacina() {
        return idDomacina;
    }

    public void setIdDomacina(int idDomacina) {
        this.idDomacina = idDomacina;
    }

    public String getIme() {
        return ime;
    }

    public void setIme(String ime) {
        this.ime = ime;
    }

    public String getPrezime() {
        return prezime;
    }

    public void setPrezime(String prezime) {
        this.prezime = prezime;
    }

    public String getKontaktTel() {
        return kontaktTel;
    }

    public void setKontaktTel(String kontaktTel) {
        this.kontaktTel = kontaktTel;
    }

    public NacinPlacanja getNacinPlacanja() {
        return nacinPlacanja;
    }

    public void setNacinPlacanja(NacinPlacanja nacinPlacanja) {
        this.nacinPlacanja = nacinPlacanja;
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
        final DomacinProslave other = (DomacinProslave) obj;
        if (this.idDomacina != other.idDomacina) {
            return false;
        }
        if (!Objects.equals(this.ime, other.ime)) {
            return false;
        }
        if (!Objects.equals(this.prezime, other.prezime)) {
            return false;
        }
        return Objects.equals(this.kontaktTel, other.kontaktTel);
    }

    @Override
    public String toString() {
        return  ime + "" + prezime + "" + kontaktTel + "" + nacinPlacanja;
    }

    @Override
    public String vratiNazivTabele() {
       return "domacinproslave";
    }

    @Override
    public List<ApstraktniDomenskiObjekat> vratiListu(ResultSet rs) throws Exception {
          List<ApstraktniDomenskiObjekat> lista = new ArrayList<>();

    while (rs.next()) {
        int id = rs.getInt("domacinproslave.idDomacina");
        String ime = rs.getString("domacinproslave.ime");
        String prezime = rs.getString("domacinproslave.prezime");
        String kontaktTel = rs.getString("domacinproslave.kontaktTel");

        NacinPlacanja np = new NacinPlacanja(
                rs.getInt("nacinplacanja.idNacinaPlacanja"),
                rs.getString("nacinplacanja.naziv")
        );

        DomacinProslave dp = new DomacinProslave(
                id, ime, prezime, kontaktTel, np
        );

        lista.add(dp);
    }

    return lista;
    }

    

    @Override
    public String vratiKoloneZaUbacivanje() {
       return "ime,prezime,kontaktTel,idNacinaPlacanja";
    }

    @Override
    public String vratiVrednostiZaUbacivanje() {
        return "'" + ime + "','" + prezime + "','" + kontaktTel +"'," 
           + nacinPlacanja.getIdNacinaPlacanja();
    }

    @Override
    public String vratiPrimarniKljuc() {
        return "domacinproslave.idDomacina="+idDomacina;
    }

    @Override
    public ApstraktniDomenskiObjekat vratiObjekatIzRs(ResultSet rs) throws Exception {
       if (rs.next()) {

        int id = rs.getInt("domacinproslave.idDomacina");
        String ime = rs.getString("domacinproslave.ime");
        String prezime = rs.getString("domacinproslave.prezime");
        String kontakt = rs.getString("domacinproslave.kontaktTel");


        NacinPlacanja np = new NacinPlacanja(
                rs.getInt("nacinplacanja.idNacinaPlacanja"),
                rs.getString("nacinplacanja.naziv")
        );

        return new DomacinProslave(id, ime, prezime, kontakt, np);
    }

    return null;
    }

    @Override
    public String vratiVrednostiZaIzmenu() {
        return "ime='" + ime + "', " +
           "prezime='" + prezime + "', " +
           "kontaktTel='" + kontaktTel + "', " +
           "idNacinaPlacanja=" + nacinPlacanja.getIdNacinaPlacanja();
    }

    @Override
    public void postaviGenerisaniKljuc(int id) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
    
}
