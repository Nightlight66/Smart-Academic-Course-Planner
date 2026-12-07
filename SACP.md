# Smart Academic Course Planner

## Ringkasan

**Smart Academic Course Planner (SACP)** adalah proyek akademik untuk membantu mahasiswa menyusun dan memvalidasi draf Kartu Rencana Studi (KRS). Sistem menggabungkan implementasi Java sebagai aplikasi terminal dan SWI-Prolog sebagai basis pengetahuan penalaran mata kuliah.

Pada implementasi saat ini, kedua komponen digunakan secara terpisah:

- Java menyediakan katalog mata kuliah, data mahasiswa, draf KRS, batas SKS, filter semester, validasi prasyarat langsung, dan deteksi bentrok jadwal.
- Prolog menyediakan fakta mata kuliah, jadwal, status mahasiswa, mata kuliah lulus, serta aturan rekursif untuk prasyarat bertingkat, kelayakan pengambilan, dan rekomendasi mata kuliah.

Sistem belum menghubungkan Java dan Prolog secara otomatis melalui API, library integrasi, atau jembatan proses.

## 1. Tujuan Proyek

Tujuan utama SACP adalah membantu mahasiswa memilih mata kuliah yang:

1. Sesuai dengan semester berjalan.
2. Belum pernah diluluskan.
3. Memenuhi seluruh prasyarat.
4. Tidak melampaui batas maksimal 24 SKS.
5. Tidak memiliki jadwal bentrok.
6. Sesuai dengan minat atau program studi pada implementasi Prolog.

Proyek ini juga mendemonstrasikan penerapan:

- Pemrograman berorientasi objek pada Java.
- Pewarisan kelas melalui `Course`, `MandatoryCourse`, dan `ElectiveCourse`.
- Interface melalui `Schedulable`.
- Penanganan kondisi tidak normal melalui exception khusus.
- Koleksi Java untuk katalog, draf KRS, dan mata kuliah lulus.
- Rekursi, anti-siklus, backtracking, dan aturan multi-kondisi pada Prolog.

## 2. Lingkup Fungsional

### Fungsi Java

- Menampilkan data mahasiswa contoh.
- Menampilkan seluruh katalog mata kuliah.
- Memfilter katalog berdasarkan semester.
- Menambah mata kuliah ke draf KRS.
- Menghapus mata kuliah dari draf KRS.
- Menghitung dan menampilkan total SKS.
- Membatasi total SKS maksimum menjadi 24.
- Menolak mata kuliah yang belum memenuhi persyaratan.
- Menolak mata kuliah yang jadwalnya bentrok.
- Menampilkan pesan kesalahan yang sesuai.

### Fungsi Prolog

- Menyimpan katalog mata kuliah dalam fakta `course/4`.
- Menyimpan relasi prasyarat dalam fakta `prereq/2`.
- Menyimpan jadwal dalam fakta `schedule/4`.
- Menyimpan status, semester, mata kuliah lulus, dan minat mahasiswa.
- Mendukung pencarian prasyarat langsung maupun bertingkat.
- Mencegah pencarian rekursif berulang pada siklus prasyarat.
- Mendefinisikan aturan mata kuliah yang layak diambil.
- Menentukan rekomendasi mata kuliah berdasarkan minat mahasiswa.

## 3. Teknologi dan Persyaratan

| Komponen | Teknologi |
|---|---|
| Bahasa implementasi Java | Java |
| Bahasa basis pengetahuan | SWI-Prolog |
| Antarmuka pengguna Java | Command Line Interface |
| Penyimpanan Java | Koleksi `Map`, `List`, dan `Set` |
| Penyimpanan Prolog | Fakta dan aturan pada `course_kb.pl` |
| Sistem operasi contoh | Windows PowerShell |

Persyaratan minimum:

- JDK 8 atau lebih baru.
- Perintah `javac` dan `java` tersedia pada `PATH`.
- SWI-Prolog tersedia bila komponen Prolog digunakan.
- Perintah `swipl` tersedia pada `PATH`.

Periksa instalasi:

```powershell
javac -version
java -version
swipl --version
```

## 4. Struktur Proyek

```text
M13_Kelompok 7_Smart Academic Course Planning/
|-- README.md
|-- SACP.md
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

Folder `java/bin` berisi berkas hasil kompilasi `.class` dan dapat diperbarui melalui proses kompilasi.

## 5. Arsitektur Sistem

```mermaid
flowchart LR
    U[Pengguna] --> M[MainApp]
    M --> PM[PlannerManager]
    PM --> SP[StudyPlan]
    PM --> C[Catalog Course]
    SP --> S[Student]
    SP --> C
    C --> MC[MandatoryCourse]
    C --> EC[ElectiveCourse]
    C -.implements.-> SC[Schedulable]

    P[SWI-Prolog] --> KB[course_kb.pl]
    KB --> PR[Prasyarat]
    KB --> EL[Kelayakan]
    KB --> RC[Rekomendasi]
    KB --> CF[Bentrok Jadwal]

    M -.terpisah dari.-> P
