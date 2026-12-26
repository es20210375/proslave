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
public class Gost implements ApstraktniDomenskiObjekat{
    private int idGosta;
    private String ime;
    private String prezime;
    private String kontaktTel;

    public Gost() {
    }

    public Gost(int idGosta, String ime, String prezime, String kontaktTel) {
        this.idGosta = idGosta;
        this.ime = ime;
        this.prezime = prezime;
        this.kontaktTel = kontaktTel;
    }

    public int getIdGosta() {
        return idGosta;
    }

    public void setIdGosta(int idGosta) {
        this.idGosta = idGosta;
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
        final Gost other = (Gost) obj;
        if (this.idGosta != other.idGosta) {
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
        return  ime + " " + prezime + " " + kontaktTel;
    }

    @Override
    public String vratiNazivTabele() {
        return "gost";
    }

    @Override
    public List<ApstraktniDomenskiObjekat> vratiListu(ResultSet rs) throws Exception {
       List<ApstraktniDomenskiObjekat>lista=new ArrayList<>();
      while(rs.next()){
          int id=rs.getInt("gost.idGosta");
          String ime=rs.getString("gost.ime");
          String prezime=rs.getString("gost.prezime");
          
         String kontaktTel=rs.getString("gost.kontaktTel");
          Gost g=new Gost(id, ime, prezime, kontaktTel);
          lista.add(g);
      }
      return lista;
    }

    @Override
    public String vratiKoloneZaUbacivanje() {
        return "ime,prezime,kontaktTel";
    }

    @Override
    public String vratiVrednostiZaUbacivanje() {
        return "'" + ime + "','" + prezime + "','"+kontaktTel+"'";
    }

    @Override
    public String vratiPrimarniKljuc() {
        return "gost.idGosta="+idGosta;
    }

    @Override
    public ApstraktniDomenskiObjekat vratiObjekatIzRs(ResultSet rs) throws Exception {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public String vratiVrednostiZaIzmenu() {
       return "ime='" + ime + "', prezime='" + prezime + "', kontaktTel='"+kontaktTel+"'";
    }

    @Override
    public void postaviGenerisaniKljuc(int id) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
    
}
