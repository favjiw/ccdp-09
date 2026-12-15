# Panduan belajar Introduction to Design Patterns

Bayangkan checkout yang awalnya hanya menjumlahkan harga barang. Ketika muncul diskon member, sebuah kondisi tambahan mungkin cukup. Setelah aturan promo terus bertambah, perubahan kecil mulai menyentuh metode yang dipakai semua diskon. Di situlah kamu punya masalah desain yang bisa diamati. Sepanjang panduan ini, gunakan urutan yang sama: baca kode, coba sebuah perubahan requirement, telusuri dampaknya, lalu bandingkan pilihan desain.

Panduan ini mengikuti delapan poin pembelajaran dari materi Adam Mukharil Bachtiar. Setiap bagian berakhir dengan rancangan demo untuk dikerjakan oleh penanggung jawab di [rencana kerja](../PLAN.md). Angka memakai rupiah bulat dan skenario sengaja dipilih agar mudah dihitung manual. Kode produksi yang menangani uang tetap memerlukan aturan tentang satuan, validasi, dan pembulatan.

## Bekal Java yang perlu dikuasai

**Menjalankan program dan mengikuti alur eksekusi.** `javac` mengompilasi sumber `.java` menjadi berkas `.class`. `java` menjalankan class yang memiliki `public static void main(String[] args)` dengan lokasi hasil kompilasi sebagai classpath. Jadikan `main` tempat membuat data contoh, menjalankan satu skenario, dan mencetak hasilnya. Mulai latihan dengan menebak nilai yang dicetak, lalu cocokkan prediksimu dengan hasil program. Lihat perintah di [README repo](../README.md).

