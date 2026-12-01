package com.views;
import com.templates.cDashboardframe;
import com.partials.*;
import com.program.cController;
import com.program.cModel;

import java.text.NumberFormat;
import java.util.Locale;

import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class cMitraview extends cDashboardframe{

  Integer idMitra = null;
  Integer idSelected = null;

  // sidebar menu
  private cSidebarmenu menuBeranda = new cSidebarmenu("Beranda", 70);
  private cSidebarmenu menuInfoSaldo = new cSidebarmenu("Info Saldo", 70+50);
  private cSidebarmenu menuRequestPulsa = new cSidebarmenu("Request Pulsa", 70+50+50);
  private cSidebarmenu menuTransaksiSaya = new cSidebarmenu("Transaksi Saya", 70+50+50+50);
  private cSidebarmenu menuLogout = new cSidebarmenu("Logout", 70+50+50+50+50);

  // components of beranda
  private cInfo labelSisaSaldoBeranda = new cInfo("Sisa Saldo Anda", 25, 20);
  private cInfonilai valueSisaSaldoBeranda = new cInfonilai("0", 25, 60);
  private cInfo labelPelayananBeranda = new cInfo("Pelayanan Pulsa Customer", 25, 150);
  private cInfonilai valuePelayananBeranda = new cInfonilai("0", 25, 190);
  private cInfo labelRequestPulsaBeranda = new cInfo("Request Pulsa Customer Saat Ini", 25, 280);
  private cInfonilai valueRequestPulsaBeranda = new cInfonilai("0", 25, 320);


  private cInfo labelSisaSaldoInfoSaldo = new cInfo("Sisa Saldo Anda", 25, 20);
  private cInfonilai valueSisaSaldoInfoSaldo = new cInfonilai("0", 25, 60);
  private cInfo labelRequestSaldoInfoSaldo = new cInfo("Riwayat Request Saldo", 25, 150);
  private cTable tblDataRequestSaldo;
  private cScrollpane spDataRequestSaldo;
  private cInfo labelDoRequestSaldoInfoSaldo = new cInfo("Request Tambah Saldo", 490, 20);
  private cErrorlabel errorDoRequestSaldoInfoSaldo = new cErrorlabel("tidak bisa melakukan request jika saldo masih diatas 100K", 490, 60, 400, false);
  private cBluebutton btnRequestSaldo = new cBluebutton("Request", 490, 90, 155);


  private cInfo labelDataRequestPulsa = new cInfo("Request Pulsa Customer", 25, 20);
  private cTable tblDataRequestPulsa;
  private cScrollpane spDataRequestPulsa;
  private cBluebutton btnIsiPulsa = new cBluebutton("Isi Pulsa", 25, 280, 155);


  private cInfo labelDataTransaksiSaya = new cInfo("Data Pelayanan Pulsa Berhasil Anda", 25, 20);
  private cTable tblDataTransaksiSaya;
  private cScrollpane spDataTransaksiSaya;

  private static String rupiah(int angka)
  {
    return "Rp " + NumberFormat.getInstance(Locale.forLanguageTag("id-ID")).format(angka);
  }

  private void resetSidebar()
  {
    cSidebarmenu[] semuaMenu = { menuBeranda, menuInfoSaldo, menuRequestPulsa, menuTransaksiSaya };
    for (cSidebarmenu m : semuaMenu) {
      m.setForeground(cColor.GRAY);
      m.setBackground(cColor.WHITE);
      m.aturbilahsisitidakaktif();
    }
    menuLogout.aturbilahsisitidakaktif();
  }

  private void mulaiHalaman(cSidebarmenu menuAktif, String judul)
  {
    idSelected = null;
    resetSidebar();
    menuAktif.setBackground(cColor.BLUE);
    menuAktif.setForeground(cColor.WHITE);
    menuAktif.aturbilahsisiaktif();
    namamenu.setText(judul);   // dulu salah memakai namabagian (judul di header ungu)
    kontenutama.removeAll();
  }

  private void selesaiHalaman()
  {
    kontenutama.revalidate();
    kontenutama.repaint();
  }

  private java.awt.event.MouseAdapter klik(Runnable aksi)
  {
    return new java.awt.event.MouseAdapter() {
      @Override
      public void mouseClicked(java.awt.event.MouseEvent me) {
        aksi.run();
      }
    };
  }

  public cMitraview( Integer id )
  {
    super("Dashboard Mitra");
    idMitra = id;
    namabagian.setText("Mitra | " + cModel.ambilnamamitra(idMitra));

    tblDataRequestSaldo = new cTable(new DefaultTableModel());
    spDataRequestSaldo = new cScrollpane(tblDataRequestSaldo, 25, 190, 400, 220);
    tblDataRequestPulsa = new cTable(new DefaultTableModel());
    spDataRequestPulsa = new cScrollpane(tblDataRequestPulsa, 25, 76, 740, 190);
    tblDataTransaksiSaya = new cTable(new DefaultTableModel());
    spDataTransaksiSaya = new cScrollpane(tblDataTransaksiSaya, 25, 76, 740, 310);

    menuBeranda.addMouseListener(klik(this::initsBeranda));
    menuInfoSaldo.addMouseListener(klik(this::initsInfoSaldo));
    menuRequestPulsa.addMouseListener(klik(this::initsRequestPulsa));
    menuTransaksiSaya.addMouseListener(klik(this::initsTransaksiSaya));
    menuLogout.addMouseListener(klik(this::logout));

    btnRequestSaldo.addActionListener(e -> requestSaldo());
    btnIsiPulsa.addActionListener(e -> isiPulsa());

    bilahsamping.add(menuBeranda);
    bilahsamping.add(menuInfoSaldo);
    bilahsamping.add(menuRequestPulsa);
    bilahsamping.add(menuTransaksiSaya);
    bilahsamping.add(menuLogout);

    initsBeranda();
  }

  private void initsBeranda()
  {
    mulaiHalaman(menuBeranda, "Beranda");
    valueSisaSaldoBeranda.setText(rupiah(cModel.ambilsaldomitra(idMitra)));
    valuePelayananBeranda.setText(String.valueOf(cModel.hitungpelayananmitra(idMitra)));
    valueRequestPulsaBeranda.setText(String.valueOf(cModel.hitungrequestpulsapending()));
    kontenutama.add(labelSisaSaldoBeranda);
    kontenutama.add(valueSisaSaldoBeranda);
    kontenutama.add(labelPelayananBeranda);
    kontenutama.add(valuePelayananBeranda);
    kontenutama.add(labelRequestPulsaBeranda);
    kontenutama.add(valueRequestPulsaBeranda);
    selesaiHalaman();
  }

  private void initsInfoSaldo()
  {
    mulaiHalaman(menuInfoSaldo, "Informasi Saldo");
    int saldo = cModel.ambilsaldomitra(idMitra);
    valueSisaSaldoInfoSaldo.setText(rupiah(saldo));
    tblDataRequestSaldo.setModel(cModel.ambilrequestsaldomitra(idMitra));
    tblDataRequestSaldo.sembunyikanKolom(0);
    kontenutama.add(labelSisaSaldoInfoSaldo);
    kontenutama.add(valueSisaSaldoInfoSaldo);
    kontenutama.add(labelRequestSaldoInfoSaldo);
    kontenutama.add(spDataRequestSaldo);
    kontenutama.add(labelDoRequestSaldoInfoSaldo);
    // pesan error hanya muncul jika saldo memang masih di atas batas
    if (saldo > cModel.BATAS_REQUEST_SALDO) {
      kontenutama.add(errorDoRequestSaldoInfoSaldo);
    }
    kontenutama.add(btnRequestSaldo);
    selesaiHalaman();
  }

  private void requestSaldo()
  {
    if (cModel.ambilsaldomitra(idMitra) > cModel.BATAS_REQUEST_SALDO) {
      JOptionPane.showMessageDialog(this, "Saldo masih di atas " + rupiah(cModel.BATAS_REQUEST_SALDO)
        + ", belum bisa request.", "Peringatan", JOptionPane.WARNING_MESSAGE);
      return;
    }
    String input = JOptionPane.showInputDialog(this, "Jumlah saldo yang diminta (minimal 10000):", "100000");
    if (input == null) {
      return; // dibatalkan
    }
    int jumlah;
    try {
      jumlah = Integer.parseInt(input.trim().replace(".", ""));
    } catch (NumberFormatException e) {
      jumlah = -1;
    }
    if (jumlah < 10000) {
      JOptionPane.showMessageDialog(this, "Jumlah harus angka minimal 10000.", "Peringatan", JOptionPane.WARNING_MESSAGE);
      return;
    }
    int hasil = cModel.requestsaldo(idMitra, jumlah);
    if (hasil == cModel.BERHASIL) {
      JOptionPane.showMessageDialog(this, "Request saldo " + rupiah(jumlah) + " terkirim. Tunggu persetujuan admin.");
    } else if (hasil == cModel.SUDAH_DIPROSES) {
      JOptionPane.showMessageDialog(this, "Masih ada request saldo yang menunggu persetujuan admin.",
        "Peringatan", JOptionPane.WARNING_MESSAGE);
    } else if (hasil == cModel.SALDO_TIDAK_CUKUP) {
      JOptionPane.showMessageDialog(this, "Saldo masih di atas batas, belum bisa request.",
        "Peringatan", JOptionPane.WARNING_MESSAGE);
    } else {
      JOptionPane.showMessageDialog(this, "Request saldo gagal.", "Gagal", JOptionPane.ERROR_MESSAGE);
    }
    initsInfoSaldo();
  }

  private void initsRequestPulsa()
  {
    mulaiHalaman(menuRequestPulsa, "Request Pulsa Customer");
    tblDataRequestPulsa.setModel(cModel.ambilrequestpulsapending());
    tblDataRequestPulsa.sembunyikanKolom(0);
    kontenutama.add(labelDataRequestPulsa);
    kontenutama.add(spDataRequestPulsa);
    kontenutama.add(btnIsiPulsa);
    selesaiHalaman();
  }

  private void isiPulsa()
  {
    Object idTransaksi = tblDataRequestPulsa.nilaiTerpilih(0);
    if (idTransaksi == null) {
      JOptionPane.showMessageDialog(this, "Pilih dulu request pulsa yang akan diisi.",
        "Peringatan", JOptionPane.WARNING_MESSAGE);
      return;
    }
    String nama = String.valueOf(tblDataRequestPulsa.nilaiTerpilih(1));
    int jumlah = ((Number) tblDataRequestPulsa.nilaiTerpilih(3)).intValue();
    int konfirmasi = JOptionPane.showConfirmDialog(this,
      "Isi pulsa " + rupiah(jumlah) + " untuk " + nama + "?\nSaldo Anda akan berkurang " + rupiah(jumlah) + ".",
      "Konfirmasi", JOptionPane.YES_NO_OPTION);
    if (konfirmasi != JOptionPane.YES_OPTION) {
      return;
    }
    int hasil = cModel.isipulsa(idMitra, ((Number) idTransaksi).intValue());
    if (hasil == cModel.BERHASIL) {
      JOptionPane.showMessageDialog(this, "Pulsa berhasil diisi.");
    } else if (hasil == cModel.SALDO_TIDAK_CUKUP) {
      JOptionPane.showMessageDialog(this, "Saldo Anda tidak cukup. Silakan request saldo dulu.",
        "Saldo kurang", JOptionPane.WARNING_MESSAGE);
    } else if (hasil == cModel.SUDAH_DIPROSES) {
      JOptionPane.showMessageDialog(this, "Request ini sudah diisi mitra lain.",
        "Peringatan", JOptionPane.WARNING_MESSAGE);
    } else {
      JOptionPane.showMessageDialog(this, "Pengisian pulsa gagal.", "Gagal", JOptionPane.ERROR_MESSAGE);
    }
    initsRequestPulsa();
  }

  private void initsTransaksiSaya()
  {
    mulaiHalaman(menuTransaksiSaya, "Transaksi Pulsa Anda");
    tblDataTransaksiSaya.setModel(cModel.ambiltransaksipulsamitra(idMitra));
    tblDataTransaksiSaya.sembunyikanKolom(0);
    kontenutama.add(labelDataTransaksiSaya);
    kontenutama.add(spDataTransaksiSaya);
    selesaiHalaman();
  }

  private void logout()
  {
    Object[] options = { "YA", "BATAL" };
    int confirm = JOptionPane.showOptionDialog(this, "Yakin ingin logout?", "Logout",
      JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE, null, options, options[0]);
    if (confirm == 0) {
      cController.tampilanmasukmitra();   // menutup dashboard ini lalu membuka halaman login mitra
    }
  }
}
