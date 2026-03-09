/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

public abstract class PaketKursus {
    protected String namaPaket;
    protected double hargaDasar;
    
    public PaketKursus(String namaPaket, double hargaDasar) throws DataKursusTidakValidException {
        if (hargaDasar <= 0) {
            throw new DataKursusTidakValidException("Harga dasar harus lebih dari 0!");
        }
        this.namaPaket = namaPaket;
        this.hargaDasar = hargaDasar;
    }
    public abstract double hitungTotalBiaya();
    public String getNamaPaket() { return namaPaket; }
}
