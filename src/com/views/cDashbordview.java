package com.views;

import javax.swing.ButtonGroup;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

import java.text.NumberFormat;
import java.util.Locale;

import com.partials.*;
import com.program.cController;
import com.program.cModel;
import com.templates.cDashboardframe;

/** Dashboard pelanggan (customer). */
public class cDashbordview extends cDashboardframe{
    Integer idCustomer = null;
    Integer idSelected = null;
    cSidebarmenu beranda = new cSidebarmenu("Beranda",70 );
    cSidebarmenu belipaket = new cSidebarmenu("Beli Paket", 70+50);
    cSidebarmenu belipulsa = new cSidebarmenu("Beli Pulsa", 70+50+50);
    cSidebarmenu jejakbelipulsa = new cSidebarmenu("Jejak Beli Pulsa", 70+50+50+50);
    cSidebarmenu jejakbelipaket = new cSidebarmenu("Jejak Beli Paket", 70+50+50+50+50);
    cSidebarmenu akun = new cSidebarmenu("Akun", 70+50+50+50+50+50);
    cSidebarmenu keluarakun = new cSidebarmenu("Keluar Akun", 70+50+50+50+50+50+50);

    cInfo labelSisaPulsaBeranda = new cInfo("Sisa Pulsa Anda", 25, 20);
    cInfonilai valueSisaPulsaBeranda = new cInfonilai("0", 25, 60);
    cInfo labelSisaKuotaBeranda = new cInfo("Sisa Kuota Anda", 25, 150);
    cInfonilai valueSisaKuotaBeranda = new cInfonilai("0 GB", 25, 190);

    cInfo labelSisaPulsaBeliPulsa = new cInfo("Sisa Pulsa Anda", 25, 20);
    cInfonilai valueSisaPulsaBeliPulsa = new cInfonilai("0", 25, 60);
    cInfo labelPilihanBeliPulsa = new cInfo("Pilihan Beli Pulsa", 25, 150);
    cRadionbutton rd5k = new cRadionbutton("5K", "5000", 25, 190, 72);
    cRadionbutton rd10k = new cRadionbutton("10K", "10000", 102, 190, 72);
    cRadionbutton rd25k = new cRadionbutton("25K", "25000", 179, 190, 72);
    cRadionbutton rd50k = new cRadionbutton("50K", "50000", 256, 190, 72);
    cRadionbutton rd100k = new cRadionbutton("100K", "100000", 333, 190, 72);   // dulu salah: "10000"
    cBluebutton btnBeliPulsa = new cBluebutton("Beli Pulsa", 25, 220, 155);
    ButtonGroup rdPilihaPulsa = new ButtonGroup();

    cInfo labelSisaKuotaBeliPaket = new cInfo("Sisa Kuota Anda", 25, 20);
    cInfonilai valueSisaKuotaBeliPaket = new cInfonilai("0 GB", 25, 60);
    cInfo labelPilihanBeliPaket = new cInfo("Pilihan Beli Paket Kuota", 25, 150);
    cInfo labelSisaPulsaBeliPaket = new cInfo("Sisa Pulsa (untuk bayar paket)", 473, 20);
    cInfonilai valueSisaPulsaBeliPaket = new cInfonilai("0", 473, 60);
    cTable dataPaket;
    cScrollpane spDataPaket;
    cBluebutton btnBeliPaket = new cBluebutton("Beli Paket", 25, 390, 155);
    cInfo labelDeskripsiPaket = new cInfo("Deskripsi Paket", 473, 190);
    cTeksarea valueDeskripsiPaket = new cTeksarea("", 473, 231, false);

    cInfo labelHistoryPulsa = new cInfo("Semua Pembelian Pulsa Saya", 25, 20);
    cTable tblDataHistoryPulsa;
    cScrollpane spDataHistoryPulsa;

    cInfo labelHistoryPaket = new cInfo("Semua Pembelian Paket Saya", 25, 20);
    cTable tblDataHistoryPaket;
    cScrollpane spDataHistoryPaket;

