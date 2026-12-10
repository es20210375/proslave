/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package domen;

import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Objects;

/**
 *
 * @author Emilija
 */
public class Rezervacija implements ApstraktniDomenskiObjekat{
    Proslava proslava;
    private int idRezervacije;
    private int brojStola;
    Date vremeDolaska;
    private boolean dosao;
    Gost gost;

    public Rezervacija() {
    }

    public Rezervacija(Proslava proslava, int idRezervacije, int brojStola, Date vremeDolaska, boolean dosao, Gost gost) {
        this.proslava = proslava;
        this.idRezervacije = idRezervacije;
        this.brojStola = brojStola;
        this.vremeDolaska = vremeDolaska;
        this.dosao = dosao;
        this.gost = gost;
    }

    public Proslava getProslava() {
        return proslava;
    }

    public void setProslava(Proslava proslava) {
        this.proslava = proslava;
    }

    public int getIdRezervacije() {
        return idRezervacije;
    }

    public void setIdRezervacije(int idRezervacije) {
        this.idRezervacije = idRezervacije;
    }

    public int getBrojStola() {
        return brojStola;
    }

    public void setBrojStola(int brojStola) {
        this.brojStola = brojStola;
    }

    public Date getVremeDolaska() {
        return vremeDolaska;
    }

    public void setVremeDolaska(Date vremeDolaska) {
        this.vremeDolaska = vremeDolaska;
    }

    public boolean isDosao() {
        return dosao;
    }

    public void setDosao(boolean dosao) {
        this.dosao = dosao;
    }

    public Gost getGost() {
        return gost;
    }

    public void setGost(Gost gost) {
        this.gost = gost;
    }

    @Override
    public int hashCode() {
        int hash = 5;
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
        final Rezervacija other = (Rezervacija) obj;
        if (this.idRezervacije != other.idRezervacije) {
            return false;
        }
        return Objects.equals(this.proslava, other.proslava);
    }

    @Override
    public String toString() {
        return  brojStola + " " + vremeDolaska + " " + gost;
    }

    @Override
    public String vratiNazivTabele() {
       return "rezervacija";
    }

    @Override
    public List<ApstraktniDomenskiObjekat> vratiListu(ResultSet rs) throws Exception {
          List<ApstraktniDomenskiObjekat> lista = new ArrayList<>();

    while (rs.next()) {

        int idRezervacije = rs.getInt("rezervacija.idRezervacije");
        int idProslave = rs.getInt("proslava.idProslave");

        Proslava p = new Proslava();
        p.setIdProslave(idProslave);

        int idGosta = rs.getInt("gost.idGosta");

        Gost g = new Gost();
        g.setIdGosta(idGosta);
        g.setIme(rs.getString("gost.ime"));
        g.setPrezime(rs.getString("gost.prezime"));
        g.setKontaktTel(rs.getString("gost.kontaktTel"));

        java.sql.Date sqlDatum = rs.getDate("rezervacija.vremeDolaska");
        Date datumDolaska = null;

        if (sqlDatum != null) {
            datumDolaska = new Date(sqlDatum.getTime());
        }

        Rezervacija r = new Rezervacija(
                p,
                idRezervacije,
                rs.getInt("rezervacija.brojStola"),
                datumDolaska,
                rs.getBoolean("rezervacija.dosao"),
                g
        );

        lista.add(r);
    }

    return lista;
    }

    @Override
    public String vratiKoloneZaUbacivanje() {
        return "idProslave,brojStola,vremeDolaska,dosao,idGosta";
    }

    @Override
    public String vratiVrednostiZaUbacivanje() {
        java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("yyyy-MM-dd");
    String datum = sdf.format(vremeDolaska);

    return proslava.getIdProslave() + ","
           +brojStola+","
            + "'" + datum + "',"
            +  (dosao ? 1 : 0) + ","+gost.getIdGosta();
    }

    @Override
    public String vratiPrimarniKljuc() {
       return "idProslave=" + proslava.getIdProslave() + " AND idRezervacije=" + idRezervacije;
    }

    @Override
    public ApstraktniDomenskiObjekat vratiObjekatIzRs(ResultSet rs) throws Exception {
        Rezervacija r = null;

    while (rs.next()) {

        int idRezervacije = rs.getInt("rezervacija.idRezervacije");
        int idProslave = rs.getInt("proslava.idProslave");

        Proslava p = new Proslava();
        p.setIdProslave(idProslave);

        int idGosta = rs.getInt("gost.idGosta");

        Gost g = new Gost();
        g.setIdGosta(idGosta);
        g.setIme(rs.getString("gost.ime"));
        g.setPrezime(rs.getString("gost.prezime"));
        g.setKontaktTel(rs.getString("gost.kontaktTel"));

        java.sql.Date sqlDatum = rs.getDate("rezervacija.vremeDolaska");
        Date datumDolaska = null;

        if (sqlDatum != null) {
            datumDolaska = new Date(sqlDatum.getTime());
        }

        r = new Rezervacija(
                p,
                idRezervacije,
                rs.getInt("rezervacija.brojStola"),
                datumDolaska,
                rs.getBoolean("rezervacija.dosao"),
                g
        );

        break;
    }

    return r;
    }

    @Override
    public String vratiVrednostiZaIzmenu() {
        java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("yyyy-MM-dd");
    String datum = sdf.format(vremeDolaska);

    return "idProslave=" + proslava.getIdProslave() + ", "
            + "brojStola=" + brojStola+ ", "
            + "vremeDolaska='" + datum + "', "
            + "dosao=" + (dosao ? 1 : 0) + ", "
            + "idGosta=" + gost.getIdGosta();
    }

    @Override
    public void postaviGenerisaniKljuc(int id) {
       this.idRezervacije = id;
    }
    
}
