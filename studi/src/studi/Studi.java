/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package studi;

import model.*;
import java.util.ArrayList;
import java.util.Scanner;

public class Studi {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ArrayList<Peserta> listPeserta = new ArrayList<>();
        ArrayList<PaketKursus> listPaket = new ArrayList<>();
        int menu;
        
        do {
            System.out.println("\n=== SISTEM KURSUS - StudiKita ===");
            System.out.println("1. Tambah Peserta");
            System.out.println("2. Keluar");
            System.out.println("Pilih menu: ");
            menu = input.nextInt();
            input.nextLine();
            
            if (menu == 1) {
                System.out.println("\n --- Data Peserta ---");
                System.out.println("Nama           : ");
                String nama = input.nextLine();
                System.out.println("Nomor Telepon  : ");
                String telp = input.nextLine();
                
                if (!telp.matches("[0-9]+")) {
                    System.out.println("[ERROR] Nomor telepon hanya boleh berisi angka!");
                    continue;
                }
                System.out.println("\n --- Data Paket ---");
                System.out.println("Harga Kursus : ");
                double harga = input.nextDouble();
                
                System.out.println("Jenis Paket (1. Online / 2. Offline / 3. Bundle) : ");
                int jenis = input.nextInt();
                
                try {
                    PaketKursus paket;
                    if (jenis == 1) {
                        paket = new KursusOnline(harga);
//                    } if (jenis == 2) {
//                        paket = new KursusOffline(harga);
                    } else {
                        paket = new KursusOffline(harga);
                    }
//                    } else {
//                        paket = new KursusBundle(harga);
//                    }
                    
                    listPeserta.add(new Peserta(nama, telp));
                    listPaket.add(paket);
                    System.out.println("[OK] Peserta berhasil didaftarkan!");
                } catch (DataKursusTidakValidException e) {
                    System.out.println("[ERROR] " + e.getMessage());
                }
            }
        } while (menu !=2);
        
        System.out.println("\n========== REKAP PESANAN ==========");
        for (int i = 0; i < listPeserta.size(); i++) {
            Peserta p = listPeserta.get(i);
            PaketKursus pk = listPaket.get(i);
            
            System.out.println("Peserta    : " + p.getNama());
            System.out.println("Paket      : " + pk.getNamaPaket());
            System.out.println("Total      : " + pk.hitungTotalBiaya());
//            System.out.println("Total      : Rp %,.0f\n"), pk.hitungTotalBiaya());
            
            System.out.println("Perpanjang : ");
            if (pk instanceof KursusOffline) {
                ((KursusOffline) pk).cetakInfoPerpanjang();
//            } if  (pk instanceof KususBundle {
//                ((KursusBundle) pk).cetakInfoPerpanjang();
            } else {
                System.out.println("-");
            }
            System.out.println("------------------------------------------");
        }
        System.out.println("========================================");
    }
    
}
