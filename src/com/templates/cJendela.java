package com.templates;

import java.awt.Color;
import java.awt.Component;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GraphicsEnvironment;
import java.awt.LayoutManager;
import java.awt.Rectangle;

import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;

/**
 * Membuat jendela seperti aplikasi desktop biasa, dan SELURUH tampilan
 * (sidebar, header, tabel, tombol, tulisan) ikut membesar/mengecil
 * mengikuti ukuran jendela.
 *
 * Cara kerjanya:
 * - Semua komponen tetap ditulis dengan ukuran "desain" 1280 x 720 (setBounds seperti biasa).
 * - Saat jendela berubah ukuran, dihitung skala:
 *       skalaX = lebarJendela / 1280,  skalaY = tinggiJendela / 720
 * - Posisi & ukuran setiap komponen = ukuran desain x skala.
 * - Ukuran huruf = ukuran desain x skala terkecil (supaya tulisan tidak gepeng).
 */
public class cJendela {
    public static final int LEBAR_DESAIN = 1280;
    public static final int TINGGI_DESAIN = 720;

    // nama "catatan" yang ditempel di setiap komponen untuk menyimpan ukuran desainnya
    private static final String KUNCI_BOUNDS = "cJendela.boundsDesain";
    private static final String KUNCI_FONT = "cJendela.fontDesain";
    private static final String KUNCI_BARIS = "cJendela.tinggiBarisDesain";

    /** Kanvas = "kertas" 1280x720 tempat semua panel ditempel. */
    public static class Kanvas extends JPanel {
        public Kanvas() {
            setLayout(null);
        }

        @Override
        public Dimension getPreferredSize() {
            return new Dimension(LEBAR_DESAIN, TINGGI_DESAIN);
        }

        double skalaX() { return getWidth() / (double) LEBAR_DESAIN; }
        double skalaY() { return getHeight() / (double) TINGGI_DESAIN; }
        double skalaHuruf() { return Math.min(skalaX(), skalaY()); }
    }

    /**
     * Pengganti "layout null". Isinya sama-sama posisi bebas (setBounds),
     * hanya saja setiap posisi dikalikan skala jendela saat ini.
     */
    private static class SkalaLayout implements LayoutManager {
        private final Kanvas kanvas;

        SkalaLayout(Kanvas kanvas) {
            this.kanvas = kanvas;
        }

        @Override
        public void layoutContainer(Container induk) {
            double sx = kanvas.skalaX();
            double sy = kanvas.skalaY();
            double sf = kanvas.skalaHuruf();
            if (sx <= 0 || sy <= 0) {
                return;
            }
            for (Component anak : induk.getComponents()) {
                if (!(anak instanceof JComponent)) {
                    continue;
                }
                JComponent k = (JComponent) anak;
                Rectangle desain = (Rectangle) k.getClientProperty(KUNCI_BOUNDS);
                if (desain == null) {
                    // pertama kali terlihat: posisi saat ini adalah posisi desain (1280x720)
                    desain = k.getBounds();
                    k.putClientProperty(KUNCI_BOUNDS, desain);
                }
                int x = (int) Math.round(desain.x * sx);
                int y = (int) Math.round(desain.y * sy);
                int lebar = (int) Math.round((desain.x + desain.width) * sx) - x;
                int tinggi = (int) Math.round((desain.y + desain.height) * sy) - y;
                k.setBounds(x, y, lebar, tinggi);
                skalakanHuruf(k, sf);
            }
        }

        @Override public void addLayoutComponent(String nama, Component k) { }
        @Override public void removeLayoutComponent(Component k) { }
        @Override public Dimension preferredLayoutSize(Container induk) { return induk.getSize(); }
        @Override public Dimension minimumLayoutSize(Container induk) { return new Dimension(0, 0); }
    }

    /** Memperbesar huruf sebuah komponen (dan isi tabel/teks di dalam scroll pane). */
    private static void skalakanHuruf(JComponent k, double skala) {
        Font desain = (Font) k.getClientProperty(KUNCI_FONT);
        if (desain == null && k.getFont() != null) {
            desain = k.getFont();
            k.putClientProperty(KUNCI_FONT, desain);
        }
        if (desain != null) {
            float ukuran = (float) Math.max(8, desain.getSize2D() * skala);
            if (k.getFont() == null || Math.abs(k.getFont().getSize2D() - ukuran) > 0.1f) {
                k.setFont(desain.deriveFont(ukuran));
            }
        }
        if (k instanceof JScrollPane) {
            Component isi = ((JScrollPane) k).getViewport().getView();
            if (isi instanceof JComponent) {
                skalakanHuruf((JComponent) isi, skala);
            }
            if (isi instanceof JTable) {
                JTable tabel = (JTable) isi;
                if (tabel.getTableHeader() != null) {
                    skalakanHuruf(tabel.getTableHeader(), skala);
                }
                Integer barisDesain = (Integer) tabel.getClientProperty(KUNCI_BARIS);
                if (barisDesain == null) {
                    barisDesain = tabel.getRowHeight();
                    tabel.putClientProperty(KUNCI_BARIS, barisDesain);
                }
                tabel.setRowHeight(Math.max(16, (int) Math.round(barisDesain * skala)));
            }
        }
    }

    /** Mengganti layout null di semua panel dengan SkalaLayout. */
    private static void pasangSkala(Container c, Kanvas kanvas) {
        if (c instanceof JPanel && c.getLayout() == null) {
            c.setLayout(new SkalaLayout(kanvas));
        }
        for (Component anak : c.getComponents()) {
            if (anak instanceof JPanel) {
                pasangSkala((Container) anak, kanvas);
            }
        }
    }

    public static void pasang(JFrame frame, Kanvas kanvas, Color warnaLatar) {
        kanvas.setBackground(warnaLatar);
        pasangSkala(kanvas, kanvas);
        frame.setContentPane(kanvas);

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(true);
        frame.setMinimumSize(new Dimension(640, 400));
        frame.pack();

        // ukuran awal jendela: ukuran desain, tapi tidak lebih besar dari layar
        Rectangle layar = GraphicsEnvironment.getLocalGraphicsEnvironment().getMaximumWindowBounds();
        frame.setSize(Math.min(frame.getWidth(), layar.width), Math.min(frame.getHeight(), layar.height));
        frame.setLocationRelativeTo(null);
    }
}
