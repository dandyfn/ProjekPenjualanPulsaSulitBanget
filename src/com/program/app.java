package com.program;

import java.io.File;
import java.io.FileOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;

import javax.swing.JOptionPane;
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

    /** File catatan (log): C:\Users\<nama>\PenjualanPulsa-log.txt */
    private static final File FILE_LOG = new File(System.getProperty("user.home"), "PenjualanPulsa-log.txt");

    public static void main(String[] args) {
        // harus dipasang PALING AWAL, sebelum jendela Swing apa pun dibuat
        System.setProperty("sun.java2d.uiScale", SKALA_TAMPILAN);

        siapkanLog();

        // Error apa pun yang tidak tertangkap -> tampil di kotak pesan + tercatat di log.
        // Tanpa ini, exe (yang tidak punya jendela terminal) akan "diam saja" saat error.
        Thread.setDefaultUncaughtExceptionHandler((thread, error) -> tampilkanError(error));

        // Semua kode tampilan Swing sebaiknya dijalankan di "Event Dispatch Thread".
        SwingUtilities.invokeLater(() -> {
            try {
                cController.tampilanmasukpengguna();
                System.out.println("Halaman awal berhasil ditampilkan.");
            } catch (Throwable error) {
                tampilkanError(error);
            }
        });
    }

    /**
     * Jika program dijalankan dari exe (tidak ada terminal), semua output dan
     * error diarahkan ke file log supaya bisa dibaca saat terjadi masalah.
     */
    private static void siapkanLog() {
        if (System.console() != null) {
            return; // dijalankan dari terminal/VS Code: output tetap tampil di terminal
        }
        try {
            PrintStream log = new PrintStream(new FileOutputStream(FILE_LOG, true), true, StandardCharsets.UTF_8);
            System.setOut(log);
            System.setErr(log);
            System.out.println();
            System.out.println("===== " + LocalDateTime.now() + " | Java " + System.getProperty("java.version")
                + " | folder: " + System.getProperty("user.dir") + " =====");
        } catch (Exception e) {
            // jika log gagal dibuat, program tetap jalan
        }
    }

    private static void tampilkanError(Throwable error) {
        error.printStackTrace();
        String pesan = "Aplikasi mengalami error:\n" + error
            + "\n\nDetail lengkap tersimpan di:\n" + FILE_LOG.getAbsolutePath();
        try {
            JOptionPane.showMessageDialog(null, pesan, "Error Penjualan Pulsa", JOptionPane.ERROR_MESSAGE);
        } catch (Throwable e) {
            // kotak pesan pun gagal tampil; detail tetap ada di log
        }
    }
}
