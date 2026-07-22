# 🎓 Studi - Course & Learning Management System

[![Java](https://img.shields.io/badge/Java-SE-ED8B00?style=for-the-badge&logo=java&logoColor=white)](https://www.oracle.com/java/)
[![IDE](https://img.shields.io/badge/NetBeans-IDE-1B6AC6?style=for-the-badge&logo=apache-netbeans-ide&logoColor=white)](https://netbeans.apache.org/)
[![License: MIT](https://img.shields.io/badge/License-MIT-yellow.svg?style=for-the-badge)](https://opensource.org/licenses/MIT)
[![Status](https://img.shields.io/badge/Status-Completed-success?style=for-the-badge)](#)

> Sistem manajemen pendaftaran, paket bimbingan, dan perpanjangan kursus berbasis **Java Object-Oriented Programming (OOP)** dengan penanganan exception kustom.

---

## 📋 Table of Contents

- [Overview](#-overview)
- [Key Features](#-key-features)
- [Tech Stack](#-tech-stack)
- [Class & Architecture Overview](#-class--architecture-overview)
- [Project Structure](#-project-structure)
- [Getting Started](#-getting-started)
  - [Prerequisites](#prerequisites)
  - [Compilation & Execution](#compilation--execution)
- [Screenshots / Demo](#-screenshots--demo)
- [Roadmap](#-roadmap)
- [Contributing](#-contributing)
- [Author & License](#-author--license)

---

## 📖 Overview

**Studi** adalah aplikasi berbasis Java yang dirancang untuk mengelola berbagai skenario pendaftaran dan paket kursus (Online, Offline, maupun Bundle/Paket Hemat). 

Proyek ini menerapkan prinsip-prinsip utama **Object-Oriented Programming (OOP)** seperti *Inheritance*, *Polymorphism*, *Abstraction*, *Interface implementation*, serta *Custom Exception Handling* untuk memastikan validasi data kursus berjalan aman dan terstruktur.

---

## ✨ Key Features

- **Manajemen Peserta & Kursus** — Pencatatan data peserta (`Peserta`) serta klasifikasi jenis kursus yang diambil.
- **Variasi Tipe Kursus** — Memisahkan karakteristik kursus daring (`KursusOnline`), tatap muka (`KursusOffline`), dan kombinasi (`KursusBundle`).
- **Antarmuka Perpanjangan (`Perpanjang`)** — Implementasi interface untuk memproses skenario perpanjangan masa aktif kursus.
- **Custom Exception Handling (`DataKursusTidakValidException`)** — Validasi khusus untuk menangani input atau kondisi data kursus yang tidak valid/sesuai aturan bisnis.
- **Katalog Paket Kursus (`PaketKursus`)** — Pengelompokan jenis dan tingkatan paket bimbingan yang ditawarkan.

---

## 🧰 Tech Stack

| Category | Technology / Library |
| :--- | :--- |
| **Language** | Java (JDK 8 / 11 / 17+) |
| **Paradigm** | Object-Oriented Programming (OOP) |
| **Build Tool / IDE** | Apache NetBeans / Ant Build System |

---

## 🧩 Class & Architecture Overview

Berikut adalah daftar kelas dan antarmuka utama di dalam *package* `model`:

| Class / Interface | Tipe | Deskripsi / Peran |
| :--- | :---: | :--- |
| `PaketKursus` | Class | Mengelola data dasar paket kursus yang tersedia |
| `Peserta` | Class | Menyimpan informasi profil dan identitas peserta |
| `KursusOnline` | Class | Model khusus untuk materi/jadwal kursus daring |
| `KursusOffline` | Class | Model khusus untuk lokasi/jadwal kursus tatap muka |
| `KursusBundle` | Class | Penggabungan beberapa kelas/fasilitas dalam satu paket |
| `Perpanjang` | Interface | Kontrak metode untuk perpanjangan durasi kursus |
| `DataKursusTidakValidException` | Custom Exception | Menangani *error runtime* terkait inkonsistensi data kursus |

---

## 📁 Project Structure

```text
studi/
├── build.xml                       # Script kompilasi Ant Build
├── manifest.mf                     # File manifest JAR
├── nbproject/                      # Konfigurasi proyek NetBeans
│   ├── build-impl.xml
│   ├── genfiles.properties
│   ├── project.properties
│   └── project.xml
└── src/
    ├── model/                      # Package domain/model data
    │   ├── DataKursusTidakValidException.java
    │   ├── KursusBundle.java
    │   ├── KursusOffline.java
    │   ├── KursusOnline.java
    │   ├── PaketKursus.java
    │   ├── Perpanjang.java
    │   └── Peserta.java
    └── studi/                      # Package runner/utama
        └── Studi.java              # Main class (Main Entry Point)
