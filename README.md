# Aplikasi Mahasiswa

Aplikasi desktop berbasis **Java Swing** untuk mengelola data mahasiswa (CRUD: Tambah, Lihat, Ubah, dan Hapus) dengan arsitektur berlapis (**MVC + Service + DAO**). Project ini mengintegrasikan **Hibernate ORM** untuk akses database **MySQL**, **Spring IoC/Dependency Injection** untuk manajemen bean, serta **Spring AOP** untuk pencatatan log (*logging*) secara otomatis.

---

## Fitur Utama

- **Lihat Data (Read)**: Memuat dan menampilkan seluruh data mahasiswa (`NPM`, `Nama`, `Kelas`) dari database ke dalam tabel Swing (`JTable`).
- **Tambah Data (Create)**: Menyimpan data mahasiswa baru dengan validasi input agar tidak ada field yang kosong.
- **Ubah Data (Update)**: Memilih baris pada tabel untuk mengisi form secara otomatis, lalu memperbarui data di database.
- **Hapus Data (Delete)**: Menghapus data mahasiswa yang dipilih dari tabel dan database.
- **Spring IoC & Dependency Injection**: Perakitan dependensi `MahasiswaDAO` ke `MahasiswaService` dikelola melalui `applicationContext.xml`.
- **Automatic Logging (Spring AOP)**: Setiap pemanggilan method pada `MahasiswaService` diintersep oleh `LoggingAspect` (`MethodBeforeAdvice`) melalui `ProxyFactoryBean` dan dicetak ke konsol.
- **Auto-DDL Schema**: Tabel `tbl_mahasiswa` dibuat dan diperbarui secara otomatis oleh Hibernate (`hibernate.hbm2ddl.auto=update`).

---

## Teknologi yang Digunakan

| Teknologi | Versi | Keterangan |
| :--- | :--- | :--- |
| **Java SE** | 24 | Target kompilasi (`maven.compiler.release`) |
| **Java Swing** | Built-in | Antarmuka pengguna desktop (NetBeans GUI Builder) |
| **Apache Maven** | - | Manajemen build dan dependensi |
| **Hibernate ORM** | `6.4.4.Final` | ORM berbasis Jakarta Persistence (JPA) |
| **MySQL Connector/J** | `8.3.0` | Driver JDBC untuk database MySQL |
| **Spring Context** | `6.1.4` | Spring IoC Container & Dependency Injection |
| **Spring AOP** | `6.1.4` | Aspect-Oriented Programming (`MethodBeforeAdvice`) |

---

## Arsitektur Aplikasi

Alur eksekusi aplikasi mengikuti pemisahan tanggung jawab berlapis:

```text
app.Main
  └── view.MahasiswaView (Swing GUI)
        └── Controller.MahasiswaController
              └── Spring Context (applicationContext.xml)
                    └── ProxyFactoryBean ("mahasiswaService")
                          ├── aspect.LoggingAspect (Before Advice Logging)
                          └── service.MahasiswaService
                                └── dao.MahasiswaDAO
                                      └── config.HibernateUtil (SessionFactory)
                                            └── model.ModelMahasiswa <-> MySQL (tbl_mahasiswa)
```

---

## Struktur Direktori

```text
AplikasiMahasiswa/
├── pom.xml                                        # Konfigurasi Maven & dependensi
├── nbactions.xml                                  # Konfigurasi aksi Run/Debug NetBeans (app.Main)
└── src/
    └── main/
        ├── java/
        │   ├── app/
        │   │   └── Main.java                      # Entry point aplikasi
        │   ├── aspect/
        │   │   └── LoggingAspect.java             # Spring AOP MethodBeforeAdvice untuk logging
        │   ├── config/
        │   │   └── HibernateUtil.java             # Inisialisasi Hibernate SessionFactory
        │   ├── Controller/
        │   │   └── MahasiswaController.java       # Pengendali event UI & penghubung ke Service
        │   ├── dao/
        │   │   └── MahasiswaDAO.java              # Operasi CRUD Hibernate ke database
        │   ├── model/
        │   │   ├── ModelMahasiswa.java            # JPA Entity untuk tabel tbl_mahasiswa
        │   │   └── ModelHewan.java                # Model latihan tambahan (tidak dipakai di alur utama)
        │   ├── service/
        │   │   └── MahasiswaService.java          # Lapisan service (target DI & AOP)
        │   ├── view/
        │   │   ├── MahasiswaView.java             # Form GUI Swing
        │   │   └── MahasiswaView.form             # Metadata GUI Designer NetBeans
        │   └── com/mycompany/aplikasimahasiswa/
        │       └── AplikasiMahasiswa.java         # Kelas template bawaan NetBeans
        └── resources/
            ├── applicationContext.xml             # Konfigurasi Spring Beans & AOP Proxy
            └── hibernate.cfg.xml                  # Konfigurasi koneksi database & Hibernate
```

