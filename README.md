# Tugas Polymorphism - Pemrograman Berorientasi Objek (PBO)

## Identitas

Nama : Ifan Tri Julian Maulana

Nim : E31251135

Mata Kuliah : Pemrograman Berorientasi Objek

Topik : Polymorphism pada Bangun Datar

---

## Deskripsi Program

Program ini dibuat untuk mendemonstrasikan konsep **Polymorphism** dalam pemrograman berorientasi objek menggunakan bahasa **Java**.

Polymorphism adalah konsep dimana satu method memiliki banyak bentuk atau implementasi yang berbeda.

Pada program ini terdapat class induk **BangunDatar** yang memiliki method:

* luas()
* keliling()

Method tersebut kemudian digunakan kembali pada beberapa class turunan dengan rumus yang berbeda.

---

## Struktur Class

Program terdiri dari beberapa class:

BangunDatar
Class induk yang berisi method dasar luas() dan keliling().

Persegi
Memiliki atribut:

* sisi

Menghitung:

* luas = sisi × sisi
* keliling = 4 × sisi

Lingkaran
Memiliki atribut:

* r (jari-jari)

Menghitung:

* luas = π × r × r
* keliling = 2 × π × r

Segitiga
Memiliki atribut:

* alas
* tinggi

Menghitung:

* luas = ½ × alas × tinggi

Main
Class utama untuk menjalankan program dan menampilkan hasil perhitungan.

---

## Contoh Output Program

Luas Persegi = 16.0
Keliling Persegi = 16.0

Luas Lingkaran = 153.86
Keliling Lingkaran = 43.96

Luas Segitiga = 24.0
Keliling Segitiga = 24.0

---

## Konsep OOP yang Digunakan

Inheritance
Class Persegi, Lingkaran, dan Segitiga mewarisi class BangunDatar.

Polymorphism
Method luas() dan keliling() digunakan oleh beberapa class dengan implementasi yang berbeda.

---

## Repository GitHub

Link repository:
(Tambahkan link repository GitHub Anda di sini)
