/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package soperacije.domacinProslave;

import domen.DomacinProslave;
import java.util.ArrayList;
import java.util.List;
import soperacije.ApstraktnaGenerickaOperacija;

/**
 *
 * @author Emilija
 */
public class VratiSveDomacineProslavePoKriterijumuSO extends ApstraktnaGenerickaOperacija{
    List<DomacinProslave>lista=new ArrayList<>();
    @Override
    protected void preduslovi(Object param) throws Exception {
        
    }

    @Override
    protected void izvrsiOperaciju(Object objekat, String kljuc) throws Exception {
       String unos=(String) objekat;
       String [] niz=unos.split(" ");
       if(niz.length==1){
           lista=broker.getAll(new DomacinProslave(),"  JOIN nacinPlacanja ON domacinProslave.idNacinaPlacanja = nacinPlacanja.idNacinaPlacanja WHERE domacinProslave.ime= '"+niz[0]+"'");
       }else if(niz.length==2){
           lista=broker.getAll(new DomacinProslave(),"  JOIN nacinPlacanja ON domacinProslave.idNacinaPlacanja = nacinPlacanja.idNacinaPlacanja WHERE domacinProslave.ime= '"+niz[0]+"' AND "
                   + " domacinProslave.prezime= '"+niz[1]+"'");
       }
    }

    public List<DomacinProslave> getLista() {
        return lista;
    }
    
    
}
