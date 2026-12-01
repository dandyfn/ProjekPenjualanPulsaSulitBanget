package percobaan;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class SaldoMitraGUI {
    private static final String URL = "jdbc:mysql://localhost:3306/dbbarang";
    private static final String USER = "root"; // Ganti dengan user database Anda
    private static final String PASSWORD = ""; // Ganti dengan password database Anda

    public static void main(String[] args) {
        // Membuat frame utama
        JFrame frame = new JFrame("Data Saldo Mitra");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(700, 400);
        frame.setLocationRelativeTo(null); // Pusatkan di layar

        // Membuat model tabel
        DefaultTableModel model = new DefaultTableModel();
        model.setColumnIdentifiers(new String[]{"ID Saldo Mitra", "ID Mitra", "Nama", "Email", "Saldo"});

        // Membuat JTable
        JTable table = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(table);
        frame.add(scrollPane, BorderLayout.CENTER);

        // Mengambil data dari database
        loadData(model);

        // Menampilkan frame
        frame.setVisible(true);
    }

    private static void loadData(DefaultTableModel model) {
        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM vwsaldomitra")) {

            while (rs.next()) {
                Object[] rowData = {
                        rs.getInt("idSaldoMitra"),
                        rs.getInt("idMitra"),
                        rs.getString("namaMitra"),
                        rs.getString("emailMitra"),
                        rs.getInt("saldoMitra")
                };
                model.addRow(rowData);
            }

        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Gagal mengambil data dari database!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
