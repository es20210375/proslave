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
public class NacinPlacanja implements ApstraktniDomenskiObjekat{
    private int idNacinaPlacanja;
    private String naziv;

    public NacinPlacanja() {
    }

    public NacinPlacanja(int idNacinaPlacanja, String naziv) {
        this.idNacinaPlacanja = idNacinaPlacanja;
        this.naziv = naziv;
    }

    public int getIdNacinaPlacanja() {
        return idNacinaPlacanja;
    }

    public void setIdNacinaPlacanja(int idNacinaPlacanja) {
        this.idNacinaPlacanja = idNacinaPlacanja;
    }

    public String getNaziv() {
        return naziv;
    }

    public void setNaziv(String naziv) {
        this.naziv = naziv;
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
        final NacinPlacanja other = (NacinPlacanja) obj;
        if (this.idNacinaPlacanja != other.idNacinaPlacanja) {
            return false;
        }
        return Objects.equals(this.naziv, other.naziv);
    }

    @Override
    public String toString() {
        return naziv;
    }

    @Override
    public String vratiNazivTabele() {
        return "nacinplacanja";
    }

    @Override
    public List<ApstraktniDomenskiObjekat> vratiListu(ResultSet rs) throws Exception {
        List<ApstraktniDomenskiObjekat>lista=new ArrayList<>();
      while(rs.next()){
          int id=rs.getInt("nacinplacanja.idNacinaPlacanja");
          String naziv=rs.getString("nacinplacanja.naziv");
          NacinPlacanja np=new NacinPlacanja(id, naziv);
          lista.add(np);
                 
      }
      return lista;
    }

    @Override
    public String vratiKoloneZaUbacivanje() {
        return "naziv";
    }

    @Override
    public String vratiVrednostiZaUbacivanje() {
        return "'"+naziv+"'";
    }

    @Override
    public String vratiPrimarniKljuc() {
        return "nacinplacanja.idNacinaPlacanja="+idNacinaPlacanja;
    }

    @Override
    public ApstraktniDomenskiObjekat vratiObjekatIzRs(ResultSet rs) throws Exception {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public String vratiVrednostiZaIzmenu() {
        return "naziv='"+naziv+"'";
    }

    @Override
    public void postaviGenerisaniKljuc(int id) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
}