```

## 6. Alur Kerja Aplikasi Java

```mermaid
sequenceDiagram
    actor User
    participant App as MainApp
    participant Manager as PlannerManager
    participant Plan as StudyPlan
    participant Course as Course

    User->>App: Pilih menu
    App->>Manager: Akses katalog atau draf KRS
    alt Tambah mata kuliah
        App->>Manager: enrollCourse(kode)
        Manager->>Manager: Cari Course pada catalog
        Manager->>Plan: addCourse(course)
        Plan->>Course: Baca semester, SKS, prasyarat, jadwal
        Plan-->>Manager: Berhasil atau exception
        Manager-->>App: Teruskan hasil
        App-->>User: Tampilkan pesan
    else Hapus mata kuliah
        App->>Manager: dropCourse(kode)
        Manager->>Plan: removeCourse(kode)
        Plan-->>App: true atau false
    else Lihat ringkasan
        App->>Plan: getSelectedCourses()
        App->>Plan: getTotalCredits()
    end
```

Alur utama `MainApp`:

1. Membuat objek `Student`.
2. Menandai `IF101` sebagai mata kuliah lulus.
3. Membuat `PlannerManager`.
4. Membuat dan mendaftarkan objek mata kuliah ke katalog.
5. Menjalankan perulangan menu sampai pengguna memilih keluar.
6. Membaca input menggunakan `Scanner`.
7. Menangani input dan pengecualian agar aplikasi tetap berjalan.

Data mahasiswa contoh:

| Properti | Nilai |
|---|---|
| NIM | MHS01 |
| Nama | Andi Pratama |
| Semester berjalan | 2 |
| Program studi | Teknik Informatika |
| Mata kuliah lulus | IF101 |

## 7. Deskripsi Model Java

### `Student`

`Student` menyimpan:

- ID atau NIM mahasiswa.
- Nama mahasiswa.
- Semester berjalan.
- Program studi.
- Kumpulan kode mata kuliah yang sudah lulus.

Mata kuliah lulus disimpan pada `Set<String>` agar tiap kode tidak duplikat. Kode saat penyimpanan dan pengecekan selalu dinormalisasi menjadi huruf kapital.

### `Course`

`Course` adalah kelas abstrak yang menjadi dasar mata kuliah. Properti utamanya meliputi:

- `courseCode`.
- `title`.
- `credits`.
- `semester`.
- `day`.
- `startHour`.
- `endHour`.
- `prerequisites`.

`Course` mengimplementasikan `Schedulable` dan memiliki operasi `isConflictWith()` untuk memeriksa dua jadwal. Bentrok dianggap terjadi jika:

- Hari sama, dengan perbandingan tidak sensitif terhadap kapitalisasi.
- Interval awal mata kuliah baru berada sebelum interval mata kuliah lama berakhir.
- Interval awal mata kuliah lama berada sebelum interval mata kuliah baru berakhir.

### `MandatoryCourse`

Mata kuliah wajib memiliki atribut:

- `curriculumYear`, yaitu tahun kurikulum.
- Kategori `"Wajib"`.
- Prioritas rekomendasi `1`.

### `ElectiveCourse`

Mata kuliah pilihan memiliki atribut:

- `specializationTopic`, yaitu topik spesialisasi.
- Kategori `"Pilihan"`.
- Prioritas rekomendasi `2`.

Kedua kelas turunan mewarisi properti dan perilaku dari `Course`.

### `Schedulable`

Interface `Schedulable` mendefinisikan kontrak jadwal:

- Mendapatkan hari kuliah.
- Mendapatkan jam mulai.
- Mendapatkan jam selesai.
- Memeriksa bentrok dengan objek lain yang dapat dijadwalkan.

### `StudyPlan`

`StudyPlan` menyimpan:

- Referensi mahasiswa.
- Daftar mata kuliah yang dipilih.
- Batas maksimum SKS sebesar 24.

Metode utamanya adalah `addCourse()` dan `removeCourse()`.

### `PlannerManager`

`PlannerManager` bertindak sebagai pengelola antarmuka tingkat aplikasi:

- Menyimpan katalog pada `Map<String, Course>`.
- Menyimpan satu objek `StudyPlan` aktif.
- Mendaftarkan mata kuliah ke katalog.
- Memfilter atau menampilkan seluruh mata kuliah.
- Meneruskan permintaan penambahan dan penghapusan ke `StudyPlan`.

Urutan katalog dapat diurutkan berdasarkan semester dan prioritas rekomendasi.

## 8. Katalog Mata Kuliah Java

| Kode | Nama | SKS | Semester | Hari | Jam | Jenis |
|---|---|---:|---:|---|---|---|
| IF101 | Pemrograman Dasar | 3 | 1 | SELASA | 08:00-10:00 | Wajib |
| IF102 | Matematika Diskrit | 3 | 1 | RABU | 10:00-12:00 | Pilihan |
| IF201 | Pemrograman Lanjut | 3 | 2 | SENIN | 08:00-10:00 | Wajib |
| IF205 | Sistem Basis Data | 3 | 2 | SENIN | 09:00-11:00 | Wajib |
| IF202 | Pengantar Kecerdasan Buatan | 3 | 2 | KAMIS | 13:00-15:00 | Pilihan |
| IF301 | Machine Learning | 3 | 3 | RABU | 10:00-12:00 | Pilihan |
| IF206 | Struktur Data & Algoritma | 4 | 2 | RABU | 08:00-10:00 | Wajib |
| IF207 | Jaringan Komputer | 4 | 2 | JUMAT | 08:00-10:00 | Wajib |
| IF208 | Pemrograman Web | 4 | 2 | JUMAT | 13:00-15:00 | Pilihan |

Catatan: Java mendaftarkan sembilan mata kuliah pada `MainApp`, sedangkan basis pengetahuan Prolog saat ini hanya memuat lima mata kuliah. Perbedaan ini perlu diperhatikan bila hasil Prolog dibandingkan dengan hasil Java.

## 9. Prasyarat Mata Kuliah Java

| Mata Kuliah | Prasyarat |
|---|---|
| IF101 | Tidak ada |
| IF102 | Tidak ada |
| IF201 | IF101 |
| IF205 | IF101 |
| IF202 | IF102 |
| IF301 | IF101 dan IF201 |
| IF206 | Tidak ada |
| IF207 | Tidak ada |
| IF208 | Tidak ada |

Pada Java, pengecekan hanya memeriksa prasyarat langsung yang terdaftar pada objek `Course`. Dalam kasus `IF301`, kedua prasyarat langsung harus sudah lulus.

## 10. Validasi Penambahan Mata Kuliah

Urutan validasi pada `StudyPlan.addCourse()` adalah:

```text
Kode tersedia
    |
