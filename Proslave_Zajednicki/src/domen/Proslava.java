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
public class Proslava implements ApstraktniDomenskiObjekat{
    private int idProslave;
    private String naziv;
    Date datumOdrzavanja;
    private int brojDoslih;
    private int cenaPoGostu;
    private int ukupnaCena;
    private int brojLjudiZaStolom;
    Menadzer menadzer;
    DomacinProslave domacin;
    List<Rezervacija>listaRezervacija=new ArrayList<>();

    public Proslava() {
    }

    public Proslava(int idProslave, String naziv, Date datumOdrzavanja, int brojDoslih, int cenaPoGostu, int ukupnaCena, int brojLjudiZaStolom, Menadzer menadzer, DomacinProslave domacin) {
        this.idProslave = idProslave;
        this.naziv = naziv;
        this.datumOdrzavanja = datumOdrzavanja;
        this.brojDoslih = brojDoslih;
        this.cenaPoGostu = cenaPoGostu;
        this.ukupnaCena = ukupnaCena;
        this.brojLjudiZaStolom = brojLjudiZaStolom;
        this.menadzer = menadzer;
        this.domacin = domacin;
    }

    public int getIdProslave() {
        return idProslave;
    }

    public void setIdProslave(int idProslave) {
        this.idProslave = idProslave;
    }

    public String getNaziv() {
        return naziv;
    }

    public void setNaziv(String naziv) {
        this.naziv = naziv;
    }

    public Date getDatumOdrzavanja() {
        return datumOdrzavanja;
    }

    public void setDatumOdrzavanja(Date datumOdrzavanja) {
        this.datumOdrzavanja = datumOdrzavanja;
    }

    public int getBrojDoslih() {
        return brojDoslih;
    }

    public void setBrojDoslih(int brojDoslih) {
        this.brojDoslih = brojDoslih;
    }

    public int getCenaPoGostu() {
        return cenaPoGostu;
    }

    public void setCenaPoGostu(int cenaPoGostu) {
        this.cenaPoGostu = cenaPoGostu;
    }

    public int getUkupnaCena() {
        return ukupnaCena;
    }

    public void setUkupnaCena(int ukupnaCena) {
        this.ukupnaCena = ukupnaCena;
    }

    public int getBrojLjudiZaStolom() {
        return brojLjudiZaStolom;
    }

    public void setBrojLjudiZaStolom(int brojLjudiZaStolom) {
        this.brojLjudiZaStolom = brojLjudiZaStolom;
    }

    public Menadzer getMenadzer() {
        return menadzer;
    }

    public void setMenadzer(Menadzer menadzer) {
        this.menadzer = menadzer;
    }

    public DomacinProslave getDomacin() {
        return domacin;
    }

    public void setDomacin(DomacinProslave domacin) {
        this.domacin = domacin;
    }

    public List<Rezervacija> getListaRezervacija() {
        return listaRezervacija;
    }

    public void setListaRezervacija(List<Rezervacija> listaRezervacija) {
        this.listaRezervacija = listaRezervacija;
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
        final Proslava other = (Proslava) obj;
        if (this.idProslave != other.idProslave) {
            return false;
        }
        return Objects.equals(this.datumOdrzavanja, other.datumOdrzavanja);
    }

    @Override
    public String toString() {
        return  naziv + " " + datumOdrzavanja + " " + brojDoslih + "" + cenaPoGostu +"" + ukupnaCena + " " + brojLjudiZaStolom + "" + menadzer + "" + domacin;
    }

    @Override
    public String vratiNazivTabele() {
       return "proslava";
    }

    @Override
    public List<ApstraktniDomenskiObjekat> vratiListu(ResultSet rs) throws Exception {
         List<ApstraktniDomenskiObjekat> lista = new ArrayList<>();
    List<Proslava> proslave = new ArrayList<>();

    while (rs.next()) {

        int idProslave = rs.getInt("proslava.idProslave");

        Proslava p = null;

        for (Proslava postojeca : proslave) {
            if (postojeca.getIdProslave() == idProslave) {
                p = postojeca;
                break;
            }
        }

        if (p == null) {

            Date datumOdrzavanja = new Date(
                    rs.getDate("proslava.datumOdrzavanja").getTime()
            );

            Menadzer m = new Menadzer(
                    rs.getInt("menadzer.idMenadzera"),
                    rs.getString("menadzer.ime"),
                    rs.getString("menadzer.prezime"),
                    rs.getString("menadzer.kontaktTel"),
                    rs.getString("menadzer.email")
            );

            NacinPlacanja np = new NacinPlacanja(
                    rs.getInt("nacinPlacanja.idNacinaPlacanja"),
                    rs.getString("nacinPlacanja.naziv")
            );

            DomacinProslave d = new DomacinProslave(
                    rs.getInt("domacinProslave.idDomacina"),
                    rs.getString("domacinProslave.ime"),
                    rs.getString("domacinProslave.prezime"),
                    rs.getString("domacinProslave.kontaktTel"),
                    np
            );

            p = new Proslava(
                    idProslave,
                    rs.getString("proslava.naziv"),
                    datumOdrzavanja,
                    rs.getInt("proslava.brojDoslih"),
                    rs.getInt("proslava.cenaPoGostu"),
                    rs.getInt("proslava.ukupnaCena"),
                    rs.getInt("proslava.brojLjudiZaStolom"),
                    m,
                    d
            );

            p.setListaRezervacija(new ArrayList<>());

            proslave.add(p);
            lista.add(p);
        }

        int idRez = rs.getInt("rezervacija.idRez");

        if (!rs.wasNull()) {

            boolean postoji = false;

            for (Rezervacija postojeca : p.getListaRezervacija()) {
                if (postojeca.getIdRezervacije()== idRez) {
                    postoji = true;
                    break;
                }
            }

            if (!postoji) {

                Rezervacija r = new Rezervacija();

                r.setIdRezervacije(idRez);
                r.setProslava(p);
                r.setBrojStola(rs.getInt("rezervacija.brojStola"));

                java.sql.Date sqlDatum = rs.getDate("rezervacija.vremeDolaska");

                if (sqlDatum != null) {
                    r.setVremeDolaska(new Date(sqlDatum.getTime()));
                }

                r.setDosao(rs.getBoolean("rezervacija.dosao"));

                Gost g = new Gost(
                        rs.getInt("gost.idGosta"),
                        rs.getString("gost.ime"),
                        rs.getString("gost.prezime"),
                        rs.getString("gost.kontaktTel")
                );

                r.setGost(g);

                p.getListaRezervacija().add(r);
            }
        }
    }

    return lista;
    }

