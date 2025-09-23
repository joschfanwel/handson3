public class MathOperationsPractice {
    public static void main(String[] args) {
        /*
         * PRAKTIK HANDS-ON: Operasi Matematika
         *
         * Instruksi: Lengkapi semua latihan di bawah ini untuk berlatih
         * operator aritmatika dan memahami berbagai operasi numerik.
         */

        // ===== OPERATOR ARITMATIKA DASAR =====
        System.out.println("=== OPERATOR ARITMATIKA DASAR ===");

        // Latihan 1: Berlatih operasi aritmatika dasar
        int num1 =25;
        int num2 =4;

        int hasilTambah = num1 + num2;

        int hasilKurang = num1 - num2;

        int hasilkali = num1 * num2;

        int hasilbagi = num1 / num2;

        int hasilModulus = num1 % num2;

        // - Print semua hasil dengan label yang deskriptif
        System.out.println(num1+ "+" +num2+ "=" +hasilTambah);
        System.out.println(num1+ "-" +num2+ "=" +hasilKurang);
        System.out.println(num1+ "*" +num2+ "=" +hasilkali);
        System.out.println(num1+ "/" +num2+ "=" +hasilbagi);
        System.out.println(num1+ "%" +num2+ "=" +hasilModulus);

        // ===== PEMBAGIAN INTEGER VS FLOATING-POINT =====
        System.out.println("\\n=== PEMBAGIAN INTEGER VS FLOATING-POINT ===");

        // Latihan 2: Jelajahi berbagai jenis pembagian
        // - Lakukan pembagian integer: 17 / 5 dan simpan hasilnya
        int pembagianint =  17 / 5;

        // - Lakukan pembagian floating-point: 17.0 / 5 dan simpan hasilnya
        double a = 17.0;
        int b = 5;
        double hasil = a / b;

        // - Konversi integer ke double sebelum pembagian: (double)17 / 5 dan simpan hasilnya
        int nilai = 17;
        double convertNilai = nilai;
        int nilai2 = 5;
        double hasil2 = (double)nilai / nilai2;
        // - Print ketiga hasil pembagian dan amati perbedaannya
        System.out.println("17 / 5 = " +pembagianint);
        System.out.println(a+ " / " +b+ " = " +hasil);
        System.out.println(nilai+ " / " + nilai2 + " = " +hasil2);
        // ===== KALKULASI PRAKTIS =====
        System.out.println("\\n=== KALKULASI PRAKTIS ===");

        // Latihan 3: Selesaikan masalah dunia nyata menggunakan operator aritmatika
        // - Hitung luas persegi panjang dengan panjang 12.5 dan lebar 8.3
        double panjang = 12.5;
        double lebar = 8.3;
        double luas = panjang * lebar;
        // - Hitung keliling persegi panjang yang sama
        double keliling = 2 * (panjang * lebar);
        // - Hitung total harga: 3 barang dengan harga $15.99 masing-masing, dengan pajak 8%
        int jumlahbarang = 3;
        double HargaPerbarang = 15.99;
        double total = jumlahbarang * HargaPerbarang;
        double pajak = 0.08 * total;
        double totalBayar = total + pajak;

        System.out.println(String.format("Total: $%.2f", total));
        System.out.println(String.format("Pajak (8%): $%.2f", pajak));
        System.out.println(String.format("Total yang harus dibayar: $%.2f", totalBayar));


        // - Konversi suhu dari Celsius ke Fahrenheit menggunakan rumus: F = (C * 9/5) + 32
        // Gunakan Celsius = 25
        double celcius = 25;
        double fahrenheit = (celcius * 9.0 /5.0) + 32;
        System.out.println(String.format("Suhu: %.1fc = %.1fc = %1F", celcius, fahrenheit));

        // - Hitung berapa minggu penuh dalam 50 hari dan berapa hari sisanya
        int totalHari = 50;
        int mingguPenuh = totalHari / 7;
        int hariSisa = totalHari % 7;

        // - Print semua kalkulasi dengan label dan format yang sesuai
        System.out.println(String.format("%d hari = %d minggu penuh dan %d hari sisa", totalHari, mingguPenuh, hariSisa));

        // ===== KALKULASI KOMPLEKS =====
        System.out.println("\\n=== KALKULASI KOMPLEKS ===");

        // Latihan 4: Berlatih ekspresi matematika yang kompleks
        // - Hitung jarak menggunakan rumus: jarak = kecepatan * waktu
        // Gunakan kecepatan = 65.5 km/jam dan waktu = 2.75 jam
        double kecepatan = 65.5;
        double waktu = 2.75;
        double jarak = kecepatan * waktu;
        System.out.println(String.format("Kecepatan = %.2f km/jam, waktu = %.2f jam -> Jarak %.2f km", kecepatan, waktu, jarak));

        // - Hitung bunga majemuk menggunakan rumus sederhana: jumlah = pokok * (1 + suku_bunga) ^ waktu
        // Gunakan Math.pow() untuk perpangkatan
        // pokok = 1000, suku_bunga = 0.05 (5%), waktu = 3 tahun
        double pokok = 1000.0;
        double sukuBunga = 0.05;
        int tahun = 3;
        double jumlahAkhir = pokok * Math.pow(1 + sukuBunga,tahun);
        System.out.println(String.format("$%.2f, Suku bunga: %2f%%, Waktu: %d tahun -> Jumlah akhir: $%.2f", pokok,sukuBunga * 100,tahun,jumlahAkhir));

        // - Hitung rata-rata dari lima nilai ujian: 85, 92, 78, 96, 88
        int[] nilai = {85, 92, 78, 96, 88};
        total = 0;
        for (int n :nilai) total += n;
        double rataRata = total / (double) nilai.length;
        // - Print semua hasil dengan format yang proper (pertimbangkan menggunakan String.format())
        System.out.println(String.format("Nilai: %d, %d, %d, %d, %d", nilai [0], nilai [1], nilai [2], nilai[3], nilai[4]));
        System.out.println(String.format("Rata Rata: %.2f", rataRata));
    }
}