Belum pernah lulus
    |
Semester sesuai
    |
Seluruh prasyarat sudah lulus
    |
Belum ada dalam draf
    |
Total SKS tetap maksimal 24
    |
Tidak ada jadwal bentrok
    |
Mata kuliah ditambahkan
```

### Kondisi Penolakan

| Kondisi | Jenis Hasil |
|---|---|
| Kode tidak ditemukan | `IllegalArgumentException` |
| Mata kuliah sudah lulus | `IllegalArgumentException` |
| Mata kuliah untuk semester lain | `IllegalArgumentException` |
| Prasyarat belum lulus | `IllegalArgumentException` |
| Mata kuliah sudah ada di draf | `IllegalArgumentException` |
| Total SKS lebih dari 24 | `CreditLimitExceededException` |
| Jadwal bentrok | `ScheduleConflictException` |

Contoh pesan batas SKS menyebutkan total SKS yang akan dicapai dan batas maksimal. Contoh pesan bentrok menyebutkan mata kuliah penyebab, hari, serta interval waktu.

## 11. Menu Aplikasi

```text
1. Lihat & Filter Katalog Mata Kuliah
2. Ambil Mata Kuliah ke Draf KRS
3. Hapus Mata Kuliah dari Draf KRS
4. Lihat Ringkasan Draf KRS & Total SKS
0. Keluar
```

### Menu 1 - Katalog

Pengguna memasukkan `0` untuk menampilkan seluruh mata kuliah atau angka semester untuk melakukan filter.

### Menu 2 - Tambah Mata Kuliah

Kode tidak sensitif terhadap kapitalisasi karena setiap kode dikonversi ke huruf kapital saat pencarian. Validasi lengkap dijalankan pada `StudyPlan`.

### Menu 3 - Hapus Mata Kuliah

Mata kuliah dihapus berdasarkan kode. Kode yang tidak ditemukan dalam draf menghasilkan peringatan.

### Menu 4 - Ringkasan

Ringkasan menampilkan:

- Semua mata kuliah pada draf.
- NIM mahasiswa.
- Total SKS saat ini.
- Batas maksimal 24 SKS.

## 12. Basis Pengetahuan Prolog

### Fakta Catalog

```prolog
course(if101, programming, 3, 1).
course(if201, programming, 3, 2).
course(if205, database, 3, 2).
course(if202, ai, 3, 2).
course(if301, ai, 3, 3).
```

Format `course(Kode, Topik, SKS, Semester)`:

- `Kode`: identitas mata kuliah.
- `Topik`: kategori atau minat mata kuliah.
- `SKS`: jumlah SKS.
- `Semester`: semester mata kuliah.

### Fakta Prasyarat

```prolog
prereq(if201, if101).
prereq(if205, if101).
prereq(if202, if101).
prereq(if301, if201).
```

Format `prereq(Matkul, Syarat)` menyatakan bahwa `Syarat` harus telah lulus sebelum `Matkul` diambil.

### Fakta Jadwal

```prolog
schedule(if101, selasa, 8, 10).
schedule(if201, senin, 8, 10).
schedule(if205, senin, 9, 11).
schedule(if202, kamis, 13, 15).
schedule(if301, rabu, 10, 12).
```

Format `schedule(Kode, Hari, JamMulai, JamSelesai)` menggunakan angka jam dalam basis 24 jam.

### Fakta Mahasiswa

```prolog
student_status(mhs01, active).
student_status(mhs02, inactive).
student_semester(mhs01, 2).
passed(mhs01, if101).
study_program(mhs01, programming).
study_program(mhs01, ai).
```

Contoh `mhs01` adalah mahasiswa aktif pada semester 2 yang sudah lulus `if101` dan memiliki minat `programming` serta `ai`.

## 13. Aturan Prolog

### Deteksi Bentrok

```prolog
conflict(C1, C2) :-
    C1 \= C2,
    schedule(C1, Day, S1, E1),
    schedule(C2, Day, S2, E2),
    S1 < E2,
    S2 < E1.
