# Smart Academic Course Planner

**Smart Academic Course Planner (SACP)** adalah proyek aplikasi berbasis Java dan basis pengetahuan SWI-Prolog untuk membantu proses penyusunan draf Kartu Rencana Studi (KRS). Aplikasi ini menyediakan katalog mata kuliah, filter semester, validasi prasyarat, batas maksimum SKS, dan deteksi bentrok jadwal.

## Fitur

- Melihat katalog mata kuliah.
- Memfilter katalog berdasarkan semester.
- Menambah dan menghapus mata kuliah pada draf KRS.
- Membatasi total mata kuliah menjadi maksimal 24 SKS.
- Mencegah pengambilan mata kuliah yang sudah lulus.
- Memastikan mata kuliah diambil pada semester yang sesuai.
- Memvalidasi prasyarat mata kuliah yang dibentuk oleh mahasiswa.
- Mendeteksi bentrok hari dan interval jam kuliah.
- Menelusuri prasyarat langsung maupun bertingkat pada Prolog.
- Menentukan mata kuliah yang layak dan direkomendasikan pada Prolog.

## Teknologi

| Komponen | Teknologi |
|---|---|
| Bahasa aplikasi | Java |
| Basis pengetahuan | SWI-Prolog |
| Antarmuka Java | Terminal / Command Line Interface |
| Penyimpanan data | Koleksi Java dan fakta pada berkas Prolog |

> Java dan Prolog pada proyek ini merupakan dua komponen terpisah. Java menyajikan aplikasi CLI dan aturan validasi draf KRS, sedangkan Prolog menyediakan basis pengetahuan serta aturan pencarian prasyarat, kelayakan, dan rekomendasi.

## Struktur Proyek

```text
M13_Kelompok 7_Smart Academic Course Planning/
|-- README.md
|-- DOCUMENTASI.md
|-- Dokumentasi Smart Academic Course Planner.pdf
|-- java/
|   |-- src/
|   |   |-- MainApp.java
|   |   |-- PlannerManager.java
|   |   |-- StudyPlan.java
|   |   |-- Student.java
|   |   |-- Course.java
|   |   |-- MandatoryCourse.java
|   |   |-- ElectiveCourse.java
|   |   |-- Schedulable.java
|   |   |-- CreditLimitExceededException.java
|   |   `-- ScheduleConflictException.java
|   `-- bin/
`-- prolog/
    `-- course_kb.pl
```

## Persyaratan

- **JDK 8 atau lebih baru**
- **SWI-Prolog** untuk menjalankan komponen Prolog
- Terminal PowerShell atau Command Prompt

Periksa instalasi melalui terminal:

```powershell
javac -version
java -version
swipl --version
```

## Menjalankan Aplikasi Java

Jalankan perintah berikut dari folder root proyek:

```powershell
javac -d java\bin java\src\*.java
java -cp java\bin MainApp
```

Jika berhasil, aplikasi menampilkan profil mahasiswa contoh, kemudian menu berikut:

```text
1. Lihat & Filter Katalog Mata Kuliah
2. Ambil Mata Kuliah ke Draf KRS
3. Hapus Mata Kuliah dari Draf KRS
4. Lihat Ringkasan Draf KRS & Total SKS
0. Keluar
```

### Contoh Penggunaan

1. Pilih menu `1` dan masukkan `2` untuk melihat mata kuliah semester 2.
2. Pilih menu `2` dan masukkan `IF201`.
3. Mata kuliah berhasil ditambahkan apabila `IF101` sudah lulus, semester sesuai, total SKS tidak melebihi 24, dan jadwal tidak bentrok.
4. Pilih menu `4` untuk melihat ringkasan draf dan total SKS.

## Menjalankan Basis Pengetahuan Prolog

Dari folder root proyek:

```powershell
swipl -s prolog\course_kb.pl
```

Contoh query:

```prolog
% Melihat semua mata kuliah
course(Kode, Topik, SKS, Semester).

% Menampilkan prasyarat langsung atau bertingkat
has_prereq(if301, P).

% Mengecek bentrok antara IF201 dan IF205
conflict(if201, if205).

% Menampilkan mata kuliah yang layak bagi mhs01
eligible_course(mhs01, C).

% Menampilkan rekomendasi berdasarkan minat mahasiswa
recommend_course(mhs01, C).
```

- Tekan `;` untuk melihat solusi berikutnya.
- Ketik `halt.` untuk keluar dari SWI-Prolog.

## Aturan Validasi KRS

Penambahan mata kuliah pada Java akan ditolak apabila memenuhi salah satu kondisi berikut:

1. Mata kuliah tidak ditemukan.
2. Mata kuliah sudah pernah diluluskan.
3. Mata kuliah tidak sesuai semester mahasiswa.
4. Salah satu prasyarat belum diluluskan.
5. Mata kuliah sudah berada dalam draf KRS.
6. Total SKS melebihi batas 24 SKS.
7. Jadwal bentrok dengan mata kuliah lain dalam draf.

## Struktur Utama Kelas

| Kelas | Tanggung Jawab |
|---|---|
| `MainApp` | Menjalankan menu dan interaksi terminal |
| `Student` | Menyimpan identitas, semester, program studi, dan mata kuliah lulus |
| `Course` | Menyimpan data dasar mata kuliah dan prasyarat |
| `MandatoryCourse` | Mata kuliah wajib beserta tahun kurikulum |
| `ElectiveCourse` | Mata kuliah pilihan beserta topik spesialisasi |
| `Schedulable` | Kontrak data jadwal dan pengecekan bentrok |
| `StudyPlan` | Menyimpan draf KRS dan menjalankan validasi |
| `PlannerManager` | Mengelola katalog dan operasi tambah/hapus mata kuliah |

Untuk penjelasan alur, diagram, dan referensi query lengkap, buka [DOCUMENTASI.md](DOCUMENTASI.md).

## Tim

Kelompok 7 - Pemrograman Lanjut
