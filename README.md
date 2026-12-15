# ccdp-09

Studi kelompok *Introduction to Design Patterns*. Delapan demo Java menunjukkan cara membaca desain, mendiagnosis dampak perubahan requirement, dan memilih solusi yang sesuai.

- [Rencana kerja dan alur pull request](PLAN.md)
- [Panduan belajar dan usulan delapan demo](docs/PANDUAN-BELAJAR.md)
- [Konvensi repositori untuk agen coding](AGENTS.md)

## Menjalankan demo

Gunakan JDK 21. Jalankan dari root repo setelah anggota tim mengisi folder demo yang dipilih. Contoh untuk poin 1:

```bash
javac --release 21 -d out/01-uml examples/01-uml/*.java
java -cp out/01-uml Main
```

Ganti semua kemunculan `01-uml` dengan nama folder topik yang ingin dijalankan. Setiap demo memakai `Main.java` sebagai titik masuk dan bisa dikompilasi sendiri.
