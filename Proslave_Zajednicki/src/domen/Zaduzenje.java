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
public class Zaduzenje implements ApstraktniDomenskiObjekat{
    private int idZaduzenja;
    private String naziv;
    private String opis;

    public Zaduzenje() {
    }

    public Zaduzenje(int idZaduzenja, String naziv, String opis) {
        this.idZaduzenja = idZaduzenja;
        this.naziv = naziv;
        this.opis = opis;
    }

    public int getIdZaduzenja() {
        return idZaduzenja;
    }

    public void setIdZaduzenja(int idZaduzenja) {
        this.idZaduzenja = idZaduzenja;
    }

    public String getNaziv() {
        return naziv;
    }

    public void setNaziv(String naziv) {
        this.naziv = naziv;
    }

    public String getOpis() {
        return opis;
    }

    public void setOpis(String opis) {
        this.opis = opis;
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
        final Zaduzenje other = (Zaduzenje) obj;
        if (this.idZaduzenja != other.idZaduzenja) {
            return false;
        }
        return Objects.equals(this.naziv, other.naziv);
    }

    @Override
    public String toString() {
        return  naziv + "" + opis;
    }

    @Override
    public String vratiNazivTabele() {
       return "zaduzenje";
    }

    @Override
    public List<ApstraktniDomenskiObjekat> vratiListu(ResultSet rs) throws Exception {
        List<ApstraktniDomenskiObjekat>lista=new ArrayList<>();
        while(rs.next()){
            int id=rs.getInt("zaduzenje.idZaduzenja");
            String naziv=rs.getString("zaduzenje.naziv");
            String opis=rs.getString("zaduzenje.opis");
            Zaduzenje z=new Zaduzenje(id, naziv, opis);
            lista.add(z);
        }
        return lista;
    }

    @Override
    public String vratiKoloneZaUbacivanje() {
        return "naziv,opis";
    }

    @Override
    public String vratiVrednostiZaUbacivanje() {
        return "'"+naziv+"','"+opis+"'";
    }

    @Override
    public String vratiPrimarniKljuc() {
       return "zaduzenje.idZaduzenja";
    }

    @Override
    public ApstraktniDomenskiObjekat vratiObjekatIzRs(ResultSet rs) throws Exception {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public String vratiVrednostiZaIzmenu() {
        return "naziv='"+naziv+"', opis='"+opis+"'";
    }

    @Override
    public void postaviGenerisaniKljuc(int id) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
}
