package percobaan;

import java.awt.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import com.program.cModel;

public class app {
    public static void main(String[] args) {
        // Membuat frame utama
        JFrame frameutama = new JFrame("Data Saldo Mitra");
        frameutama.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frameutama.setSize(700, 400);
        frameutama.setLocationRelativeTo(null);

        // Ambil data dari database
        DefaultTableModel model = cModel.ambilsemuasaldomitra();
        JTable table = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(table);

        // Buat panel dan tambahkan tabel ke dalamnya
        JPanel panel1 = new JPanel(new BorderLayout());
        panel1.setBackground(Color.LIGHT_GRAY);
        panel1.add(scrollPane, BorderLayout.CENTER);

        // Tambahkan panel ke frame
        frameutama.add(panel1);
        frameutama.setVisible(true);
    }
}
