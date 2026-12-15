# Rencana kerja kelompok

Isi nama atau username GitHub untuk Anggota A, B, dan C saat pembagian disepakati. Gunakan satu folder per poin. Nomor poin mengacu ke [panduan belajar](docs/PANDUAN-BELAJAR.md), yang memuat konsep, prasyarat, dan skenario demo masing-masing.

| Anggota | Poin dan folder | Fokus | Reviewer |
|---|---|---|---|
| A | 1 `01-uml`, 2 `02-modeling`, 4 `04-abstraction` | Fondasi. Hubungkan UML, perubahan model keranjang, dan kontrak Java dengan demo pendek. | C |
| B | 3 `03-diagnosis`, 5 `05-pattern-families`, 6 `06-strategy` | Diagnosis dan penerapan. Bandingkan versi checkout, buat tiga simulasi mini untuk poin 5, lalu demonstrasikan Strategy. | A |
| C | 7 `07-yagni`, 8 `08-library-review` | Evaluasi desain dan studi kasus. Poin 8 mencakup demo sebelum/sesudah, alasan keputusan per perubahan, dan review. | B |

C memegang dua poin karena studi kasus perpustakaan mencakup beberapa jenis perubahan sekaligus. Poin 5 cukup memakai tiga skenario kecil dalam satu demo supaya beban B tetap terjaga.

## Urutan kerja dan serah terima

1. **Mulai paralel.** A menyusun model dan notasi checkout, B menulis baseline diskon bercabang untuk poin 3, C menyusun contoh denda dan mencatat perilaku awal perpustakaan.
2. **Samakan konsep.** A membagikan istilah UML serta perbedaan kontrak dan implementasi. B memakai istilah itu di poin 5 dan 6. B membagikan hasil baseline dan cara menghitung dampak perubahan. C memakai cara analisis yang sama di poin 8.
3. **Demo silang.** Reviewer menjalankan setiap demo dari root repo, membandingkan keluaran aktual dengan contoh di PR, lalu memeriksa apakah argumen desain sesuai dengan perubahan yang diperagakan.

Dependensi di atas berlaku pada pemahaman dan hasil review. Setiap folder punya versi kelas minimalnya sendiri sehingga anggota bisa mengembangkan dan menjalankan demo secara mandiri.

## Struktur repo

```text
ccdp-09/
├── README.md
├── PLAN.md
├── AGENTS.md
├── .gitignore
├── docs/
│   └── PANDUAN-BELAJAR.md
└── examples/
    ├── 01-uml/
    ├── 02-modeling/
    ├── 03-diagnosis/
    ├── 04-abstraction/
    ├── 05-pattern-families/
    ├── 06-strategy/
    ├── 07-yagni/
    └── 08-library-review/
```

`PLAN.md` adalah rujukan manusia untuk penanggung jawab, urutan kerja, dan review. `AGENTS.md` memberi konvensi repo bagi agen coding. Setiap folder disiapkan dengan `.gitkeep` dan menjadi tempat `Main.java` serta kelas pendukung milik penanggung jawab.

## Alur GitHub

1. Mulai dari `main` terbaru. Buat satu branch per poin, misalnya `demo/01-uml` atau `demo/06-strategy`.
2. Commit demo ke branch tersebut. Push branch dan buka pull request ke `main`. Sebutkan nomor poin, masalah atau konsep yang ditunjukkan, keputusan desain, dan hasil menjalankan demo.
3. Minta review sesuai tabel. Setelah reviewer menjalankan demo dan komentar selesai, merge PR. Mulai poin berikutnya dari `main` terbaru bila bekerja berurutan.

Alur ini mengikuti [GitHub flow](https://docs.github.com/en/get-started/using-github/github-flow).

## Kriteria selesai per poin

- [ ] Demo dikompilasi dan dijalankan sendiri dengan perintah untuk foldernya.
- [ ] PR menunjukkan data input dan keluaran aktual yang membuktikan konsep. Untuk perbandingan desain, tampilkan hasil kasus lama dan dampak perubahan baru.
- [ ] Penulis menjelaskan relasi kelas atau alur pemanggilan yang relevan, keputusan desain, dan biaya yang muncul.
- [ ] Reviewer menjalankan contoh dan mencoba satu variasi input atau requirement yang relevan.