    cInfo labelAkun = new cInfo("Data Akun Saya", 25, 20);
    cFormlabel labelNama = new cFormlabel("Nama", 25, 65, 360, false);
    cTextfield txtNama = new cTextfield(25, 90, 360, false);
    cErrorlabel errorNama = new cErrorlabel("nama tidak boleh kosong!", 25, 125, 360, false);
    cFormlabel labelNoHp = new cFormlabel("No Hp", 25, 150, 360, false);
    cFormlabel valueNoHp = new cFormlabel("-", 25, 174, 360, false);
    cFormlabel labelEmail = new cFormlabel("Email (boleh kosong)", 25, 202, 360, false);
    cTextfield txtEmail = new cTextfield(25, 227, 360, false);
    cErrorlabel errorEmail = new cErrorlabel("email tidak valid!", 25, 262, 360, false);
    cBluebutton btnUbahAkun = new cBluebutton("Ubah Data Akun", 25, 292, 155);

    private static String rupiah(int angka) {
        return "Rp " + NumberFormat.getInstance(Locale.forLanguageTag("id-ID")).format(angka);
    }

    private void resetSidebar() {
        cSidebarmenu[] semuaMenu = { beranda, belipaket, belipulsa, jejakbelipulsa, jejakbelipaket, akun };
        for (cSidebarmenu m : semuaMenu) {
            m.setForeground(cColor.GRAY);
            m.setBackground(cColor.WHITE);
            m.aturbilahsisitidakaktif();
        }
        keluarakun.aturbilahsisitidakaktif();
    }

    private void mulaiHalaman(cSidebarmenu menuAktif, String judul) {
        idSelected = null;
        resetSidebar();
        menuAktif.setBackground(cColor.BLUE);
        menuAktif.setForeground(cColor.WHITE);
        menuAktif.aturbilahsisiaktif();
        namamenu.setText(judul);
        kontenutama.removeAll();
    }

    private void selesaiHalaman() {
        kontenutama.revalidate();
        kontenutama.repaint();
    }

