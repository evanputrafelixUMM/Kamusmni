# Kamus Mini — JavaFX (Inggris → Indonesia)

Aplikasi GUI Java interaktif untuk mencari arti kata bahasa Inggris ke bahasa Indonesia, dibuat dengan **JavaFX** dan **`java.util.HashMap`**. Tampilan mengikuti "Contoh Tampilan Program" pada soal tugas.

## Anggota Kelompok

| No. | Nama | NIM             | 
|---|---|------------------------------|
| 1 | Nama anggota 1 | 202510370110206 |
| 2 | Nama anggota 2 | 202510370110207 |


## Fitur

- **Cari arti kata** – ketik kata Inggris di kolom *Kata*, klik **Terjemahkan** (atau tekan Enter), arti tampil di kolom *Terjemahan*.
- **HashMap** – 277 kosakata disimpan dalam `HashMap<String, String>` (syarat minimal 100). Pencarian memakai `get(k)`.
- **Tidak case-sensitive** – `Apple`, `APPLE`, dan `apple` memberi hasil yang sama.
- **Penanganan Exception** – jika `get(k)` bernilai `null`, program melempar `KataTidakDitemukanException`, lalu `catch` menampilkan peringatan **"Kata tidak ada di kamus"**.
- **Validasi input kosong** – muncul peringatan jika kolom kata belum diisi.

## Teknologi

- Java 17+ (JDK)
- JavaFX 21 (diunduh otomatis oleh Maven)
- Maven
- IntelliJ IDEA

## Struktur Proyek

```text
KamusMiniJavaFX/
├── .run/                         # konfigurasi Run IntelliJ (javafx:run)
├── screenshots/
├── src/main/java/com/kampus/kamusmini/
│   ├── Launcher.java             # titik masuk untuk tombol Run di IntelliJ
│   ├── MainApp.java              # GUI + HashMap + logika pencarian
│   └── KataTidakDitemukanException.java
├── pom.xml
└── README.md
```

## Cara Menjalankan di IntelliJ IDEA

1. Ekstrak proyek, lalu **File → Open** dan pilih folder `KamusMiniJavaFX` (yang berisi `pom.xml`). Pilih **Open as Project / Trust Project**.
2. Tunggu IntelliJ selesai mengunduh dependensi Maven (lihat progress di kanan bawah).
3. Pastikan JDK 17+ terpilih: **File → Project Structure → Project → SDK**.
4. Buka `Launcher.java`, klik ikon ▶ di samping `main()`, atau tekan **Shift + F10**.

> Jalankan lewat **`Launcher`**, bukan `MainApp`. Menjalankan `MainApp` langsung biasanya memunculkan error *"JavaFX runtime components are missing"*.

**Alternatif:** pilih konfigurasi **Kamus Mini (javafx run)** di pojok kanan atas IntelliJ, atau jalankan di terminal:

```bash
mvn javafx:run
```

### Jika ada masalah

| Masalah | Solusi |
|---|---|
| Kode merah / import `javafx` tidak ditemukan | Klik kanan `pom.xml` → **Maven → Reload project** |
| `release version 17 not supported` | Ubah SDK proyek ke JDK 17 atau lebih baru |
| *JavaFX runtime components are missing* | Jalankan dari `Launcher`, bukan `MainApp` |

## Penerapan HashMap

```java
private final Map<String, String> kamus = new HashMap<>();

kamus.put("apple", "apel");   // key = kata Inggris, value = arti Indonesia
String arti = kamus.get("apple");
```

## Penanganan Kata Tidak Ditemukan

```java
try {
    String arti = kamus.get(kataBersih);

    if (arti == null) {
        throw new KataTidakDitemukanException(kataBersih);
    }
    outputArti.setText(arti);
} catch (KataTidakDitemukanException ex) {
    outputArti.clear();
    tampilkanPeringatan("Kata tidak ada di kamus");
}
```

## Screenshot

Simpan screenshot di folder `screenshots/` dengan nama berikut.

### Tampilan utama
![Tampilan utama](screenshots/tampilan-utama.png)

### Kata ditemukan
![Hasil terjemahan](screenshots/hasil-terjemahan.png)

### Kata tidak ditemukan
![Peringatan](screenshots/kata-tidak-ditemukan.png)

## Contoh Pengujian

| Input | Hasil |
|---|---|
| `apple` | apel |
| `BOOK` | buku |
| `water` | air |
| `qwertyxyz` | Peringatan "Kata tidak ada di kamus" |
| (kosong) | Peringatan agar mengisi kata |

Copyright by UMM 2026
