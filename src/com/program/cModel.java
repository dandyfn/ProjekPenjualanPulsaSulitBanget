package com.program;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;

import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 * cModel = semua urusan database ada di sini.
 *
 * Pola yang dipakai di seluruh class ini:
 * 1. koneksi()      -> membuka koneksi baru ke MySQL.
 * 2. PreparedStatement dengan tanda "?" -> isian pengguna tidak pernah
 *    digabung langsung ke teks SQL, jadi aman dari SQL Injection.
 * 3. try-with-resources "try ( ... )" -> koneksi, statement, dan result set
 *    otomatis ditutup walaupun terjadi error.
 */
public class cModel {
    private static final String DB_URL = "jdbc:mysql://localhost:3306/dbbarang";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "";

    // Akun admin. Database belum punya tabel admin, jadi untuk sementara
    // disimpan di sini. Ganti sesuai kebutuhan kelompokmu.
    public static final String ADMIN_USERNAME = "admin";
    public static final String ADMIN_PASSWORD = "admin123";

    // Batas saldo mitra: request saldo hanya boleh jika saldo <= 100.000
    public static final int BATAS_REQUEST_SALDO = 100000;

    // Hasil proses daftar / transaksi
    public static final int BERHASIL = 0;
    public static final int SUDAH_DIPAKAI = 1;
    public static final int GAGAL = 2;
    public static final int SALDO_TIDAK_CUKUP = 3;
    public static final int SUDAH_DIPROSES = 4;

    // supaya pesan "gagal koneksi" tidak muncul berkali-kali beruntun
    private static long waktuErrorTerakhir = 0;

    // =====================================================================
    // KONEKSI & HELPER
    // =====================================================================

    private static Connection koneksi() throws SQLException {
        try {
            // Connector/J 8 dan 9 memakai nama class ini.
            // Kalau tidak ketemu, DriverManager tetap mencoba memuat driver otomatis.
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            // abaikan
        }
        try {
            return DriverManager.getConnection(DB_URL, USERNAME, PASSWORD);
        } catch (SQLException e) {
            tampilkanErrorKoneksi(e);
            throw e;
        }
    }

    private static void tampilkanErrorKoneksi(SQLException e) {
        e.printStackTrace();
        long sekarang = System.currentTimeMillis();
        if (sekarang - waktuErrorTerakhir > 5000) {
            waktuErrorTerakhir = sekarang;
            JOptionPane.showMessageDialog(null,
                "Gagal terhubung ke database:\n" + e.getMessage()
                + "\n\nPastikan MySQL di XAMPP sudah Start dan database 'dbbarang' ada.",
                "Koneksi Database", JOptionPane.ERROR_MESSAGE);
        }
    }

    /** Mengisi tanda "?" di query secara berurutan. */
    private static void isiParameter(PreparedStatement ps, Object... parameter) throws SQLException {
        for (int i = 0; i < parameter.length; i++) {
            if (parameter[i] == null) {
                ps.setNull(i + 1, Types.VARCHAR);
            } else {
                ps.setObject(i + 1, parameter[i]);
            }
        }
    }

