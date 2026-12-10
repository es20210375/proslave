/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package komunikacija;

import java.io.IOException;
import java.net.Socket;

/**
 *
 * @author Emilija
 */
public class Komunikacija {
     private Socket socket;
    private static Komunikacija instance;
    private Posiljalac posiljalac;
    private Primalac primalac;
    private Komunikacija() {
    }
    public static Komunikacija getInstance(){
        if(instance==null){
            instance=new Komunikacija();
        }return instance;
    }
    public void komunikacija(){
        try {
            socket=new Socket("localhost",9000);
            posiljalac=new Posiljalac(socket);
            primalac=new Primalac(socket);
        } catch (IOException ex) {
            System.out.println("Server nije povezan");
            ex.printStackTrace();
            
        }
        
    }
}