    @Override
    public String vratiKoloneZaUbacivanje() {
      return "naziv,datumOdrzavanja,brojDoslih,cenaPoGostu,ukupnaCena,brojLjudiZaStolom,"
              + "idMenadzera,idDomacina";
    }

    @Override
    public String vratiVrednostiZaUbacivanje() {
        java.sql.Date sqlDatumOdrzavanja = new java.sql.Date(datumOdrzavanja.getTime());

       

        return "'"+naziv+ "','" + sqlDatumOdrzavanja + "'," + brojDoslih + "," + cenaPoGostu + ","
                + ukupnaCena + "," + brojLjudiZaStolom + ","+menadzer.getIdMenadzera()+","+domacin.getIdDomacina();
    }

    @Override
    public String vratiPrimarniKljuc() {
       return "proslava.idProslave"+idProslave;
    }

    @Override
    public ApstraktniDomenskiObjekat vratiObjekatIzRs(ResultSet rs) throws Exception {
        Proslava p = null;

    List<Rezervacija> rezervacije = new ArrayList<>();

    while (rs.next()) {

        if (p == null) {

            int idProslave = rs.getInt("proslava.idProslave");

            Date datumOdrzavanja = new Date(
                    rs.getDate("proslava.datumOdrzavanja").getTime()
            );

            Menadzer m = new Menadzer(
                    rs.getInt("menadzer.idMenadzera"),
                    rs.getString("menadzer.ime"),
                    rs.getString("menadzer.prezime"),
                    rs.getString("menadzer.kontaktTel"),
                    rs.getString("menadzer.email")
            );

            NacinPlacanja np = new NacinPlacanja(
                    rs.getInt("nacinPlacanja.idNacinaPlacanja"),
                    rs.getString("nacinPlacanja.naziv")
            );

            DomacinProslave d = new DomacinProslave(
                    rs.getInt("domacinProslave.idDomacina"),
                    rs.getString("domacinProslave.ime"),
                    rs.getString("domacinProslave.prezime"),
                    rs.getString("domacinProslave.kontaktTel"),
                    np
            );

            p = new Proslava(
                    idProslave,
                    rs.getString("proslava.naziv"),
                    datumOdrzavanja,
                    rs.getInt("proslava.brojDoslih"),
                    rs.getInt("proslava.cenaPoGostu"),
                    rs.getInt("proslava.ukupnaCena"),
                    rs.getInt("proslava.brojLjudiZaStolom"),
                    m,
                    d
            );
        }

        int idRez = rs.getInt("rezervacija.idRez");

        if (!rs.wasNull()) {

            boolean postoji = false;

            for (Rezervacija postojeca : rezervacije) {
                if (postojeca.getIdRezervacije()== idRez) {
                    postoji = true;
                    break;
                }
            }

            if (!postoji) {

                Rezervacija r = new Rezervacija();

                r.setIdRezervacije(idRez);
                r.setProslava(p);
                r.setBrojStola(rs.getInt("rezervacija.brojStola"));

                java.sql.Date sqlDatum = rs.getDate("rezervacija.vremeDolaska");

                if (sqlDatum != null) {
                    r.setVremeDolaska(new Date(sqlDatum.getTime()));
                }

                r.setDosao(rs.getBoolean("rezervacija.dosao"));

                Gost g = new Gost(
                        rs.getInt("gost.idGosta"),
                        rs.getString("gost.ime"),
                        rs.getString("gost.prezime"),
                        rs.getString("gost.kontaktTel")
                );

                r.setGost(g);

                rezervacije.add(r);
            }
        }
    }

    if (p != null) {
        p.setListaRezervacija(rezervacije);
    }

    return p;
    }

    @Override
    public String vratiVrednostiZaIzmenu() {
       java.sql.Date sqlDatumOdrzavanja = new java.sql.Date(datumOdrzavanja.getTime());

       

        return "naziv='"+naziv+ "', datumOdrzavanja='" + sqlDatumOdrzavanja + "', brojDoslih=" + brojDoslih + ", cenaPoGostu=" + cenaPoGostu + ", ukupnaCena="
                + ukupnaCena + ", brojLjudiZaStolom=" + brojLjudiZaStolom + ", idMenadzera="+menadzer.getIdMenadzera()+", idDomacina="+domacin.getIdDomacina();
    }

    @Override
    public void postaviGenerisaniKljuc(int id) {
        this.idProslave = id;
    }
    
    
    
    
    
    
}