    /** Menjalankan SELECT dan memasukkan hasilnya ke tabel (urutan kolom = urutan SELECT). */
    private static DefaultTableModel ambilTabel(String[] judulKolom, String sql, Object... parameter) {
        DefaultTableModel tm = new DefaultTableModel(null, judulKolom);
        try (Connection con = koneksi();
             PreparedStatement ps = con.prepareStatement(sql)) {
            isiParameter(ps, parameter);
            try (ResultSet rs = ps.executeQuery()) {
                int jumlahKolom = judulKolom.length;
                while (rs.next()) {
                    Object[] baris = new Object[jumlahKolom];
                    for (int i = 0; i < jumlahKolom; i++) {
                        baris[i] = rs.getObject(i + 1);
                    }
                    tm.addRow(baris);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return tm;
    }

    /** Menjalankan SELECT yang hasilnya satu angka, misalnya COUNT(*). */
    private static int ambilAngka(String sql, Object... parameter) {
        try (Connection con = koneksi();
             PreparedStatement ps = con.prepareStatement(sql)) {
            isiParameter(ps, parameter);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }

    /** Menjalankan SELECT satu baris dan mengembalikan isinya, atau null jika tidak ada. */
    private static Object[] ambilSatuBaris(String sql, Object... parameter) {
        try (Connection con = koneksi();
             PreparedStatement ps = con.prepareStatement(sql)) {
            isiParameter(ps, parameter);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    int n = rs.getMetaData().getColumnCount();
                    Object[] baris = new Object[n];
                    for (int i = 0; i < n; i++) {
                        baris[i] = rs.getObject(i + 1);
                    }
                    return baris;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    /** Menjalankan INSERT / UPDATE / DELETE. Mengembalikan jumlah baris yang berubah (-1 jika error). */
    private static int ubahData(String sql, Object... parameter) {
        try (Connection con = koneksi();
             PreparedStatement ps = con.prepareStatement(sql)) {
            isiParameter(ps, parameter);
            return ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
            return -1;
        }
    }

    /** Mengubah kata kunci pencarian menjadi pola LIKE, misalnya "dan" -> "%dan%". */
    private static String pola(String kataKunci) {
        return "%" + (kataKunci == null ? "" : kataKunci.trim()) + "%";
    }

    // =====================================================================
    // LOGIN & DAFTAR
    // =====================================================================

    /** Mengembalikan idCustomer jika no HP dan password cocok, atau null jika salah. */
    public static Integer loginpelanggan(String noHp, String password) {
        Object[] hasil = ambilSatuBaris(
            "SELECT idCustomer FROM vwcustomer WHERE nomorHpCustomer = ? AND passwordCustomer = ?",
            noHp, password);
        return hasil == null ? null : ((Number) hasil[0]).intValue();
    }

    /** Mengembalikan {idMitra, statusVerifikasi} jika email dan password cocok, atau null. */
    public static Object[] loginmitra(String email, String password) {
        Object[] hasil = ambilSatuBaris(
            "SELECT idMitra, statusVerifikasi FROM vwallmitra WHERE emailMitra = ? AND passwordMitra = ?",
            email, password);
        if (hasil == null) {
            return null;
        }
        return new Object[] { ((Number) hasil[0]).intValue(), String.valueOf(hasil[1]) };
    }

    public static boolean loginadmin(String username, String password) {
        return ADMIN_USERNAME.equals(username) && ADMIN_PASSWORD.equals(password);
    }

    public static int daftarpelanggan(String nama, String noHp, String password) {
        // cek ke tabel asli (bukan view) karena nomor HP unik untuk semua akun, termasuk yang dihapus
        if (ambilAngka("SELECT COUNT(*) FROM tblcustomer WHERE nomorHpCustomer = ?", noHp) > 0) {
            return SUDAH_DIPAKAI;
        }
        int hasil = ubahData(
            "INSERT INTO tblcustomer (namaCustomer, nomorHpCustomer, passwordCustomer, emailCustomer, statusAktif) "
            + "VALUES (?, ?, ?, NULL, '1')",
            nama, noHp, password);
        // trigger insertpulsakuotacustomer otomatis membuat saldo pulsa & kuota = 0
        return hasil == 1 ? BERHASIL : GAGAL;
    }

    public static int daftarmitra(String nama, String email, String password) {
        if (ambilAngka("SELECT COUNT(*) FROM tblmitra WHERE emailMitra = ?", email) > 0) {
            return SUDAH_DIPAKAI;
        }
        int hasil = ubahData(
            "INSERT INTO tblmitra (namaMitra, emailMitra, passwordMitra, statusVerifikasi, statusAktif) "
            + "VALUES (?, ?, ?, '0', '1')",
            nama, email, password);
        // trigger insertsaldomitra otomatis membuat saldo mitra = 0
        return hasil == 1 ? BERHASIL : GAGAL;
    }

    // =====================================================================
    // ADMIN - BERANDA (angka ringkasan)
    // =====================================================================

    public static int hitungmitraterverifikasi() {
        return ambilAngka("SELECT COUNT(*) FROM vwmitraterverifikasi");
    }

    public static int hitungmitratidakterverifikasi() {
        return ambilAngka("SELECT COUNT(*) FROM vwmitranonverifikasi");
    }

    public static int hitungpelanggan() {
        return ambilAngka("SELECT COUNT(*) FROM vwcustomer");
    }

    public static int hitungtransaksipulsaselesai() {
        return ambilAngka("SELECT COUNT(*) FROM vwdonetransaksipulsa");
    }

    public static int hitungtransaksipaketselesai() {
        return ambilAngka("SELECT COUNT(*) FROM vwdonetransaksipaket");
    }

    public static int hitungtransaksisaldoundur() {
        return ambilAngka("SELECT COUNT(*) FROM vwpendingtransaksisaldo");
    }

    // =====================================================================
    // ADMIN - DATA MITRA & CUSTOMER
    // =====================================================================

    /** Kolom 0 = idSaldoMitra, kolom 1 = idMitra (disembunyikan di tabel). */
    public static DefaultTableModel ambilsemuasaldomitra(String kataKunci) {
        return ambilTabel(
            new String[] {"ID Saldo Mitra", "ID Mitra", "Nama", "Email", "Saldo"},
            "SELECT idSaldoMitra, idMitra, namaMitra, emailMitra, saldoMitra FROM vwsaldomitra "
            + "WHERE namaMitra LIKE ? OR emailMitra LIKE ? ORDER BY namaMitra",
            pola(kataKunci), pola(kataKunci));
    }

    public static DefaultTableModel ambilsemuasaldomitra() {
        return ambilsemuasaldomitra("");
    }

    /** Hapus = menonaktifkan (statusAktif '0'), supaya riwayat transaksinya tetap ada. */
    public static boolean hapusmitra(int idMitra) {
        return ubahData("UPDATE tblmitra SET statusAktif = '0' WHERE idMitra = ?", idMitra) == 1;
    }

    /** Kolom 0 = idPulsaKuotaCustomer, kolom 1 = idCustomer (disembunyikan di tabel). */
    public static DefaultTableModel ambilpulsakuotapelanggan(String kataKunci) {
        return ambilTabel(
            new String[] {"ID", "ID Customer", "Nama", "No HP", "Pulsa", "Kuota (GB)"},
            "SELECT idPulsaKuotaCustomer, idCustomer, namaCustomer, nomorHpCustomer, pulsaCustomer, kuotaCustomer "
            + "FROM vwpulsakuotacustomer WHERE namaCustomer LIKE ? OR nomorHpCustomer LIKE ? ORDER BY namaCustomer",
            pola(kataKunci), pola(kataKunci));
    }

    public static boolean hapuspelanggan(int idCustomer) {
        return ubahData("UPDATE tblcustomer SET statusAktif = '0' WHERE idCustomer = ?", idCustomer) == 1;
    }

    // =====================================================================
    // ADMIN - PAKET
    // =====================================================================

    /** filter: "all", "active", atau "nonactive" (sama dengan nilai radio button). */
    public static DefaultTableModel ambilpaket(String filter, String kataKunci) {
        String syaratStatus = "";
        if ("active".equals(filter)) {
            syaratStatus = " AND statusAktif = '1'";
        } else if ("nonactive".equals(filter)) {
            syaratStatus = " AND statusAktif = '0'";
        }
        return ambilTabel(
            new String[] {"ID", "Nama Paket", "Kuota (GB)", "Harga", "Status"},
            "SELECT idPaket, namaPaket, kuota, hargaPaket, "
            + "IF(statusAktif = '1', 'Aktif', 'Tidak Aktif') FROM tblpaket "
            + "WHERE namaPaket LIKE ?" + syaratStatus + " ORDER BY idPaket DESC",
            pola(kataKunci));
    }

    /** Paket aktif untuk dibeli pelanggan. */
    public static DefaultTableModel ambilpaketaktif() {
        return ambilTabel(
            new String[] {"ID", "Nama Paket", "Kuota (GB)", "Harga"},
            "SELECT idPaket, namaPaket, kuota, hargaPaket FROM vwpaketaktif ORDER BY hargaPaket");
    }

    /** {idPaket, namaPaket, deskripsiPaket, kuota, hargaPaket, statusAktif} atau null. */
    public static Object[] ambildetailpaket(int idPaket) {
        return ambilSatuBaris(
            "SELECT idPaket, namaPaket, deskripsiPaket, kuota, hargaPaket, statusAktif FROM tblpaket WHERE idPaket = ?",
            idPaket);
    }

    public static boolean tambahpaket(String nama, String deskripsi, int kuota, int harga, boolean aktif) {
        return ubahData(
            "INSERT INTO tblpaket (namaPaket, deskripsiPaket, kuota, hargaPaket, statusAktif) VALUES (?, ?, ?, ?, ?)",
            nama, deskripsi, kuota, harga, aktif ? "1" : "0") == 1;
    }

    public static boolean ubahpaket(int idPaket, String nama, String deskripsi, int kuota, int harga, boolean aktif) {
        return ubahData(
            "UPDATE tblpaket SET namaPaket = ?, deskripsiPaket = ?, kuota = ?, hargaPaket = ?, statusAktif = ? WHERE idPaket = ?",
            nama, deskripsi, kuota, harga, aktif ? "1" : "0", idPaket) >= 0;
    }

    // =====================================================================
    // ADMIN - REQUEST SALDO & CALON MITRA
    // =====================================================================

    public static DefaultTableModel ambiltransaksisaldopending(String kataKunci) {
        return ambilTabel(
            new String[] {"ID", "ID Mitra", "Nama Mitra", "Jumlah", "Waktu"},
            "SELECT idTransaksiSaldo, idMitra, namaMitra, jumlahSaldo, waktuTransaksi FROM vwpendingtransaksisaldo "
            + "WHERE namaMitra LIKE ? ORDER BY waktuTransaksi DESC",
            pola(kataKunci));
    }

    public static DefaultTableModel ambiltransaksisaldoselesai(String kataKunci) {
        return ambilTabel(
            new String[] {"ID", "ID Mitra", "Nama Mitra", "Jumlah", "Waktu"},
            "SELECT idTransaksiSaldo, idMitra, namaMitra, jumlahSaldo, waktuTransaksi FROM vwdonetransaksisaldo "
            + "WHERE namaMitra LIKE ? ORDER BY waktuTransaksi DESC",
            pola(kataKunci));
    }

    /** Menyetujui request saldo. Saldo mitra bertambah lewat trigger updateSaldoMitra. */
    public static int setujuisaldo(int idTransaksiSaldo) {
        int hasil = ubahData(
            "UPDATE tbltransaksisaldo SET statusTransaksi = 'selesai' WHERE idTransaksiSaldo = ? AND statusTransaksi = 'diproses'",
            idTransaksiSaldo);
        if (hasil == 1) return BERHASIL;
        if (hasil == 0) return SUDAH_DIPROSES;
        return GAGAL;
    }

    public static DefaultTableModel ambilmitratidakterverifikasi(String kataKunci) {
        return ambilTabel(
            new String[] {"ID Mitra", "Nama", "Email"},
            "SELECT idMitra, namaMitra, emailMitra FROM vwmitranonverifikasi "
            + "WHERE namaMitra LIKE ? OR emailMitra LIKE ? ORDER BY idMitra",
            pola(kataKunci), pola(kataKunci));
    }

    public static boolean setujuimitra(int idMitra) {
        return ubahData("UPDATE tblmitra SET statusVerifikasi = '1' WHERE idMitra = ?", idMitra) == 1;
    }

    // =====================================================================
    // ADMIN - SEMUA TRANSAKSI
    // =====================================================================

    public static DefaultTableModel ambilsemuatransaksipulsa(String kataKunci) {
        return ambilTabel(
            new String[] {"ID", "Customer", "No HP", "Jumlah Pulsa", "Mitra", "Waktu", "Status"},
            "SELECT idTransaksiPulsa, namaCustomer, nomorHpCustomer, jumlahPulsa, IFNULL(namaMitra, '-'), "
            + "waktuTransaksi, statusTransaksi FROM vwalltransaksipulsa "
            + "WHERE namaCustomer LIKE ? OR nomorHpCustomer LIKE ? OR IFNULL(namaMitra, '') LIKE ? "
            + "ORDER BY waktuTransaksi DESC",
            pola(kataKunci), pola(kataKunci), pola(kataKunci));
    }

    public static DefaultTableModel ambilsemuatransaksipaket(String kataKunci) {
        return ambilTabel(
            new String[] {"ID", "Customer", "No HP", "Paket", "Kuota (GB)", "Harga", "Waktu", "Status"},
            "SELECT idTransaksiPaket, namaCustomer, nomorHpCustomer, namaPaket, kuota, hargaPaket, "
            + "waktuTransaksi, statusTransaksi FROM vwalltransaksipaket "
            + "WHERE namaCustomer LIKE ? OR nomorHpCustomer LIKE ? OR namaPaket LIKE ? "
            + "ORDER BY waktuTransaksi DESC",
            pola(kataKunci), pola(kataKunci), pola(kataKunci));
    }

    // =====================================================================
    // MITRA
    // =====================================================================

    public static String ambilnamamitra(int idMitra) {
        Object[] hasil = ambilSatuBaris("SELECT namaMitra FROM tblmitra WHERE idMitra = ?", idMitra);
        return hasil == null ? "-" : String.valueOf(hasil[0]);
    }

    public static int ambilsaldomitra(int idMitra) {
        return ambilAngka("SELECT saldoMitra FROM tblsaldomitra WHERE idMitra = ?", idMitra);
    }

    public static int hitungpelayananmitra(int idMitra) {
        return ambilAngka("SELECT COUNT(*) FROM vwdonetransaksipulsa WHERE idMitra = ?", idMitra);
    }

    public static int hitungrequestpulsapending() {
        return ambilAngka("SELECT COUNT(*) FROM vwpendingtransaksipulsa");
    }

    public static DefaultTableModel ambilrequestsaldomitra(int idMitra) {
        return ambilTabel(
            new String[] {"ID", "Jumlah", "Waktu", "Status"},
            "SELECT idTransaksiSaldo, jumlahSaldo, waktuTransaksi, statusTransaksi FROM vwalltransaksisaldo "
            + "WHERE idMitra = ? ORDER BY waktuTransaksi DESC",
            idMitra);
    }

    public static int requestsaldo(int idMitra, int jumlah) {
        if (ambilsaldomitra(idMitra) > BATAS_REQUEST_SALDO) {
            return SALDO_TIDAK_CUKUP; // saldo masih di atas batas, belum boleh request
        }
        if (ambilAngka("SELECT COUNT(*) FROM vwpendingtransaksisaldo WHERE idMitra = ?", idMitra) > 0) {
            return SUDAH_DIPROSES;   // masih ada request yang menunggu persetujuan admin
        }
        int hasil = ubahData(
            "INSERT INTO tbltransaksisaldo (idMitra, jumlahSaldo, statusTransaksi, statusAktif) VALUES (?, ?, 'diproses', '1')",
            idMitra, jumlah);
        return hasil == 1 ? BERHASIL : GAGAL;
    }

    public static DefaultTableModel ambilrequestpulsapending() {
        return ambilTabel(
            new String[] {"ID", "Customer", "No HP", "Jumlah Pulsa", "Waktu"},
            "SELECT idTransaksiPulsa, namaCustomer, nomorHpCustomer, jumlahPulsa, waktuTransaksi "
            + "FROM vwpendingtransaksipulsa ORDER BY waktuTransaksi");
    }

    /**
     * Mitra mengisi pulsa pelanggan.
     * Semua langkah dibungkus satu transaksi database: kalau satu gagal, semua dibatalkan.
     * 1. kunci saldo mitra & cek cukup
     * 2. ubah transaksi pulsa jadi 'selesai' (trigger menambah pulsa pelanggan)
     * 3. kurangi saldo mitra
     */
    public static int isipulsa(int idMitra, int idTransaksiPulsa) {
        try (Connection con = koneksi()) {
            con.setAutoCommit(false);
            try {
                int jumlah;
                try (PreparedStatement ps = con.prepareStatement(
                        "SELECT jumlahPulsa FROM tbltransaksipulsa WHERE idTransaksiPulsa = ? AND statusTransaksi = 'diproses' FOR UPDATE")) {
                    ps.setInt(1, idTransaksiPulsa);
                    try (ResultSet rs = ps.executeQuery()) {
                        if (!rs.next()) { con.rollback(); return SUDAH_DIPROSES; }
                        jumlah = rs.getInt(1);
                    }
                }
                int saldo;
                try (PreparedStatement ps = con.prepareStatement(
                        "SELECT saldoMitra FROM tblsaldomitra WHERE idMitra = ? FOR UPDATE")) {
                    ps.setInt(1, idMitra);
                    try (ResultSet rs = ps.executeQuery()) {
                        if (!rs.next()) { con.rollback(); return GAGAL; }
                        saldo = rs.getInt(1);
                    }
                }
                if (saldo < jumlah) { con.rollback(); return SALDO_TIDAK_CUKUP; }

                try (PreparedStatement ps = con.prepareStatement(
                        "UPDATE tbltransaksipulsa SET idMitra = ?, statusTransaksi = 'selesai' WHERE idTransaksiPulsa = ?")) {
                    ps.setInt(1, idMitra);
                    ps.setInt(2, idTransaksiPulsa);
                    ps.executeUpdate();
                }
                try (PreparedStatement ps = con.prepareStatement(
                        "UPDATE tblsaldomitra SET saldoMitra = saldoMitra - ? WHERE idMitra = ?")) {
                    ps.setInt(1, jumlah);
                    ps.setInt(2, idMitra);
                    ps.executeUpdate();
                }
                con.commit();
                return BERHASIL;
            } catch (SQLException e) {
                con.rollback();
                throw e;
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return GAGAL;
        }
    }

    public static DefaultTableModel ambiltransaksipulsamitra(int idMitra) {
        return ambilTabel(
            new String[] {"ID", "Customer", "No HP", "Jumlah Pulsa", "Waktu"},
            "SELECT idTransaksiPulsa, namaCustomer, nomorHpCustomer, jumlahPulsa, waktuTransaksi "
            + "FROM vwdonetransaksipulsa WHERE idMitra = ? ORDER BY waktuTransaksi DESC",
            idMitra);
    }

    // =====================================================================
    // PELANGGAN
    // =====================================================================

    /** {namaCustomer, nomorHpCustomer, emailCustomer} atau null. */
    public static Object[] ambildetailpelanggan(int idCustomer) {
        return ambilSatuBaris(
            "SELECT namaCustomer, nomorHpCustomer, emailCustomer FROM tblcustomer WHERE idCustomer = ?",
            idCustomer);
    }

    /** {pulsa, kuota}. */
    public static int[] ambilpulsakuota(int idCustomer) {
        Object[] hasil = ambilSatuBaris(
            "SELECT pulsaCustomer, kuotaCustomer FROM tblpulsakuotacustomer WHERE idCustomer = ?",
            idCustomer);
        if (hasil == null) return new int[] {0, 0};
        return new int[] {((Number) hasil[0]).intValue(), ((Number) hasil[1]).intValue()};
    }

    /** Pelanggan membeli pulsa: transaksi dibuat 'diproses' dan menunggu diisi mitra. */
    public static boolean belipulsa(int idCustomer, int jumlah) {
        return ubahData(
            "INSERT INTO tbltransaksipulsa (idCustomer, jumlahPulsa, idMitra, statusTransaksi, statusAktif) "
            + "VALUES (?, ?, NULL, 'diproses', '1')",
            idCustomer, jumlah) == 1;
    }

    /**
     * Pelanggan membeli paket kuota memakai pulsanya.
     * Pulsa berkurang sebesar harga paket, kuota bertambah, transaksi langsung 'selesai'.
     */
    public static int belipaket(int idCustomer, int idPaket) {
        try (Connection con = koneksi()) {
            con.setAutoCommit(false);
            try {
                int harga, kuota;
                try (PreparedStatement ps = con.prepareStatement(
                        "SELECT hargaPaket, kuota FROM tblpaket WHERE idPaket = ? AND statusAktif = '1'")) {
                    ps.setInt(1, idPaket);
                    try (ResultSet rs = ps.executeQuery()) {
                        if (!rs.next()) { con.rollback(); return GAGAL; }
                        harga = rs.getInt(1);
                        kuota = rs.getInt(2);
                    }
                }
                int pulsa;
                try (PreparedStatement ps = con.prepareStatement(
                        "SELECT pulsaCustomer FROM tblpulsakuotacustomer WHERE idCustomer = ? FOR UPDATE")) {
                    ps.setInt(1, idCustomer);
                    try (ResultSet rs = ps.executeQuery()) {
                        if (!rs.next()) { con.rollback(); return GAGAL; }
                        pulsa = rs.getInt(1);
                    }
                }
                if (pulsa < harga) { con.rollback(); return SALDO_TIDAK_CUKUP; }

                try (PreparedStatement ps = con.prepareStatement(
                        "UPDATE tblpulsakuotacustomer SET pulsaCustomer = pulsaCustomer - ?, kuotaCustomer = kuotaCustomer + ? WHERE idCustomer = ?")) {
                    ps.setInt(1, harga);
                    ps.setInt(2, kuota);
                    ps.setInt(3, idCustomer);
                    ps.executeUpdate();
                }
                try (PreparedStatement ps = con.prepareStatement(
                        "INSERT INTO tbltransaksipaket (idCustomer, idPaket, statusTransaksi, statusAktif) VALUES (?, ?, 'selesai', '1')")) {
                    ps.setInt(1, idCustomer);
                    ps.setInt(2, idPaket);
                    ps.executeUpdate();
                }
                con.commit();
                return BERHASIL;
            } catch (SQLException e) {
                con.rollback();
                throw e;
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return GAGAL;
        }
    }

    public static DefaultTableModel ambiltransaksipulsapelanggan(int idCustomer) {
        return ambilTabel(
            new String[] {"ID", "Pulsa", "Mitra", "Waktu", "Status"},
            "SELECT idTransaksiPulsa, jumlahPulsa, IFNULL(namaMitra, '-'), waktuTransaksi, statusTransaksi "
            + "FROM vwalltransaksipulsa WHERE idCustomer = ? ORDER BY waktuTransaksi DESC",
            idCustomer);
    }

    public static DefaultTableModel ambiltransaksipaketpelanggan(int idCustomer) {
        return ambilTabel(
            new String[] {"ID", "Paket", "Kuota (GB)", "Harga", "Waktu", "Status"},
            "SELECT idTransaksiPaket, namaPaket, kuota, hargaPaket, waktuTransaksi, statusTransaksi "
            + "FROM vwalltransaksipaket WHERE idCustomer = ? ORDER BY waktuTransaksi DESC",
            idCustomer);
    }

    public static int ubahakunpelanggan(int idCustomer, String nama, String email) {
        String emailFinal = (email == null || email.trim().isEmpty()) ? null : email.trim();
        if (emailFinal != null && ambilAngka(
                "SELECT COUNT(*) FROM tblcustomer WHERE emailCustomer = ? AND idCustomer <> ?",
                emailFinal, idCustomer) > 0) {
            return SUDAH_DIPAKAI;
        }
        int hasil = ubahData(
            "UPDATE tblcustomer SET namaCustomer = ?, emailCustomer = ? WHERE idCustomer = ?",
            nama, emailFinal, idCustomer);
        return hasil >= 0 ? BERHASIL : GAGAL;
    }
}