```

Aturan ini hanya membandingkan mata kuliah yang berbeda dan memiliki hari yang sama. Interval dianggap bentrok jika saling beririsan.

Contoh:

```prolog
?- conflict(if201, if205).
true.
```

### Penelusuran Prasyarat

```prolog
has_prereq(C, P) :-
    has_prereq_walk(C, P, [C]).

has_prereq_walk(C, P, _) :-
    prereq(C, P).

has_prereq_walk(C, P, Visited) :-
    prereq(C, Mid),
    \+ member(Mid, Visited),
    has_prereq_walk(Mid, P, [Mid|Visited]).
```

Kedua klausa mendukung pencarian:

- Prasyarat langsung.
- Prasyarat bertingkat.
- Pencegahan perulangan melalui daftar `Visited`.

Contoh:

```prolog
?- has_prereq(if301, P).
P = if201 ;
P = if101.
```

IF301 memiliki IF201 sebagai prasyarat langsung dan IF101 sebagai prasyarat bertingkat.

### Mata Kuliah Layak

```prolog
eligible_course(S, C) :-
    student_status(S, active),
    student_semester(S, Sem),
    course(C, _, _, Sem),
    \+ passed(S, C),
    \+ (has_prereq(C, P), \+ passed(S, P)).
```

Aturan ini menentukan mata kuliah yang memenuhi seluruh kondisi berikut:

1. Mahasiswa berstatus aktif.
2. Mata kuliah sesuai semester mahasiswa.
3. Mata kuliah belum lulus.
4. Tidak ada prasyarat yang belum lulus.

Negasi pada `\+ passed(S, P)` memeriksa bahwa seluruh prasyarat telah terpenuhi.

### Rekomendasi Mata Kuliah

```prolog
recommend_course(S, C) :-
    eligible_course(S, C),
    course(C, Topic, _, _),
    study_program(S, Topic).
```

Aturan ini hanya merekomendasikan mata kuliah yang layak dan topiknya cocok dengan minat mahasiswa.

## 14. Menjalankan Java

Kompilasi dari root proyek:

```powershell
javac -d java\bin java\src\*.java
```

Jalankan aplikasi:

```powershell
java -cp java\bin MainApp
```

Contoh sesi:

```text
Pilih menu (0-4): 1
Masukkan semester yang ingin difilter (ketik 0 untuk semua): 2
Pilih menu (0-4): 2
Masukkan kode mata kuliah (contoh: IF201): IF201
[SUKSES] Mata kuliah IF201 berhasil ditambahkan
Pilih menu (0-4): 4
```

## 15. Menjalankan Prolog

Mulai SWI-Prolog dari root proyek:

```powershell
swipl -s prolog\course_kb.pl
```

Query dasar:

```prolog
% Tampilkan seluruh katalog
course(Kode, Topik, SKS, Semester).

