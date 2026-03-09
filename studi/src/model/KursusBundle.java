/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

public class KursusBundle extends PaketKursus implements Perpanjang {
    public KursusBundle (double hargaDasar) throws DataKursusTidakValidException {
        super("Kursus Offline", hargaDasar);
    }
    
    @Override
    public double hitungTotalBiaya() {
        return hargaDasar + 150000;
    }
    
    @Override
    public void cetakInfoPerpanjang() {
        System.out.println("Perpanjang : Rp 300.000 untuk 30 hari tambahan");
    }
}

