# Laporan-Post-Test-PBO1

# Deskripsi Program 'KataKopi'
  Kata 'KataKopi' adalah gabungan dari kata 'katalog' dan "kopi', yang merupakan sebuah program sederhana seperti katalog yang dibuat untuk mengelola data kopi nusantara. Program ini menggunakan array list untuk menyimpan informasi setiap kopi, mulai dari nama kopi, asal daerah, jenis, tingkat keasaman, hingga aroma khasnya. Sejak pertama kali dijalankan, KataKopi sudah memiliki tujuh data kopi nusantara yang terkenal, seperti Gayo dari Aceh, Toraja dari Sulawesi, Kintamani dari Bali, Sidikalang dan Mandailing dari Sumatera Utara, Bajawa dari Flores, serta Wamena dari Papua.

  Pengguna bisa berinteraksi dengan KataKopi melalui menu yang disediakan. Ada fitur untuk menambahkan kopi baru dengan cara mengisi data lengkapnya, melihat daftar kopi yang sudah tersimpan, serta mengubah data kopi tertentu apabila ada informasi yang perlu diperbarui. Semua data yang dimasukkan akan ditampilkan kembali dengan format yang rapi sehingga memudahkan pengguna dalam mengenali setiap kopi.

  Secara keseluruhan, KataKopi berfungsi sebagai media belajar sekaligus simulasi pengelolaan data kopi nusantara. Program ini tidak hanya membantu memahami penggunaan array list, input, dan output dalam Java, tetapi juga mengenalkan keragaman kopi khas Indonesia melalui pendekatan yang sederhana dan interaktif.

## Fitur-Fitur
### Tambah Kopi
- Menambahkan data kopi baru (nama, asal, jenis, tingkat keasaman, aroma).
- Input tidak boleh kosong.

### Lihat Daftar Kopi
- Menampilkan seluruh daftar kopi nusantara yang tersimpan.
- Data ditampilkan dalam format rapi agar mudah dibaca

### Ubah Data Kopi
- Memperbarui informasi kopi tertentu berdasarkan nomor yang dipilih oleh pengguna.
- Semua kolom inputan tidak  boleh kosong.

### Keluar
- Pengguna dapat keluar dan menutup program.
- Pengguna juga dapat otomatis keluar dari program apabila salah memasukkan inputan sebanyak 3x.



# Penjelasan Alur Program
## 1. Tampilan Awal
<img width="440" height="190" alt="image" src="https://github.com/user-attachments/assets/c00c50e0-395f-4b9a-96a4-752dce5d4af6" />


Gambar di atas adalah tampilan awal saat program dijalankan. Pada tampilan awal ini memuat fitur-fitur apa saja yang ada pada program 'KataKopi' seperti:
- Tambah Kopi
- Lihat Daftar Kopi
- Ubah Data Kopi
- Keluar

Untuk Menggunakan fitur-fitur tersebut, pengguna harus memasukkan nomor fitur yang ingin dicoba seperti nomor '1' untuk mencoba fitur 'tambah kopi', nomor '2' untuk mencoba fitur 'lihat daftar kopi' dan sama untuk fitur-fitur lainnya.

### - Kesalahan Inputan
<img width="446" height="198" alt="image" src="https://github.com/user-attachments/assets/77684b96-7ec0-42bf-94ac-5770fa841cd5" />

Jika pengguna memasukkan nomor selain '1-4', maka akan muncul output 'Input tidak valid' dan jumlah kesalahan inputan seperti gambar di atas. 


<img width="847" height="264" alt="image" src="https://github.com/user-attachments/assets/5616a201-2d7c-4a00-b65c-ea01108bb578" />

Dan jika pengguna melakukan kesalahan input sebanyak 3x, program akan otomatis berhenti seperti gambar di atas.


## 2. Fitur Tambah Kopi
<img width="636" height="316" alt="image" src="https://github.com/user-attachments/assets/77b321e7-ddf1-489d-9a7b-a59e2efb124b" />

disini ada fitur 'tambah kopi' untuk menggunanakn fitur ini pengguna cukup memasukkan nomor '1' pada kolom inputan. Selanjutnya pengguna akan diminta untuk memasukkan nama kopi, asal, jenis kopi, tingkat keasaman, dan aroma dominan dari kopi tersebut.

### - Perlu Diperhatikan
<img width="610" height="303" alt="image" src="https://github.com/user-attachments/assets/531a288e-33a8-49e9-9c6c-1bbf4e7428ec" />

Untuk setiap kolom inputannya itu tidak boleh kosong, jadi pengguna diharapkan untuk mengisi setiap kolomnya dengan benar, walaupun belum ditambahkan jika tidak mengisi kolom maka program akan berhenti atau kembali ke tampilan awal.

### 3. Lihat Daftar Kopi
<img width="711" height="699" alt="image" src="https://github.com/user-attachments/assets/1d6fa64e-deb4-4444-a233-557b92662663" />
<img width="632" height="271" alt="image" src="https://github.com/user-attachments/assets/aa4fc860-46bf-4321-b309-a2cbe62977d5" />

Selanjutnya ada fitur untuk melihat daftar kopi apa aja yang ada di 'KataKopi', sama seperti fitur sebelimnya pengguna cukup memasukkan nomor '2' untuk mencoba atau menggunakan fitur ini. Pada fitur ini pengguna dapat melihat jenis dan informasi kopi nusantara yang ada di 'KataKopi' seperti nama, jenis, asal, dan lain-lain. pengguna juga dapat melihat kopi yang ditambahkan dari fitur 'tambah kopi'.

### 4. Ubah Data Kopi
<img width="583" height="639" alt="image" src="https://github.com/user-attachments/assets/bf89f17a-1b55-449b-9d39-9ba19b337793" />

Pengguna juga dapat mengubah data kopi yang ada di 'KataKopi' apabila data kopi tersebut salah atau kurang benar seperti pada daftar kopi nomor 7.

<img width="346" height="239" alt="image" src="https://github.com/user-attachments/assets/5279b9cc-e062-4c73-b189-50435b0e7878" />

Untuk mengubah informasi kopi tersebut, pengguna cukup memasukkan nomor '3' untuk menggunakan fitur 'Ubah Data Kopi'. Pada fitur ini pengguna akan diminta untuk memasukkan kembali nama, asal, jenis, keasaman, dan aroma kopi yang baru dengan benar dan tidak boleh mengosongkan salah satu kolom inputan. Jika berhasil maka akan  muncul output 'Yeayy kamu Berhasil Ubah Data Kopi Ini' dan dapat juga memastikannya dengan menggunakan fitur 'Lihat Daftar Kopi' seperti gambar di bawah ini.

<img width="593" height="669" alt="image" src="https://github.com/user-attachments/assets/586e5381-c35c-4652-b77c-7c750197d1cd" />

### 5. Keluar
<img width="530" height="189" alt="image" src="https://github.com/user-attachments/assets/a0e2c1be-af9c-41a1-b25d-b2b498133708" />

Jika pengguna sudah selesai melihat, mengubah, dan menambahkan daftar kopi yang ada di 'KataKopi', penggguna dapat memasukkan nomor '4' pada kolom inputan di tampilan awal untuk keluar dari program 'KataKopi'.


# Kode Program 'KataKopi'
[KopiNusantara.java](https://github.com/user-attachments/files/22257451/KopiNusantara.java)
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






