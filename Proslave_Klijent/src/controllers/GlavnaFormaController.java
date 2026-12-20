/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controllers;

import domen.Menadzer;
import forme.GlavnaForma;

/**
 *
 * @author Emilija
 */
public class GlavnaFormaController {
    GlavnaForma gf;
    Menadzer ulogovani;

    public GlavnaFormaController(GlavnaForma gf,Menadzer men) {
        this.gf = gf;
        ulogovani=men;
    }

    public void otvoriFormu() {
        gf.setVisible(true);
    }
    
}
