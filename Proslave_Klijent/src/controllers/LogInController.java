/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controllers;

import cordinator.Cordinator;
import domen.Menadzer;
import forme.LoginForma;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import komunikacija.Komunikacija;
import komunikacija.Odgovor;

/**
 *
 * @author Emilija
 */
public class LogInController {
private final LoginForma lf;

    public LogInController(LoginForma lf) {
        this.lf = lf;
        addActionLisenners();
    }

    public void otvoriFormu() {
        lf.setVisible(true);
    }

    private void addActionLisenners() {
       lf.AddActionLisener(new ActionListener() {
           @Override
           public void actionPerformed(ActionEvent e) {
               logIn(e);
           }

           private void logIn(ActionEvent e) {
               String ime=lf.getjTextFieldName().getText().trim();
               String email=lf.getjTextFieldEmail().getText().trim();
               Komunikacija.getInstance().komunikacija();
               Menadzer ulogovani=Komunikacija.getInstance().logIn(ime,email);
               System.out.println("Poredjenje za if ime primljeno "+ulogovani.getIme()+" ime uneto "+ime+" email primljen "+ulogovani.getEmail()
               +" email unet "+email);
               if(ulogovani.getEmail().equals(email)&&ulogovani.getIme().equals(ime)){
                    Cordinator.getInstance().otvoriGlavnuFormu(ulogovani);
                    Cordinator.getInstance().setUlogovani(ulogovani);
                    lf.dispose();
               }
           }
       });
    }

    


  
    
}