    private java.awt.event.MouseAdapter klik(Runnable aksi) {
        return new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent me) {
                aksi.run();
            }
        };
    }

    private void perbaruiHeader() {
        Object[] detail = cModel.ambildetailpelanggan(idCustomer);
        namabagian.setText("Pelanggan | " + (detail == null ? "-" : detail[0]));
    }

    public cDashbordview (Integer id){
        super("Dashboard Pelanggan");
        idCustomer = id;
        perbaruiHeader();

        dataPaket = new cTable(new DefaultTableModel());
        spDataPaket = new cScrollpane(dataPaket, 25, 190, 428, 190);
        tblDataHistoryPulsa = new cTable(new DefaultTableModel());
        spDataHistoryPulsa = new cScrollpane(tblDataHistoryPulsa, 25, 65, 740, 310);
        tblDataHistoryPaket = new cTable(new DefaultTableModel());
        spDataHistoryPaket = new cScrollpane(tblDataHistoryPaket, 25, 65, 924, 310);
        valueNoHp.setFont(cFont.fontradiobutton);
        valueNoHp.setForeground(com.partials.cColor.RED);

        rdPilihaPulsa.add(rd5k);
        rdPilihaPulsa.add(rd10k);
        rdPilihaPulsa.add(rd25k);
        rdPilihaPulsa.add(rd50k);
        rdPilihaPulsa.add(rd100k);

        beranda.addMouseListener(klik(this::beranda));
        belipaket.addMouseListener(klik(this::belipaket));
        belipulsa.addMouseListener(klik(this::belipulsa));
        jejakbelipaket.addMouseListener(klik(this::jejakbelipaket));
        jejakbelipulsa.addMouseListener(klik(this::jejakbelipulsa));
        akun.addMouseListener(klik(this::akun));
        keluarakun.addMouseListener(klik(this::keluar));

        btnBeliPulsa.addActionListener(e -> prosesBeliPulsa());
        btnBeliPaket.addActionListener(e -> prosesBeliPaket());
        btnUbahAkun.addActionListener(e -> prosesUbahAkun());
        dataPaket.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                tampilkanDeskripsiPaket();
            }
        });

        bilahsamping.add(beranda);
        bilahsamping.add(belipaket);
        bilahsamping.add(belipulsa);
        bilahsamping.add(jejakbelipaket);
        bilahsamping.add(jejakbelipulsa);
        bilahsamping.add(akun);
        bilahsamping.add(keluarakun);

        beranda();
    }

    private void beranda(){
        mulaiHalaman(beranda, "Beranda");
        int[] pulsaKuota = cModel.ambilpulsakuota(idCustomer);
        valueSisaPulsaBeranda.setText(rupiah(pulsaKuota[0]));
        valueSisaKuotaBeranda.setText(pulsaKuota[1] + " GB");
        kontenutama.add(labelSisaPulsaBeranda);
        kontenutama.add(valueSisaPulsaBeranda);
        kontenutama.add(labelSisaKuotaBeranda);
        kontenutama.add(valueSisaKuotaBeranda);
        selesaiHalaman();
    }

    private void belipaket(){
        mulaiHalaman(belipaket, "Beli Paket");
        int[] pulsaKuota = cModel.ambilpulsakuota(idCustomer);
        valueSisaKuotaBeliPaket.setText(pulsaKuota[1] + " GB");
        valueSisaPulsaBeliPaket.setText(rupiah(pulsaKuota[0]));
        dataPaket.setModel(cModel.ambilpaketaktif());
        dataPaket.sembunyikanKolom(0);
        valueDeskripsiPaket.setText("Klik salah satu paket untuk melihat deskripsinya.");
        kontenutama.add(labelSisaKuotaBeliPaket);
        kontenutama.add(valueSisaKuotaBeliPaket);
        kontenutama.add(labelSisaPulsaBeliPaket);
        kontenutama.add(valueSisaPulsaBeliPaket);
        kontenutama.add(labelPilihanBeliPaket);
        kontenutama.add(spDataPaket);
        kontenutama.add(btnBeliPaket);
        kontenutama.add(labelDeskripsiPaket);
        kontenutama.add(valueDeskripsiPaket);
        selesaiHalaman();
    }

    private void tampilkanDeskripsiPaket() {
        Object idPaket = dataPaket.nilaiTerpilih(0);
        if (idPaket == null) {
            return;
        }
        Object[] detail = cModel.ambildetailpaket(((Number) idPaket).intValue());
        valueDeskripsiPaket.setText(detail == null ? "-" : String.valueOf(detail[2]));
    }

    private void prosesBeliPaket() {
        Object idPaket = dataPaket.nilaiTerpilih(0);
        if (idPaket == null) {
            JOptionPane.showMessageDialog(this, "Pilih dulu paket yang akan dibeli.", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }
        String nama = String.valueOf(dataPaket.nilaiTerpilih(1));
        int harga = ((Number) dataPaket.nilaiTerpilih(3)).intValue();
        int ok = JOptionPane.showConfirmDialog(this,
            "Beli paket \"" + nama + "\" seharga " + rupiah(harga) + "?\nPembayaran memotong pulsa Anda.",
            "Konfirmasi", JOptionPane.YES_NO_OPTION);
        if (ok != JOptionPane.YES_OPTION) {
            return;
        }
        int hasil = cModel.belipaket(idCustomer, ((Number) idPaket).intValue());
        if (hasil == cModel.BERHASIL) {
            JOptionPane.showMessageDialog(this, "Paket berhasil dibeli. Kuota sudah ditambahkan.");
        } else if (hasil == cModel.SALDO_TIDAK_CUKUP) {
            JOptionPane.showMessageDialog(this, "Pulsa Anda tidak cukup. Beli pulsa dulu.", "Pulsa kurang", JOptionPane.WARNING_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(this, "Pembelian paket gagal.", "Gagal", JOptionPane.ERROR_MESSAGE);
        }
        belipaket();
    }

    private void belipulsa(){
        mulaiHalaman(belipulsa, "Beli Pulsa");
        valueSisaPulsaBeliPulsa.setText(rupiah(cModel.ambilpulsakuota(idCustomer)[0]));
        rdPilihaPulsa.clearSelection();
        kontenutama.add(labelSisaPulsaBeliPulsa);
        kontenutama.add(valueSisaPulsaBeliPulsa);
        kontenutama.add(labelPilihanBeliPulsa);
        kontenutama.add(rd5k);
        kontenutama.add(rd10k);
        kontenutama.add(rd25k);
        kontenutama.add(rd50k);
        kontenutama.add(rd100k);
        kontenutama.add(btnBeliPulsa);
        selesaiHalaman();
    }

    private void prosesBeliPulsa() {
        if (rdPilihaPulsa.getSelection() == null) {
            JOptionPane.showMessageDialog(this, "Pilih dulu nominal pulsa.", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int jumlah = Integer.parseInt(rdPilihaPulsa.getSelection().getActionCommand());
        int ok = JOptionPane.showConfirmDialog(this, "Beli pulsa " + rupiah(jumlah) + "?", "Konfirmasi", JOptionPane.YES_NO_OPTION);
        if (ok != JOptionPane.YES_OPTION) {
            return;
        }
        if (cModel.belipulsa(idCustomer, jumlah)) {
            JOptionPane.showMessageDialog(this,
                "Permintaan pulsa " + rupiah(jumlah) + " terkirim.\nPulsa masuk setelah diproses mitra (cek di Jejak Beli Pulsa).");
        } else {
            JOptionPane.showMessageDialog(this, "Pembelian pulsa gagal.", "Gagal", JOptionPane.ERROR_MESSAGE);
        }
        belipulsa();
    }

    private void jejakbelipulsa(){
        mulaiHalaman(jejakbelipulsa, "Transaksi Pulsa Saya");
        tblDataHistoryPulsa.setModel(cModel.ambiltransaksipulsapelanggan(idCustomer));
        tblDataHistoryPulsa.sembunyikanKolom(0);
        kontenutama.add(labelHistoryPulsa);
        kontenutama.add(spDataHistoryPulsa);
        selesaiHalaman();
    }

    private void jejakbelipaket(){
        mulaiHalaman(jejakbelipaket, "Transaksi Paket Saya");
        tblDataHistoryPaket.setModel(cModel.ambiltransaksipaketpelanggan(idCustomer));
        tblDataHistoryPaket.sembunyikanKolom(0);
        kontenutama.add(labelHistoryPaket);
        kontenutama.add(spDataHistoryPaket);
        selesaiHalaman();
    }

    private void akun(){
        mulaiHalaman(akun, "Akun Saya");
        Object[] detail = cModel.ambildetailpelanggan(idCustomer);
        if (detail != null) {
            txtNama.setText(String.valueOf(detail[0]));
            valueNoHp.setText(String.valueOf(detail[1]));
            txtEmail.setText(detail[2] == null ? "" : String.valueOf(detail[2]));
        }
        kontenutama.add(labelAkun);
        kontenutama.add(labelNama);
        kontenutama.add(txtNama);
        kontenutama.add(labelNoHp);
        kontenutama.add(valueNoHp);
        kontenutama.add(labelEmail);
        kontenutama.add(txtEmail);
        kontenutama.add(btnUbahAkun);
        selesaiHalaman();
    }

    private void prosesUbahAkun() {
        kontenutama.remove(errorNama);
        kontenutama.remove(errorEmail);
        String nama = txtNama.getText().trim();
        String email = txtEmail.getText().trim();
        boolean valid = true;
        if (nama.isEmpty()) {
            kontenutama.add(errorNama);
            valid = false;
        }
        if (!email.isEmpty() && !email.matches("[^@\\s]+@[^@\\s]+\\.[^@\\s]+")) {
            errorEmail.setText("email tidak valid!");
            kontenutama.add(errorEmail);
            valid = false;
        }
        if (valid) {
            int hasil = cModel.ubahakunpelanggan(idCustomer, nama, email);
            if (hasil == cModel.BERHASIL) {
                JOptionPane.showMessageDialog(this, "Data akun berhasil diubah.");
                perbaruiHeader();
            } else if (hasil == cModel.SUDAH_DIPAKAI) {
                errorEmail.setText("email sudah dipakai akun lain!");
                kontenutama.add(errorEmail);
            } else {
                JOptionPane.showMessageDialog(this, "Data akun gagal diubah.", "Gagal", JOptionPane.ERROR_MESSAGE);
            }
        }
        selesaiHalaman();
    }

    private void keluar() {
        Object [] pilihankeluar = {"Iya","Balik lagi!"};
        int menukeluar = JOptionPane.showOptionDialog(this, "Yakin Keluar?", "Permintaan Keluar",
            JOptionPane.OK_CANCEL_OPTION, JOptionPane.QUESTION_MESSAGE, null, pilihankeluar, pilihankeluar[0]);
        if (menukeluar == 0) {
            cController.tampilanmasukpengguna();   // menutup dashboard ini lalu membuka halaman login
        }
    }
}
