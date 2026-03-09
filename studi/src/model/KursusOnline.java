/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

public class KursusOnline extends PaketKursus {
    public KursusOnline(double hargaDasar) throws DataKursusTidakValidException {
        super ("Kursus Online", hargaDasar);
    }
    
    @Override
    public double hitungTotalBiaya(){
        return hargaDasar;
    }
}
