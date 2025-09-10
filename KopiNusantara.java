/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.kopi;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author fachr
 */
public class KopiNusantara {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        ArrayList<String> namaKopi = new ArrayList<>();
        ArrayList<String> asalKopi = new ArrayList<>();
        ArrayList<String> jenisKopi = new ArrayList<>();
        ArrayList<String> tingkatAsam = new ArrayList<>();
        ArrayList<String> aromaKopi = new ArrayList<>();

        // Data default (7 kopi)
        namaKopi.add("Kopi Gayo");
        asalKopi.add("Aceh");
        jenisKopi.add("Arabika");
        tingkatAsam.add("Sedang");
        aromaKopi.add("Floral");

        namaKopi.add("Kopi Toraja");
        asalKopi.add("Sulawesi");
        jenisKopi.add("Arabika");
        tingkatAsam.add("Tinggi");
        aromaKopi.add("Earthy");

        namaKopi.add("Kopi Kintamani");
        asalKopi.add("Bali");
        jenisKopi.add("Arabika");
        tingkatAsam.add("Tinggi");
        aromaKopi.add("Fruity");

        namaKopi.add("Kopi Sidikalang");
        asalKopi.add("Sumatera Utara");
        jenisKopi.add("Robusta");
        tingkatAsam.add("Rendah");
        aromaKopi.add("Cokelat");

        namaKopi.add("Kopi Mandailing");
        asalKopi.add("Sumatera Utara");
        jenisKopi.add("Arabika");
        tingkatAsam.add("Sedang");
        aromaKopi.add("Nutty");

        namaKopi.add("Kopi Bajawa");
        asalKopi.add("Flores");
        jenisKopi.add("Arabika");
        tingkatAsam.add("Tinggi");
        aromaKopi.add("Spicy");

        namaKopi.add("Kopi Wamena");
        asalKopi.add("Papua");
        jenisKopi.add("Arabika");
        tingkatAsam.add("Sedang");
        aromaKopi.add("Honey");

        int salahInput = 0; // menghitung salah input

        while (true) {
            System.out.println("\n============      KataKopi      =============");
            System.out.println("Selamat Datang Di KataKopiii");
            System.out.println("Ini Dia Fitur-Fitur Yang Ada Di KataKopiii");
            System.out.println("1. Tambah Kopi");
            System.out.println("2. Lihat Daftar Kopi");
            System.out.println("3. Ubah Data Kopi");
            System.out.println("4. Keluar");
            System.out.print("Pilih menu: ");
            int pilih = input.nextInt();
            input.nextLine();

            switch (pilih) {
                case 1: // Tambah Kopi
                    String nama, asal, jenis, asam, aroma;

                    do {
                        System.out.print("Masukkan nama kopinya yaa: ");
                        nama = input.nextLine().trim();
                    } while (nama.isEmpty());
                    namaKopi.add(nama);

                    do {
                        System.out.print("Asal Kopinya Darimana Nihh: ");
                        asal = input.nextLine().trim();
                    } while (asal.isEmpty());
                    asalKopi.add(asal);

                    do {
                        System.out.print("Jenis Kopinya apaa (Arabika/Robusta/Liberika): ");
                        jenis = input.nextLine().trim();
                    } while (jenis.isEmpty());
                    jenisKopi.add(jenis);

                    do {
                        System.out.print("Tingkat Keasamannya Gimana? (Rendah/Sedang/Tinggi): ");
                        asam = input.nextLine().trim();
                    } while (asam.isEmpty());
                    tingkatAsam.add(asam);

                    do {
                        System.out.print("Kopi ini aroma dominannya gimana? : ");
                        aroma = input.nextLine().trim();
                    } while (aroma.isEmpty());
                    aromaKopi.add(aroma);

                    System.out.println("Yeayy Kamu Berhasil Nambah Kopi Baru Di Katakopiii");
                    salahInput = 0;
                    break;

                case 2: // Lihat Kopi
                    System.out.println("\n==== Daftar KataKopi ====");
                     System.out.println("\nIni Adalah Daftar Kopi Yang Ada Di Katakopiii");
                      System.out.println("\nKamu Mau Tau Tentang Kopi Apa Nihhh??");
                       System.out.println("\n     ");
                    if (namaKopi.isEmpty()) {
                        System.out.println("Data kopi masih kosong");
                    } else {
                        System.out.println("================================== DAFTAR KOPI ==================================");
                        for (int i = 0; i < namaKopi.size(); i++) {
                            System.out.println((i+1) + ". " + namaKopi.get(i) +
                                    "\n   Asal       : " + asalKopi.get(i) +
                                    "\n   Jenis      : " + jenisKopi.get(i) +
                                    "\n   Keasaman   : " + tingkatAsam.get(i) +
                                    "\n   Aroma      : " + aromaKopi.get(i));
                            System.out.println("-------------------------------------------------------------------------------");
                        }
                    }
                    salahInput = 0;
                    break;

                case 3: // Ubah Kopi
                    System.out.print("Pilih nomor kopi yang ingin kamu ubah: ");
                    int ubah = input.nextInt(); input.nextLine();
                    if (ubah > 0 && ubah <= namaKopi.size()) {
                        do {
                            System.out.print("Nama baru: ");
                            nama = input.nextLine().trim();
                        } while (nama.isEmpty());
                        namaKopi.set(ubah-1, nama);

                        do {
                            System.out.print("Asal baru: ");
                            asal = input.nextLine().trim();
                        } while (asal.isEmpty());
                        asalKopi.set(ubah-1, asal);

                        do {
                            System.out.print("Jenis baru: ");
                            jenis = input.nextLine().trim();
                        } while (jenis.isEmpty());
                        jenisKopi.set(ubah-1, jenis);

                        do {
                            System.out.print("Keasaman baru: ");
                            asam = input.nextLine().trim();
                        } while (asam.isEmpty());
                        tingkatAsam.set(ubah-1, asam);

                        do {
                            System.out.print("Aroma baru: ");
                            aroma = input.nextLine().trim();
                        } while (aroma.isEmpty());
                        aromaKopi.set(ubah-1, aroma);

                        System.out.println("Yeayy Kamu Berhasil Ubah Data Kopi Ini");
                    } else {
                        System.out.println("Nomor yang dimasukkan tidak valid");
                    }
                    salahInput = 0;
                    break;

                case 4: // Keluar
                    System.out.println("Terima kasih telah mengunjungi KataKopiii");
                    System.exit(0);
                    break;

                default:
                    salahInput++;
                    System.out.println("Input tidak valid (" + salahInput + "x salah).");
                    if (salahInput >= 3) {
                        System.out.println("Fitur Yang Kamu Pilih Ngga Adaa, Masukkan Nomor Yang Benar Yaaa Untuk Mencoba Fitur KataKopiii");
                        System.exit(0);
                    }
            }
        }
    }
 }

