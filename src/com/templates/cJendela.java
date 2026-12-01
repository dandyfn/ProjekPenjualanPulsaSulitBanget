package com.templates;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.GraphicsEnvironment;
import java.awt.GridBagLayout;
import java.awt.Rectangle;

import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;

/**
 * Membuat jendela seperti aplikasi desktop biasa:
 * - punya title bar Windows (tombol minimize, maximize/restore, close),
 * - bisa diperkecil/diperbesar dan digeser,
 * - isi aplikasi (kanvas 1280x720) selalu di tengah; jika jendela lebih kecil,
 *   muncul scrollbar sehingga tidak ada bagian yang terpotong.
 */
public class cJendela {
    public static final int LEBAR = 1280;
    public static final int TINGGI = 720;

    public static void pasang(JFrame frame, JPanel kanvas, Color warnaLatar) {
        kanvas.setPreferredSize(new Dimension(LEBAR, TINGGI));

        // panel pembungkus dengan GridBagLayout: komponen tunggal otomatis di tengah
        JPanel pembungkus = new JPanel(new GridBagLayout());
        pembungkus.setBackground(warnaLatar);
        pembungkus.add(kanvas);

        JScrollPane gulir = new JScrollPane(pembungkus);
        gulir.setBorder(BorderFactory.createEmptyBorder());
        gulir.getVerticalScrollBar().setUnitIncrement(16);
        gulir.getHorizontalScrollBar().setUnitIncrement(16);
        frame.setContentPane(gulir);

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(true);
        frame.setMinimumSize(new Dimension(640, 400));
        frame.pack();

        // jangan sampai lebih besar dari layar (area di luar taskbar)
        Rectangle layar = GraphicsEnvironment.getLocalGraphicsEnvironment().getMaximumWindowBounds();
        int lebar = Math.min(frame.getWidth(), layar.width);
        int tinggi = Math.min(frame.getHeight(), layar.height);
        frame.setSize(lebar, tinggi);
        frame.setLocationRelativeTo(null);
    }
}
