package com.program;

import javax.swing.SwingUtilities;

/**
 * TITIK AWAL PROGRAM.
 * Jalankan file ini (klik "Run" di atas method main).
 * Program dibuka di halaman Masuk Pelanggan; dari situ bisa pindah ke
 * Daftar Pelanggan, Masuk/Daftar Mitra, atau Masuk Admin.
 */
public class app {
    public static void main(String[] args) {
        // Semua kode tampilan Swing sebaiknya dijalankan di "Event Dispatch Thread".
        SwingUtilities.invokeLater(() -> cController.tampilanmasukpengguna());
    }
}
