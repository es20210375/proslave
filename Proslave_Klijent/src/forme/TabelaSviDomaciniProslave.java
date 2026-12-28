/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package forme;


import domen.DomacinProslave;
import domen.Gost;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author Emilija
 */
public class TabelaSviDomaciniProslave extends AbstractTableModel {
    List<DomacinProslave>lista=new ArrayList<>();
    String []kolone={"Ime","Prezime","Kontakt telefon","Nacin Placanja"};
    public TabelaSviDomaciniProslave(List<DomacinProslave>lista) {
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
         DomacinProslave domacin=lista.get(rowIndex);
         switch (columnIndex) {
            case 0:
             return domacin.getIme();
            case 1:
                return domacin.getPrezime();
            case 2:
                return domacin.getKontaktTel();
            case 3:
                return domacin.getNacinPlacanja().getNaziv();
            default:
                throw new AssertionError();
        }
    }
    @Override
    public String getColumnName(int column) {
        return kolone[column];
    }

    public List<DomacinProslave> getLista() {
        return lista;
    }
}
