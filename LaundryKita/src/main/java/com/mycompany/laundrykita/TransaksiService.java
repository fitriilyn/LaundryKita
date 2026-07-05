/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.laundrykita;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
/**
 *
 * @author hp
 */
public class TransaksiService {

    // Method untuk cetak nota menggunakan Character Stream
    public void cetakNota(String idTransaksi, String namaPelanggan, String paket, double totalBayar) {
        String fileName = "Nota_" + idTransaksi + ".txt";

        // Menggunakan try-with-resources agar stream otomatis ditutup
        try (FileWriter fw = new FileWriter(fileName);
             BufferedWriter bw = new BufferedWriter(fw)) {
            
            bw.write("========================================\n");
            bw.write("               LAUNDRY KITA             \n");
            bw.write("========================================\n");
            bw.write("ID Transaksi   : " + idTransaksi + "\n");
            bw.write("Nama Pelanggan : " + namaPelanggan + "\n");
            bw.write("Paket Laundry  : " + paket + "\n");
            bw.write("Total Bayar    : Rp " + totalBayar + "\n");
            bw.write("========================================\n");
            bw.write("          Terima Kasih Banyak!          \n");
            
            System.out.println("Nota berhasil dicetak ke file: " + fileName);
            
        } catch (IOException e) {
            System.err.println("Gagal mencetak nota: " + e.getMessage());
        }
    }
}