---

## Skema Database

Nama database: **`db_akademik`**  
Nama tabel: **`tbl_mahasiswa`** (dibuat otomatis oleh Hibernate saat aplikasi pertama kali dijalankan)

| Kolom | Tipe Data | Constraint |
| :--- | :--- | :--- |
| `id` | `INT` | `PRIMARY KEY`, `AUTO_INCREMENT` |
| `npm` | `VARCHAR(20)` | `NOT NULL` |
| `nama` | `VARCHAR(100)` | `NOT NULL` |
| `kelas` | `VARCHAR(20)` | `NOT NULL` |

---

## Prasyarat

Pastikan perangkat Anda telah terpasang:

1. **JDK 24** (atau sesuaikan `<maven.compiler.release>` di `pom.xml` jika menggunakan versi JDK lain yang kompatibel dengan Hibernate 6 & Spring 6, minimal JDK 17).
2. **Apache Maven** (atau menggunakan Maven bawaan NetBeans).
3. **MySQL Server** (misalnya MAMP, XAMPP, Laragon, atau MySQL native).
4. **Apache NetBeans** *(opsional, direkomendasikan untuk membuka GUI Form `.form`)*.

---

## Konfigurasi & Cara Menjalankan

### 1. Buat Database MySQL

Jalankan MySQL server, lalu buat database `db_akademik`:

```sql
CREATE DATABASE IF NOT EXISTS db_akademik;
```

### 2. Sesuaikan Konfigurasi Koneksi Database

Buka file `src/main/resources/hibernate.cfg.xml` dan sesuaikan port, username, serta password MySQL Anda:

```xml
<property name="hibernate.connection.url">jdbc:mysql://127.0.0.1:8889/db_akademik?useSSL=false&amp;allowPublicKeyRetrieval=true&amp;serverTimezone=Asia/Jakarta&amp;connectTimeout=5000</property>
<property name="hibernate.connection.username">root</property>
<property name="hibernate.connection.password">root</property>
```

> **Catatan:** Konfigurasi bawaan menggunakan port `8889` dan password `root` (pengaturan default MAMP di macOS). Jika menggunakan XAMPP/MySQL standar, ubah port menjadi `3306` dan sesuaikan passwordnya (misalnya dikosongkan).

### 3. Jalankan Aplikasi

#### Opsi A — Melalui Apache NetBeans
1. Buka project `AplikasiMahasiswa` di Apache NetBeans.
2. Klik **Clean and Build** untuk mengunduh dependensi Maven.
3. Klik **Run Project** (`F6`). Konfigurasi `nbactions.xml` sudah diarahkan ke main class `app.Main`.

#### Opsi B — Melalui Terminal (Maven CLI)
Jalankan perintah berikut dari direktori root project:

```bash
mvn clean compile
mvn exec:java -Dexec.mainClass="app.Main"
```

---

## Panduan Penggunaan Aplikasi

1. **Tambah Data**: Isi kolom **NPM**, **Nama**, dan **Kelas**, lalu klik tombol **Simpan**.
2. **Ubah Data**: Klik salah satu baris pada tabel mahasiswa agar data tampil di form, edit nilainya, lalu klik tombol **Ubah**.
3. **Hapus Data**: Klik baris mahasiswa yang ingin dihapus pada tabel, lalu klik tombol **Hapus**.

---

## Contoh Output Log Spring AOP

Setiap operasi yang memanggil method pada `MahasiswaService` (`getAll`, `simpan`, `update`, `hapus`) akan menghasilkan log di konsol seperti berikut:

```text
=================================================
[AOP LOG] Method yang dipanggil : simpan
[AOP LOG] Target Class          : MahasiswaService
=================================================
```
