/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cordinator;

import controllers.GlavnaFormaController;
import controllers.GostController;
import controllers.LogInController;
import controllers.PretragaBrisanjeDomacinaController;
import controllers.SacuvajDomacinaProslaveController;
import domen.DomacinProslave;
import domen.Menadzer;
import forme.GlavnaForma;
import forme.GostForma;
import forme.KreirajDomacinaProslaveForma;
import forme.LoginForma;
import forme.PretragaBrisanjeDomacinForma;

/**
 *
 * @author Emilija
 */
public class Cordinator {
    private static Cordinator instacne;
    private LogInController loginController;
    private GlavnaFormaController glavnaFormaController;
    private GostController gostController;
    private SacuvajDomacinaProslaveController sacuvajDomacinaProslaveController;
    private PretragaBrisanjeDomacinaController pretragaBrisanjeDomacinaController;
    Menadzer ulogovani;
    public static Cordinator getInstance(){
        if(instacne==null){
            instacne=new Cordinator();
        }return instacne;
    }
    private Cordinator() {
    }
    public void otvoriLogInFormu(){
        loginController=new LogInController(new LoginForma());
        loginController.otvoriFormu();
    }

    public LogInController getLoginController() {
        return loginController;
    }

    public GlavnaFormaController getGlavnaFormaController() {
        return glavnaFormaController;
    }

    public void otvoriGlavnuFormu(Menadzer men) {
        glavnaFormaController=new GlavnaFormaController(new GlavnaForma(),men);
        glavnaFormaController.otvoriFormu();
    }

    public Menadzer getUlogovani() {
        return ulogovani;
    }

    public void setUlogovani(Menadzer ulogovani) {
        this.ulogovani = ulogovani;
    }

    public void otvoriGostFormu() {
        gostController=new GostController(new GostForma(glavnaFormaController.getGf(),true));
        gostController.otvoriFormu();
    }

    public void otvoriKreirajDomacinaProslaveFormu(DomacinProslave zaMenjanje) {
        sacuvajDomacinaProslaveController=new SacuvajDomacinaProslaveController(new KreirajDomacinaProslaveForma(),zaMenjanje);
        sacuvajDomacinaProslaveController.otvoriFormu();
    }

    public void otvoriPretraguBrisanjeDomacinaFormu() {
        pretragaBrisanjeDomacinaController=new PretragaBrisanjeDomacinaController(new PretragaBrisanjeDomacinForma());
        pretragaBrisanjeDomacinaController.otvoriFormu();
    }

    public PretragaBrisanjeDomacinaController getPretragaBrisanjeDomacinaController() {
        return pretragaBrisanjeDomacinaController;
    }
    
}