**Class, object, dan constructor.** Class mendefinisikan data dan perilaku. Objek adalah instance yang menyimpan nilainya sendiri. Dua objek `Item` bisa punya harga berbeda meskipun bertipe sama. Ekspresi `new Item(20_000)` membuat objek dan menjalankan constructor yang menerima harga awal. Bedakan field yang disimpan sepanjang hidup objek, variabel lokal yang hidup dalam satu pemanggilan method, dan parameter yang menerima input pemanggilan. Berlatihlah dengan menggambar dua objek dan mencatat nilai field masing-masing. [Dev.java · Classes and Objects](https://dev.java/learn/language/oop/classes-objects/)

**Method, tipe, dan enkapsulasi.** Pada deklarasi `public long subtotal()`, `public` menyatakan akses, `long` tipe hasil, `subtotal` nama method, dan tanda kurung menandai daftar parameter kosong. Field `private` melindungi detail internal class. Method publik memberi pemanggil cara yang terkendali untuk membaca atau mengubah keadaan. Java juga punya `protected` yang memberi akses dalam package yang sama dan pada subclass, dengan batas tambahan untuk akses subclass lintas package. `this` merujuk pada objek yang sedang menjalankan method atau constructor. [Dev.java · Object-Oriented Programming](https://dev.java/learn/language/oop/)

**Koleksi dan percabangan.** `List<Item>` menyatakan daftar yang berisi referensi ke objek `Item`. `ArrayList<Item>` adalah salah satu implementasinya. Enhanced `for` mengunjungi tiap elemen dan cocok untuk menjumlahkan harga. Pada percabangan Java, `String.equals()` membandingkan isi teks, sedangkan `==` pada referensi membandingkan identitas objek. Untuk latihan, coba prediksi subtotal daftar kosong, satu item, dan dua item, lalu tuliskan perilaku yang diharapkan untuk kode diskon yang tidak dikenal. [Dev.java · Collections Framework](https://dev.java/learn/api/collections-and-streams/collections-framework/)

**Kontrak, pewarisan, dan polimorfisme.** Interface mendefinisikan operasi yang bisa dipanggil melalui tipe tersebut. Untuk latihan ini, cukup gunakan interface dengan deklarasi method. Class yang memakai `implements` memenuhi kontrak itu. Class yang memakai `extends` mewarisi dari superclass. Abstract class bisa menyimpan state dan menyediakan method bersama sekaligus mewajibkan subclass melengkapi operasi tertentu. `@Override` membantu compiler memeriksa bahwa method memang menggantikan deklarasi yang cocok. Jika tipe variabel adalah interface, implementasi method instance yang berjalan ditentukan oleh objek yang dirujuk saat runtime. [Dev.java · Interfaces](https://dev.java/learn/interfaces/) · [Dev.java · Inheritance](https://dev.java/learn/inheritance/)

**Pengujian sederhana dan refactoring.** Satu pemeriksaan membutuhkan input, hasil yang diharapkan, dan hasil aktual. Misalnya subtotal Rp100.000 dengan diskon 10% seharusnya menghasilkan Rp90.000. Untuk demo konsol, perbandingan bisa dicetak atau diperiksa dengan kondisi yang melempar `AssertionError` saat hasil menyimpang. Gunakan input lama yang sama untuk desain sebelum dan sesudah perubahan. Memindahkan tanggung jawab sambil menjaga perilaku yang bisa diamati adalah refactoring. Menambah aturan diskon adalah perubahan fitur. Jalankan pemeriksaan lama sebelum menambahkan fitur supaya kamu bisa membedakan efek keduanya.

## 1. Membaca kode dan class diagram UML

**Slide 2–7.** Prasyaratnya class, objek, field, method, parameter, koleksi, dan akses. Pelajari `extends` dan `implements` sebelum membaca panah dengan segitiga berongga.

Mulailah dari kotak class. Bagian pertama berisi nama, bagian kedua atribut, dan bagian ketiga operasi. Tanda `+` berarti publik, `-` privat, dan `#` protected. Dalam `+total(cart: Cart): long`, nama parameter ditulis sebelum tipenya. Saat diterjemahkan ke Java, tipenya mendahului nama parameter.

| Relasi | Notasi pada slide | Cara mengenalinya di Java |
|---|---|---|
| Association | Garis utuh | `Cart` menyimpan daftar `Item` sebagai field. Relasinya bertahan setelah method selesai. |
| Dependency | Panah putus-putus | `CheckoutService` menerima `Cart` melalui parameter untuk menghitung total. Pada contoh ini referensinya hanya dipakai selama pemanggilan. |
| Inheritance atau generalization | Garis utuh dengan segitiga kosong menuju superclass | `EmailNotification extends Notification`. |
| Realization | Garis putus-putus dengan segitiga kosong menuju interface | `MemberDiscount implements DiscountStrategy`. |

Angka di ujung garis menunjukkan multiplicity. `1..*` berarti minimal satu. Field bertipe `List<Item>` sendiri masih bisa berisi nol elemen. Jika diagram menyatakan `1..*`, tetapkan dan tunjukkan cara desain menjaga syarat tersebut. Jika keranjang kosong memang sah, gunakan `0..*` dan catat alasannya. [OMG · Spesifikasi UML 2.5.1](https://www.omg.org/spec/UML/About-UML/)

**Demo Java yang diusulkan.** Di `01-uml`, buat model `Item`, `Cart`, dan `CheckoutService` dengan dua harga Rp20.000 dan Rp30.000. Harapkan subtotal Rp50.000. Lengkapi diagram dengan contoh kecil tentang inheritance dan realization, misalnya notifikasi yang memiliki turunan dan kontrak diskon yang memiliki implementasi. Saat demo, tunjuk field, parameter, `extends`, dan `implements` langsung pada kode dan cocokkan dengan panahnya. Bisakah kamu menjelaskan perbedaan tipe yang disimpan dan tipe yang sekadar diterima?

## 2. Mengubah requirement menjadi model class

**Slide 8.** Prasyaratnya membaca diagram dari poin 1, memahami enkapsulasi, dan bisa menulis contoh input serta hasil.

Ambil kandidat class dari benda atau peran yang disebut dalam requirement, kemudian beri tiap class data dan tanggung jawab. Untuk checkout sederhana, `Item` mengetahui harga barang, `Cart` menghitung subtotal dari isinya, dan `CheckoutService` mengelola langkah checkout. Setelah relasinya digambar, pilih satu requirement baru dan ikuti jalurnya melalui diagram. Pertanyaan pentingnya adalah class mana yang paling masuk akal mengetahui data baru dan class mana yang perlu menyesuaikan perilaku.

**Demo Java yang diusulkan.** Di `02-modeling`, gambarkan model awal dan sesudah requirement “setiap barang di keranjang bisa punya kuantitas”. Tentukan apakah kuantitas berada di `Item` atau di objek baris keranjang seperti `CartLine`. Jika `Item` mewakili produk yang bisa dipakai banyak keranjang, kuantitas milik baris keranjang konsumen tersebut. Peragakan dua unit barang Rp20.000 dan satu unit barang Rp30.000 dengan subtotal Rp70.000. Tunjukkan jalur kalkulasi dan bagian yang berubah pada skenario tersebut.

## 3. Mendiagnosis masalah sebelum menamai pattern

**Slide 9–12 dan 14.** Prasyaratnya percabangan, perbandingan teks, penelusuran method, dan pemeriksaan output.

Mulai dari versi checkout yang langsung mengambil subtotal. Berikutnya, bayangkan `total()` menerima jenis diskon dan memiliki cabang member, flash sale, dan pengguna baru. Untuk menguji desain, tambahkan satu perubahan yang konkret, misalnya aturan promo dengan perhitungan baru. Catat metode dan lokasi yang harus diedit, pengujian lama yang perlu diulang, dan apakah tim perlu menyentuh method yang sama untuk membuat promo lain. Gejalanya bisa berupa cabang yang bertambah. Akar masalahnya adalah tanggung jawab menjalankan checkout dan memilih serta menjalankan semua aturan diskon terkumpul di satu method.

Saat membahas sebuah pattern, uraikan empat unsur. **Nama** memberi istilah bersama. **Masalah** memuat situasi dan alasan perubahan terasa mahal. **Solusi** menjelaskan pembagian class dan relasinya. **Konsekuensi** menunjukkan manfaat dan biaya yang muncul. Untuk checkout, biaya dari memisahkan aturan adalah tambahan class dan keputusan tentang siapa yang memasok aturan aktif.

**Demo Java yang diusulkan.** Di `03-diagnosis`, buat baseline yang menggunakan percabangan. Pada subtotal Rp100.000, demonstrasikan tanpa diskon, member 10%, flash 20%, dan pengguna baru potongan Rp5.000. Hasil yang diharapkan berturut-turut Rp100.000, Rp90.000, Rp80.000, dan Rp95.000. Sebelum membuat variasi promo, prediksi perubahan yang diperlukan. Tunjukkan lokasi edit dan ulangi pemeriksaan kasus lama. Baseline ini menjadi bahan pembanding untuk poin 6.

## 4. Memakai abstraksi agar implementasi bisa ditukar

**Slide 5–7 dan 19.** Prasyaratnya tipe referensi, constructor, interface, abstract class, dan polimorfisme.

Pada `List<Item> items = new ArrayList<>()`, kode setelah deklarasi bisa memanggil operasi `List`. Objek yang mengerjakan operasi tersebut adalah `ArrayList`. Cara baca yang sama berlaku pada `NotificationSender` dan `EmailSender`. Jika service menyimpan tipe `NotificationSender` lalu objeknya dikirim lewat constructor, service hanya perlu mengetahui operasi pengiriman yang tersedia. Pihak pemanggil bertanggung jawab membuat dan memasok implementasi yang sesuai. Teknik memasok dependensi lewat constructor disebut *constructor injection* dan bisa dilakukan langsung dengan Java.

Pilih kontrak berdasarkan operasi yang dibutuhkan pemanggil. Sebuah abstract class cocok ketika beberapa turunan perlu berbagi state atau langkah yang sama. Interface cocok untuk memberi kontrak yang dapat dipenuhi oleh berbagai class. Pada demo ini, menukar implementasi juga memberi cara memeriksa perilaku service memakai fake yang merekam data di memori.

**Demo Java yang diusulkan.** Di `04-abstraction`, usulkan kontrak `NotificationSender` dan dua implementasi yang mencetak keluaran berbeda atau merekam pesan. Buat dua instance dari service yang sama, masing-masing menerima satu implementasi. Kirim pesan yang sama dan periksa kanal atau rekaman yang dihasilkan. Tunjukkan perbedaan antara tipe field di service dan objek yang diberikan saat menjalankan program.

## 5. Mengenali tiga keluarga pattern dari akar masalah

**Slide 15–18.** Prasyaratnya constructor dan `new`, field dengan tipe interface, delegasi, serta kemampuan menelusuri siapa membuat objek, siapa memanggil siapa, dan siapa menentukan perilaku.

| Keluarga | Pertanyaan diagnosis | Bentuk solusi yang bisa diperagakan | Biaya yang perlu diamati |
|---|---|---|---|
| Creational | Siapa menentukan objek konkret yang dibuat dan bagaimana? | Pemanggil meminta sebuah produk lewat satu tempat pembuatan. Aturan pemilihan jenis pengirim bisa dipusatkan di situ. | Pencipta objek menjadi langkah tambahan saat menelusuri alur. |
| Structural | Bagaimana dua class atau API yang bentuknya berbeda bisa bekerja bersama? | Adapter menerjemahkan kontrak aplikasi ke kontrak yang diminta vendor, termasuk bentuk data. | Adapter perlu dipelihara bersama aturan penerjemahannya. |
| Behavioral | Siapa menjalankan perilaku tertentu atau menerima pemberitahuan? | Beberapa objek menjalankan tugas lewat kontrak bersama. Pemanggil mendelegasikan aturan atau memberi tahu penerima yang sesuai. | Distribusi pekerjaan menambah jumlah pemanggilan yang perlu ditelusuri. |

`if/else` bisa menjadi petunjuk untuk lebih dari satu keluarga. Jika cabang menentukan jenis objek yang dibuat, periksa masalah Creational. Jika cabang menjalankan algoritme yang berbeda, periksa masalah Behavioral. Lihat apa yang dikendalikan cabang dan siapa yang harus berubah. Komponen di tabel adalah contoh struktur yang cocok untuk skenario tersebut. [Refactoring.Guru · Katalog Design Patterns](https://refactoring.guru/design-patterns/catalog)

**Demo Java yang diusulkan.** Di `05-pattern-families`, buat tiga skenario pendek dalam satu `Main`. Untuk Creational, minta objek pengirim email dan SMS dari satu pembuat. Untuk Structural, kirim kode barang ke kontrak aplikasi dan periksa data yang diterima fake vendor label. Untuk Behavioral, kirim satu kejadian kepada dua penerima lokal dan periksa bahwa keduanya dipanggil. Saat presentasi, sebutkan bagian kode yang menangani pembuatan, penerjemahan, dan koordinasi.

## 6. Menerapkan Strategy pada checkout

**Slide 11–14, 18–19.** Prasyaratnya baseline pada poin 3, polimorfisme dan memasok implementasi pada poin 4, serta diagnosis masalah Behavioral pada poin 5.

`CheckoutService` adalah *context*. Ia menghitung subtotal lewat `Cart` dan mendelegasikan langkah diskon ke `DiscountStrategy.apply(subtotal)`. Setiap implementasi menjawab pertanyaan yang sama, yaitu berapa total setelah aturan itu dijalankan. Karena operasi yang dipanggil sama, pemanggil dapat memasok `MemberDiscount`, `FlashSaleDiscount`, atau strategi lain ke constructor. Tempat yang merangkai objek tetap perlu memilih strategi. Dengan demikian, penambahan promo dapat menyentuh class strategi baru dan titik pemilihan, sementara metode checkout tetap sama.

Coba bedakan efek desainnya lewat dua pemeriksaan. Panggil satu strategi secara terpisah untuk memeriksa rumusnya. Lalu jalankan checkout dengan strategi yang sama untuk memeriksa bahwa service meneruskan subtotal yang benar. Strategy membantu ketika variasi algoritme ikut bertambah dan wajar diuji masing-masing. [Refactoring.Guru · Strategy](https://refactoring.guru/design-patterns/strategy)

**Demo Java yang diusulkan.** Di `06-strategy`, gunakan input dan target lama dari poin 3 untuk membandingkan hasil. Beri juga representasi eksplisit untuk checkout tanpa diskon. Setelah hasil lama cocok, coba strategi baru yang memberi diskon 15% pada subtotal Rp100.000. Harapkan Rp85.000. Tunjukkan class baru dan lokasi objek dipilih, lalu periksa bahwa `total()` dan implementasi lama tetap menghasilkan perilaku yang sama untuk kasus sebelumnya.

## 7. Mengukur biaya abstraksi dan menerapkan YAGNI

**Slide 20–23.** Prasyaratnya memahami abstraksi, mengikuti beberapa pemanggilan method, dan membandingkan desain dengan pengujian input yang sama.

Untuk satu aturan denda, sebuah `calculate()` bisa memperlihatkan rumus dalam satu tempat. Desain berlapis bisa membuat pemanggil melewati service, factory, interface, lalu implementasi. Jika yang dibutuhkan hari ini hanya satu rumus, setiap lapisan tambahan membawa waktu baca dan pemeliharaan. YAGNI (*You Aren't Gonna Need It*) mengajak kita menunda desain untuk kebutuhan yang masih berupa dugaan dan melakukan refactoring ketika perubahan konkret muncul. Satu implementasi tetap bisa punya alasan konkret untuk memakai interface, seperti kebutuhan mengganti layanan eksternal dengan fake pada unit test. [Martin Fowler · Yagni](https://martinfowler.com/bliki/Yagni.html)

Sebelum menambah lapisan, jawab pertanyaan ini dalam konteks perubahan tertentu.

1. Masalah apa yang diselesaikan sekarang?
2. Perubahan mana yang menjadi lebih mudah?
3. Apakah versi yang lebih sederhana memenuhi kebutuhan?
4. Berapa usaha menambah lapisan tersebut nanti saat dibutuhkan?

**Demo Java yang diusulkan.** Di `07-yagni`, bandingkan denda sederhana dengan varian melalui factory dan interface. Gunakan tagihan Rp100.000 selama 3 hari dengan denda 1% per hari. Keduanya harus menghasilkan Rp3.000. Tunjukkan jalur dari pemanggil sampai rumus pada masing-masing desain dan hitung berapa definisi yang perlu dibaca. Setelah itu sebutkan satu requirement konkret yang akan membuat pemisahan aturan layak dipertimbangkan.

## 8. Menganalisis kasus perpustakaan dan meninjau hasil AI

**Slide 25–29.** Prasyaratnya membedakan tiga keluarga, memetakan lokasi perubahan, menilai biaya layer, dan memahami fungsi fake dalam pengujian.

Baca alur `pinjam()` per langkah: menandai status buku, membuat pengirim berdasarkan kanal, menyiapkan permintaan label vendor, dan memanggil komponen lain. Catatan slide menyatakan bahwa blok pilihan kanal juga ada di `kembalikan()`. Saat membaca usulan Telegram, pisahkan berapa lokasi pemilihan kanal lama yang perlu diedit dari jumlah class baru yang mungkin harus ditambahkan. Lalu tanyakan apa yang dilihat pengguna apabila peminjaman mendukung kanal baru dan pengembalian belum mendukungnya.

Ada perubahan lain yang menyentuh batas berbeda. Label vendor berkaitan dengan penyambungan dua kontrak. Pembaruan stok, statistik, dan rekomendasi berkaitan dengan koordinasi beberapa pekerjaan. Tentukan apakah tiap area memang perlu diubah berdasarkan requirement. Pertimbangkan juga kapan kebutuhan dibutuhkan dan apakah opsi yang lebih ringkas bisa mempertahankan hasil yang diperlukan. Untuk pengujian, fake bisa merekam pengiriman tanpa jaringan dan membantu memeriksa jumlah panggilan, isi pesan, serta kanal yang dipakai.

**Demo Java yang diusulkan.** Di `08-library-review`, buat simulasi lokal versi awal untuk pinjam dan kembali dengan email dan WhatsApp. Usulkan versi yang memusatkan pemilihan pengirim, lalu coba Telegram dari kedua alur. Periksa pesan dan hasil alur lama, keluaran kanal baru, serta keadaan buku sebelum dan sesudah operasi. Untuk perubahan vendor, penerima laporan, dan interface lain dari latihan, catat kebutuhan, usulan desain, dan alasan menerima atau menundanya. Implementasi inti demo cukup menunjukkan perubahan kanal dan bukti perilakunya.

**Latihan menulis prompt dan review.** Buat prompt yang mendeskripsikan duplikasi pemilihan kanal, menyebut kebutuhan Telegram pada kedua operasi, dan menetapkan perilaku lama yang harus terjaga. Sertakan batasan demo lokal dan bukti yang perlu ditampilkan. Saat meninjau hasil AI, ikuti alur pinjam dan kembali dari titik masuk, bandingkan output dan perubahan state, cek bahwa kedua operasi memakai aturan pemilihan yang sama, lalu minta alasan untuk setiap lapisan baru. Jika sebuah lapisan diklaim mempermudah pengujian, minta contoh pemeriksaan yang terbantu olehnya.

## Sumber utama

Adam Mukharil Bachtiar, *Introduction to Design Patterns: from problems to patterns*, materi sesi 9. Slide 2–8 membahas UML, 9–14 studi checkout, 15–18 keluarga pattern, 19–23 abstraksi dan YAGNI, dan 25–29 refleksi kasus perpustakaan.