% Tampilkan prasyarat IF301
has_prereq(if301, P).

% Cek bentrok IF201 dan IF205
conflict(if201, if205).

% Cek mata kuliah layak
eligible_course(mhs01, C).

% Tampilkan rekomendasi
recommend_course(mhs01, C).
```

Tekan `;` untuk melihat solusi berikutnya. Ketik `halt.` untuk keluar.

## 16. Skenario Pengujian

### Pengujian Java

| No | Skenario | Input | Hasil |
|---|---|---|---|
| 1 | Filter semester | `1` pada menu 1 | Menampilkan IF101 dan IF102 |
| 2 | Filter semester lain | `2` pada menu 1 | Menampilkan seluruh mata kuliah semester 2 |
| 3 | Tambah IF201 | `IF201` pada menu 2 | Berhasil karena IF101 sudah lulus |
| 4 | Tambah IF205 setelah IF201 | `IF205` pada menu 2 | Ditolak karena bentrok Senin 08:00-11:00 |
| 5 | Tambah IF301 | `IF301` pada menu 2 | Ditolak karena semester mahasiswa adalah 2 |
| 6 | Tambah mata kuliah duplikat | Kode yang sudah ada | Ditolak sebagai duplikat |
| 7 | Lewati prasyarat | `IF202` pada menu 2 | Ditolak jika IF102 belum lulus |
| 8 | Hapus mata kuliah | Kode yang ada pada draf | Berhasil dan total SKS berkurang |
| 9 | Keluar aplikasi | `0` pada menu utama | Aplikasi berhenti |

### Pengujian Batas 24 SKS

Karena IF206 dan IF207 masing-masing berbobot 4 SKS, pengujian dapat dilakukan dengan menambah beberapa mata kuliah semester 2 hingga total mendekati atau melampaui 24 SKS. Jadwal yang bentrok tetap dapat menolak penambahan sebelum batas SKS atau bersamaan dengan validasi lain.

### Pengujian Prolog

| Query | Tujuan |
|---|---|
| `course(if201, _, _, S).` | Memastikan IF201 ada pada semester tertentu |
| `prereq(if301, P).` | Memeriksa prasyarat langsung IF301 |
| `has_prereq(if301, P).` | Memeriksa seluruh prasyarat langsung dan bertingkat |
| `conflict(if201, if205).` | Memastikan deteksi bentrok |
| `eligible_course(mhs01, C).` | Memastikan kelayakan mata kuliah |
| `recommend_course(mhs01, C).` | Memastikan hasil sesuai minat |
| `eligible_course(mhs02, C).` | Memeriksa bahwa mahasiswa tidak aktif ditolak |

## 17. Pemecahan Masalah

### `javac` tidak dikenali

- Pastikan JDK sudah terpasang.
- Tambahkan folder `bin` JDK ke variabel `PATH`.
- Buka terminal baru setelah mengubah `PATH`.

### `java MainApp` tidak menemukan kelas

Gunakan format classpath yang sesuai:

```powershell
javac -d java\bin java\src\*.java
java -cp java\bin MainApp
```

### `swipl` tidak dikenali

- Pastikan SWI-Prolog sudah terpasang.
- Tambahkan executable SWI-Prolog ke `PATH`.
- Jalankan ulang terminal.

### File Prolog tidak ditemukan

Gunakan jalur dari root proyek atau jalur absolut:

```powershell
swipl -s prolog\course_kb.pl
```

### Input menu tidak valid

Menu utama menerima angka `0` sampai `4`. Semester pada menu katalog menerima angka, sedangkan `0` berarti seluruh semester.

## 18. Batasan Sistem

Implementasi saat ini memiliki beberapa batasan:

1. Data mahasiswa dan katalog Java dibuat statis pada `MainApp`.
2. Tidak ada penyimpanan database atau berkas konfigurasi mahasiswa.
3. Tidak ada integrasi runtime langsung antara Java dan Prolog.
4. Katalog Java dan fakta Prolog belum sinkron sepenuhnya.
5. Java belum menjalankan prasyarat bertingkat secara rekursif.
6. Java belum memiliki fitur menambah atau mengubah data mahasiswa melalui UI.
7. Tidak terdapat pengujian otomatis dalam bentuk unit test.
8. Batas kredit, semester, jadwal, dan data akademik masih disimpan secara lokal.