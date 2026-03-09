/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

public class Peserta {
    private String idPeserta;
    private String nama;
    private String nomorTelepon;
    private static int counter = 1;
    
    public Peserta (String nama, String nomerTelepon) {
        this.idPeserta = String.format("P%03d", counter++);
        this.nama = nama;
        this.nomorTelepon = nomorTelepon;
    }
    
    public String getNama() { return nama; }
}