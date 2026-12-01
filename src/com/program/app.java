package com.program;

import javax.swing.SwingUtilities;

/**
 * TITIK AWAL PROGRAM.
 * Jalankan file ini (klik "Run" di atas method main).
 * Program dibuka di halaman Masuk Pelanggan; dari situ bisa pindah ke
 * Daftar Pelanggan, Masuk/Daftar Mitra, atau Masuk Admin.
 */
public class app {
    /**
     * Skala tampilan aplikasi.
     * Windows di laptop biasanya memakai skala 125%/150%, sehingga jendela 1280x720
     * ikut diperbesar dan terlihat memenuhi layar. Dengan "1" aplikasi tampil
     * di ukuran aslinya (lebih kecil). Coba "1.25" jika tulisan terasa terlalu kecil,
     * atau hapus baris System.setProperty di bawah untuk mengikuti skala Windows.
     */
    private static final String SKALA_TAMPILAN = "1";

    public static void main(String[] args) {
        // harus dipasang PALING AWAL, sebelum jendela Swing apa pun dibuat
        System.setProperty("sun.java2d.uiScale", SKALA_TAMPILAN);
        // Semua kode tampilan Swing sebaiknya dijalankan di "Event Dispatch Thread".
        SwingUtilities.invokeLater(() -> cController.tampilanmasukpengguna());
    }
}
