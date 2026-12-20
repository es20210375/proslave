/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cordinator;

import controllers.GlavnaFormaController;
import controllers.LogInController;
import domen.Menadzer;
import forme.GlavnaForma;
import forme.LoginForma;

/**
 *
 * @author Emilija
 */
public class Cordinator {
    private static Cordinator instacne;
    private LogInController loginController;
    private GlavnaFormaController glavnaFormaController;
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
    
}
