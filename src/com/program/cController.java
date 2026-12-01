package com.program;

import javax.swing.JFrame;

import com.views.cAdminview;
import com.views.cDashbordview;
import com.views.cMitraview;
import com.views.cStartview;

/**
 * cController = pengatur perpindahan halaman.
 * Hanya ada SATU jendela yang tampil dalam satu waktu:
 * halaman awal (login/daftar) ATAU salah satu dashboard.
 */
public class cController {
    private static cStartview frameregristasi = new cStartview();
    private static JFrame dashboardAktif = null;

    /** Menutup dashboard yang sedang terbuka (dipakai saat logout / pindah ke halaman login). */
    private static void tutupDashboard() {
        if (dashboardAktif != null) {
            dashboardAktif.dispose();
            dashboardAktif = null;
        }
    }

    private static void bukaDashboard(JFrame dashboard) {
        tutupDashboard();
        frameregristasi.setVisible(false);
        dashboardAktif = dashboard;
        dashboardAktif.setVisible(true);
    }

    public static void tampilanmasukpengguna(){
        tutupDashboard();
        frameregristasi.inisiasipelangganmasuk();
        frameregristasi.setVisible(true);
    }
    public static void tampilandaftarpengguna(){
        tutupDashboard();
        frameregristasi.inisiasidaftarpelanggan();
        frameregristasi.setVisible(true);
    }
    public static void tampilanmasukmitra(){
        tutupDashboard();
        frameregristasi.inisiasimitramasuk();
        frameregristasi.setVisible(true);
    }
    public static void tampilandaftarmitra(){
        tutupDashboard();
        frameregristasi.inisiasidaftramitra();
        frameregristasi.setVisible(true);
    }
    public static void tampilanmasukadmin(){
        tutupDashboard();
        frameregristasi.inisiasiadminmasuk();
        frameregristasi.setVisible(true);
    }

    // Dashboard hanya boleh dibuka setelah login berhasil (dipanggil dari cStartview).
    public static void tampilanberandamitra(Integer id){
        bukaDashboard(new cMitraview(id));
    }
    public static void tampilanberandapengguna(Integer id){
        bukaDashboard(new cDashbordview(id));
    }
    public static void tampilanberandaadmin(){
        bukaDashboard(new cAdminview());
    }
}
