/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package forme;

import domen.Gost;
import java.util.ArrayList;
import java.util.List;

import javax.swing.table.AbstractTableModel;

/**
 *
 * @author Emilija
 */
public class TabelaSviGosti extends AbstractTableModel{
    List<Gost>lista=new ArrayList<>();
    String []kolone={"Ime","Prezime","Kontakt telefon"};
    public TabelaSviGosti(List<Gost>lista) {
        this.lista=lista;
    }
    
    @Override
    public int getRowCount() {
       return lista.size();
    }

    @Override
    public int getColumnCount() {
         return kolone.length;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
         Gost gost=lista.get(rowIndex);
         switch (columnIndex) {
            case 0:
             return gost.getIme();
            case 1:
                return gost.getPrezime();
            case 2:
                return gost.getKontaktTel();
                
            default:
                throw new AssertionError();
        }
    }
    @Override
    public String getColumnName(int column) {
        return kolone[column];
    }

    public List<Gost> getLista() {
        return lista;
    }
    
}
