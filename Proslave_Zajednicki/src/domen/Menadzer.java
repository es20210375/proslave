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
public class Menadzer  implements ApstraktniDomenskiObjekat{
    private int idMenadzera;
    private String ime;
    private String prezime;
    private String kontaktTel;
    private String email;

    public Menadzer() {
    }

    public Menadzer(int idMenadzera, String ime, String prezime, String kontaktTel, String email) {
        this.idMenadzera = idMenadzera;
        this.ime = ime;
        this.prezime = prezime;
        this.kontaktTel = kontaktTel;
        this.email = email;
    }

    public int getIdMenadzera() {
        return idMenadzera;
    }

    public void setIdMenadzera(int idMenadzera) {
        this.idMenadzera = idMenadzera;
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

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public int hashCode() {
        int hash = 3;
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
        final Menadzer other = (Menadzer) obj;
        if (this.idMenadzera != other.idMenadzera) {
            return false;
        }
        if (!Objects.equals(this.ime, other.ime)) {
            return false;
        }
        if (!Objects.equals(this.prezime, other.prezime)) {
            return false;
        }
        return Objects.equals(this.email, other.email);
    }

    @Override
    public String toString() {
        return  ime + " " + email;
    }

    @Override
    public String vratiNazivTabele() {
        return "menadzer";
    }

    @Override
    public List<ApstraktniDomenskiObjekat> vratiListu(ResultSet rs) throws Exception {
      List<ApstraktniDomenskiObjekat>lista=new ArrayList<>();
      while(rs.next()){
          int id=rs.getInt("menadzer.idMenadzera");
          String ime=rs.getString("menadzer.ime");
          String prezime=rs.getString("menadzer.prezime");
          String kontaktTel=rs.getString("menadzer.kontaktTel");
          String email=rs.getString("menadzer.email");
          Menadzer m=new Menadzer(id, ime, prezime, kontaktTel, email);
          lista.add(m);
      }
      return lista;
    }

    @Override
    public String vratiKoloneZaUbacivanje() {
        return "ime,prezime,kontaktTel,email";
    }

    @Override
    public String vratiVrednostiZaUbacivanje() {
         return "'" + ime + "','" + prezime + "','" + kontaktTel + "','" + email + "'";

    }

    @Override
    public String vratiPrimarniKljuc() {
        return "menadzer.idMenadzera="+idMenadzera;
    }

    

    @Override
    public String vratiVrednostiZaIzmenu() {
        return "ime='" + ime + "', prezime='" + prezime
            + "', kontaktTel='" + kontaktTel + "', email='" + email + "'";
    }

    @Override
    public void postaviGenerisaniKljuc(int id) {
        this.idMenadzera = id;
    }
    @Override
    public ApstraktniDomenskiObjekat vratiObjekatIzRs(ResultSet rs) throws Exception {
         Menadzer m = null;

    if (rs.next()) {
        int id = rs.getInt("menadzer.idMenadzera");
        String ime = rs.getString("menadzer.ime");
        String prezime = rs.getString("menadzer.prezime");
        String kontaktTel = rs.getString("menadzer.kontaktTel");
        String email = rs.getString("menadzer.email");

        m = new Menadzer(id, ime, prezime, kontaktTel, email);
    }

    return m;
    }
    
}
