package com.views;
import com.templates.cDashboardframe;
import com.partials.*;
import com.program.cController;
import com.program.cModel;

import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import javax.swing.ButtonGroup;


public class cAdminview extends cDashboardframe{


  private Integer idSelected = null;

  
  private cSidebarmenu menuBeranda = new cSidebarmenu("Beranda", 70);
  private cSidebarmenu menuDataMitra = new cSidebarmenu("Data Mitra", 70+50);
  private cSidebarmenu menuDataCustomer = new cSidebarmenu("Data Customer", 70+50+50);
  private cSidebarmenu menuDataPaket = new cSidebarmenu("Data Paket", 70+50+50+50);
  private cSidebarmenu menuRequestSaldo = new cSidebarmenu("Request Saldo", 70+50+50+50+50);
  private cSidebarmenu menuCalonMitra = new cSidebarmenu("Calon Mitra", 70+50+50+50+50+50);
  private cSidebarmenu menuTransaksiPulsa = new cSidebarmenu("Transaksi Pulsa", 70+50+50+50+50+50+50);
  private cSidebarmenu menuTransaksiPaket = new cSidebarmenu("Transaksi Paket", 70+50+50+50+50+50+50+50);
  private cSidebarmenu menuLogout = new cSidebarmenu("Logout", 70+50+50+50+50+50+50+50+50);

private cInfo labelJmlDataMitraBeranda = new cInfo("Jumlah Data Mitra Terverifikasi", 25, 20);
private cInfonilai valueJmlDataMitraBeranda = new cInfonilai("0", 25, 60);
private cInfo labelJmlDataCustomerBeranda = new cInfo("Jumlah Data Customer Aktif", 25, 150);
private cInfonilai valueJmlDataCustomerBeranda = new cInfonilai("0", 25, 190);
private cInfo labelJmlTransaksiPulsaBeranda = new cInfo("Jumlah Transaksi Pulsa Berhasil", 25, 280);
private cInfonilai valueJmlTransaksiPulsaBeranda = new cInfonilai("0", 25, 320);
private cInfo labelJmlTransaksiPaketBeranda = new cInfo("Jumlah Transaksi Paket Berhasil", 495, 20);
private cInfonilai valueJmlTransaksiPaketBeranda = new cInfonilai("0", 495, 60);
private cInfo labelJmlCalonMitraBeranda = new cInfo("Jumlah Data Calon Mitra", 495, 150);
private cInfonilai valueJmlCalonMitraBeranda = new cInfonilai("0", 495, 190);
private cInfo labelJmlRequestSaldoBeranda = new cInfo("Jumlah Request Saldo Pending", 495, 280);
private cInfonilai valueJmlRequestSaldoBeranda = new cInfonilai("0", 495, 320);

 
  private cInfo labelDataMitra = new cInfo("Data Mitra Terverifikasi", 25, 20);
  private cFormlabel labelCariDataMitra = new cFormlabel("Cari", 25, 75, 55, false);
  private cTextfield txtCariDataMitra = new cTextfield(83, 70, 350, false);
  private cTable tblDataDataMitra;
  private cScrollpane spDataDataMitra;
  private cRedbutton btnHapusDataMitra = new cRedbutton("Hapus", 25, 446, 110);
  

  private cInfo labelDataCustomer = new cInfo("Data Customer Aktif", 25, 20);
  private cFormlabel labelCariDataCustomer = new cFormlabel("Cari", 25, 75, 55, false);
  private cTextfield txtCariDataCustomer = new cTextfield(83, 70, 350, false);
  private cTable tblDataDataCustomer;
  private cScrollpane spDataDataCustomer;
  private cRedbutton btnHapusDataCustomer = new cRedbutton("Hapus", 25, 446, 110);

  private cInfo labelDataPaket = new cInfo("Data Paket Kuota", 25, 20);
  private cFormlabel labelCariDataPaket = new cFormlabel("Cari", 25, 75, 55, false);
  private cTextfield txtCariDataPaket = new cTextfield(83, 70, 317, false);
  private cBluebutton btnTambahDataPaket = new cBluebutton("Tambah Paket", 418, 70, 162);
  private cRadionbutton rdSemuaDataPaket = new cRadionbutton("Semua", "all", 25, 115, 97);
  private cRadionbutton rdAktifDataPaket = new cRadionbutton("Aktif", "active", 132, 115, 72);
  private cRadionbutton rdTidakAktifDataPaket = new cRadionbutton("Tidak Aktif", "nonactive", 214, 115, 112);
  private ButtonGroup groupActionDataPaket = new ButtonGroup();
  private cTable tblDataDataPaket;
  private cScrollpane spDataDataPaket;
  private cGreenbutton btnUbahDataPaket = new cGreenbutton("Ubah", 25, 410, 92);
  private cInfo labelDeskripsiPaketDataPaket = new cInfo("Deskripsi Paket", 600, 145);
  private cTeksarea valueDeskripsiPaketDataPaket = new cTeksarea("", 600, 186, false);
  
 
  private cInfo labelTambahDataPaket = new cInfo("Isi form data paket dengan lengkap", 25, 20);
  private cFormlabel labelNamaPaketTambahDataPaket = new cFormlabel("Nama Paket", 25, 65, 550, false);
  private cTextfield txtNamaPaketTambahDataPaket = new cTextfield(25, 90, 550, false);
  private cErrorlabel errorNamaPaketTambahDataPaket = new cErrorlabel("nama paket tidak boleh kosong!", 25, 125, 550, false);
  private cFormlabel labelKuotaPaketTambahDataPaket = new cFormlabel("Kuota Paket", 25, 150, 550, false);
  private cTextfield txtKuotaPaketTambahDataPaket = new cTextfield(25, 175, 550, false);
  private cErrorlabel errorKuotaPaketTambahDataPaket = new cErrorlabel("kuota paket tidak boleh kosong!", 25, 210, 550, false);
  private cFormlabel labelHargaPaketTambahDataPaket = new cFormlabel("Harga Paket", 25, 235, 550, false);
  private cTextfield txtHargaPaketTambahDataPaket = new cTextfield(25, 260, 550, false);
  private cErrorlabel errorHargaPaketTambahDataPaket = new cErrorlabel("harga paket tidak boleh kosong!", 25, 295, 550, false);
  private cCheckbox chAktifTambahDataPaket = new cCheckbox("Aktifkan", "1", 25, 316, 100);
  private cBluebutton btnTambahPaketTambahDataPaket = new cBluebutton("Tambah", 25, 348, 110);
  private cRedbutton btnBatalTambahDataPaket = new cRedbutton("Batal", 155, 348, 110);
  private cFormlabel labelDeskripsiPaketTambahDataPaket = new cFormlabel("Deskripsi Paket", 595, 65, 370, false);
  private cTeksarea txtDeskripsiPaketTambahDataPaket = new cTeksarea(true);
  private cScrollpane spTxtDeskripsiPaketTambahDataPaket = new cScrollpane(txtDeskripsiPaketTambahDataPaket, 595, 90, 370, 205);
  private cErrorlabel errorDeskripsiPaketTambahDataPaket = new cErrorlabel("deskripsi paket tidak boleh kosong!", 595, 295, 370, false);


  private cInfo labelUbahDataPaket = new cInfo("Isi form data paket dengan lengkap", 25, 20);
  private cFormlabel labelNamaPaketUbahDataPaket = new cFormlabel("Nama Paket", 25, 65, 550, false);
  private cTextfield txtNamaPaketUbahDataPaket = new cTextfield(25, 90, 550, false);
  private cErrorlabel errorNamaPaketUbahDataPaket = new cErrorlabel("nama paket tidak boleh kosong!", 25, 125, 550, false);
  private cFormlabel labelKuotaPaketUbahDataPaket = new cFormlabel("Kuota Paket", 25, 150, 550, false);
  private cTextfield txtKuotaPaketUbahDataPaket = new cTextfield(25, 175, 550, false);
  private cErrorlabel errorKuotaPaketUbahDataPaket = new cErrorlabel("kuota paket tidak boleh kosong!", 25, 210, 550, false);
  private cFormlabel labelHargaPaketUbahDataPaket = new cFormlabel("Harga Paket", 25, 235, 550, false);
  private cTextfield txtHargaPaketUbahDataPaket = new cTextfield(25, 260, 550, false);
  private cErrorlabel errorHargaPaketUbahDataPaket = new cErrorlabel("harga paket tidak boleh kosong!", 25, 295, 550, false);
  private cCheckbox chAktifUbahDataPaket = new cCheckbox("Aktifkan", "1", 25, 316, 100);
  private cBluebutton btnUbahPaketUbahDataPaket = new cBluebutton("Ubah", 25, 348, 110);
  private cRedbutton btnBatalUbahDataPaket = new cRedbutton("Batal", 155, 348, 110);
  private cFormlabel labelDeskripsiPaketUbahDataPaket = new cFormlabel("Deskripsi Paket", 595, 65, 370, false);
  private cTeksarea txtDeskripsiPaketUbahDataPaket = new cTeksarea(true);
  private cScrollpane spTxtDeskripsiPaketUbahDataPaket = new cScrollpane(txtDeskripsiPaketUbahDataPaket, 595, 90, 370, 205);
  private cErrorlabel errorDeskripsiPaketUbahDataPaket = new cErrorlabel("deskripsi paket tidak boleh kosong!", 595, 295, 370, false);
  

  private cInfo labelRequestSaldo = new cInfo("Data Request Saldo Pending", 25, 20);
  private cFormlabel labelCariRequestSaldo = new cFormlabel("Cari", 25, 75, 55, false);
  private cTextfield txtCariRequestSaldo = new cTextfield(83, 70, 317, false);
  private cBluebutton btnLihatBerhasilRequestSaldo = new cBluebutton("Lihat Berhasil", 418, 70, 162);
  private cTable tblDataRequestSaldo;
  private cScrollpane spDataRequestSaldo;
  private cGreenbutton btnApproveRequestSaldo = new cGreenbutton("Setujui", 25, 446, 110);
  

  private cInfo labelRequestSaldoDone = new cInfo("Data Request Saldo Berhasil", 25, 20);
  private cFormlabel labelCariRequestSaldoDone = new cFormlabel("Cari", 25, 75, 55, false);
  private cTextfield txtCariRequestSaldoDone = new cTextfield(83, 70, 317, false);
  private cBluebutton btnLihatPendingRequestSaldoDone = new cBluebutton("Lihat Pending", 418, 70, 162);
  private cTable tblDataRequestSaldoDone;
  private cScrollpane spDataRequestSaldoDone;
  

  private cInfo labelCalonMitra = new cInfo("Data Request Calon Mitra", 25, 20);
  private cFormlabel labelCariCalonMitra = new cFormlabel("Cari", 25, 75, 55, false);
  private cTextfield txtCariCalonMitra = new cTextfield(83, 70, 350, false);
  private cTable tblDataCalonMitra;
  private cScrollpane spDataCalonMitra;
  private cGreenbutton btnApproveCalonMitra = new cGreenbutton("Setujui", 25, 446, 110);
  

  private cInfo labelTransaksiPulsa = new cInfo("Semua Data Transaksi Pulsa", 25, 20);
  private cFormlabel labelCariTransaksiPulsa = new cFormlabel("Cari", 25, 75, 55, false);
  private cTextfield txtCariTransaksiPulsa = new cTextfield(83, 70, 350, false);
  private cTable tblDataTransaksiPulsa;
  private cScrollpane spDataTransaksiPulsa;
  
  private cInfo labelTransaksiPaket = new cInfo("Semua Data Transaksi Paket", 25, 20);
  private cFormlabel labelCariTransaksiPaket = new cFormlabel("Cari", 25, 75, 55, false);
  private cTextfield txtCariTransaksiPaket = new cTextfield(83, 70, 350, false);
  private cTable tblDataTransaksiPaket;
  private cScrollpane spDataTransaksiPaket;





  // ==================================================================
  // HELPER TAMPILAN
  // ==================================================================

  private void resetSidebar()
  {
    cSidebarmenu[] semuaMenu = { menuBeranda, menuDataMitra, menuDataCustomer, menuDataPaket,
      menuRequestSaldo, menuCalonMitra, menuTransaksiPulsa, menuTransaksiPaket };
    for (cSidebarmenu m : semuaMenu) {
      m.setForeground(cColor.GRAY);
      m.setBackground(cColor.WHITE);
      m.aturbilahsisitidakaktif();
    }
    menuLogout.aturbilahsisitidakaktif();
  }

  /** Menandai menu aktif, mengosongkan konten, dan mengganti judul halaman. */
  private void mulaiHalaman(cSidebarmenu menuAktif, String judul)
  {
    idSelected = null;
    resetSidebar();
    menuAktif.setBackground(cColor.BLUE);
    menuAktif.setForeground(cColor.WHITE);
    menuAktif.aturbilahsisiaktif();
    namamenu.setText(judul);
    kontenutama.removeAll();
  }

  /**
   * Menggambar ulang konten. Dulu konten lama kadang masih terlihat karena
   * removeAll() tidak diikuti revalidate() dan repaint().
   */
  private void selesaiHalaman()
  {
    kontenutama.revalidate();
    kontenutama.repaint();
  }

  private void isiTabel(cTable tabel, DefaultTableModel data, int... kolomTersembunyi)
  {
    tabel.setModel(data);
    tabel.sembunyikanKolom(kolomTersembunyi);
  }

  private void pesan(String isi)
  {
    JOptionPane.showMessageDialog(this, isi);
  }

  private void pesanError(String isi)
  {
    JOptionPane.showMessageDialog(this, isi, "Peringatan", JOptionPane.WARNING_MESSAGE);
  }

  private boolean konfirmasi(String isi)
  {
    Object[] options = { "YA", "BATAL" };
    return JOptionPane.showOptionDialog(this, isi, "Konfirmasi",
      JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE, null, options, options[0]) == 0;
  }

  /** Mengubah teks jadi angka bulat positif, atau -1 jika tidak valid. */
  private int angkaPositif(String teks)
  {
    try {
      int n = Integer.parseInt(teks.trim().replace(".", ""));
      return n > 0 ? n : -1;
    } catch (NumberFormatException e) {
      return -1;
    }
  }

  // ==================================================================
  // CONSTRUCTOR: semua listener dipasang SEKALI di sini
  // ==================================================================

  public cAdminview()
  {
    super("Dashboard Admin");
    namabagian.setText("Admin");

    // tabel dibuat sekali, isinya diganti setiap halaman dibuka
    tblDataDataMitra = new cTable(new DefaultTableModel());
    spDataDataMitra = new cScrollpane(tblDataDataMitra, 25, 120, 555, 310);
    tblDataDataCustomer = new cTable(new DefaultTableModel());
    spDataDataCustomer = new cScrollpane(tblDataDataCustomer, 25, 120, 925, 310);
    tblDataDataPaket = new cTable(new DefaultTableModel());
    spDataDataPaket = new cScrollpane(tblDataDataPaket, 25, 145, 555, 250);
    tblDataRequestSaldo = new cTable(new DefaultTableModel());
    spDataRequestSaldo = new cScrollpane(tblDataRequestSaldo, 25, 120, 555, 310);
    tblDataRequestSaldoDone = new cTable(new DefaultTableModel());
    spDataRequestSaldoDone = new cScrollpane(tblDataRequestSaldoDone, 25, 120, 555, 310);
    tblDataCalonMitra = new cTable(new DefaultTableModel());
    spDataCalonMitra = new cScrollpane(tblDataCalonMitra, 25, 120, 555, 310);
    tblDataTransaksiPulsa = new cTable(new DefaultTableModel());
    spDataTransaksiPulsa = new cScrollpane(tblDataTransaksiPulsa, 25, 120, 930, 310);
    tblDataTransaksiPaket = new cTable(new DefaultTableModel());
    spDataTransaksiPaket = new cScrollpane(tblDataTransaksiPaket, 25, 120, 930, 310);

    groupActionDataPaket.add(rdSemuaDataPaket);
    groupActionDataPaket.add(rdAktifDataPaket);
    groupActionDataPaket.add(rdTidakAktifDataPaket);
    rdSemuaDataPaket.setSelected(true);

    // --- sidebar ---
    menuBeranda.addMouseListener(klik(this::initsBeranda));
    menuDataMitra.addMouseListener(klik(this::initsDataMitra));
    menuDataCustomer.addMouseListener(klik(this::initsDataCustomer));
    menuDataPaket.addMouseListener(klik(this::initsDataPaket));
    menuRequestSaldo.addMouseListener(klik(this::initsRequestSaldo));
    menuCalonMitra.addMouseListener(klik(this::initsCalonMitra));
    menuTransaksiPulsa.addMouseListener(klik(this::initsTransaksiPulsa));
    menuTransaksiPaket.addMouseListener(klik(this::initsTransaksiPaket));
    menuLogout.addMouseListener(klik(this::initsLogout));

    // --- pencarian: ketik kata kunci lalu tekan Enter ---
    txtCariDataMitra.addActionListener(e ->
      isiTabel(tblDataDataMitra, cModel.ambilsemuasaldomitra(txtCariDataMitra.getText()), 0, 1));
    txtCariDataCustomer.addActionListener(e ->
      isiTabel(tblDataDataCustomer, cModel.ambilpulsakuotapelanggan(txtCariDataCustomer.getText()), 0, 1));
    txtCariDataPaket.addActionListener(e -> muatTabelPaket());
    txtCariRequestSaldo.addActionListener(e ->
      isiTabel(tblDataRequestSaldo, cModel.ambiltransaksisaldopending(txtCariRequestSaldo.getText()), 0, 1));
    txtCariRequestSaldoDone.addActionListener(e ->
      isiTabel(tblDataRequestSaldoDone, cModel.ambiltransaksisaldoselesai(txtCariRequestSaldoDone.getText()), 0, 1));
    txtCariCalonMitra.addActionListener(e ->
      isiTabel(tblDataCalonMitra, cModel.ambilmitratidakterverifikasi(txtCariCalonMitra.getText()), 0));
    txtCariTransaksiPulsa.addActionListener(e ->
      isiTabel(tblDataTransaksiPulsa, cModel.ambilsemuatransaksipulsa(txtCariTransaksiPulsa.getText()), 0));
    txtCariTransaksiPaket.addActionListener(e ->
      isiTabel(tblDataTransaksiPaket, cModel.ambilsemuatransaksipaket(txtCariTransaksiPaket.getText()), 0));

    // --- data mitra & customer ---
    btnHapusDataMitra.addActionListener(e -> hapusMitra());
    btnHapusDataCustomer.addActionListener(e -> hapusCustomer());

    // --- data paket ---
    rdSemuaDataPaket.addActionListener(e -> muatTabelPaket());
    rdAktifDataPaket.addActionListener(e -> muatTabelPaket());
    rdTidakAktifDataPaket.addActionListener(e -> muatTabelPaket());
    tblDataDataPaket.getSelectionModel().addListSelectionListener(e -> {
      if (!e.getValueIsAdjusting()) {
        tampilkanDeskripsiPaket();
      }
    });
    btnTambahDataPaket.addActionListener(e -> initsTambahPaket());
    btnUbahDataPaket.addActionListener(e -> initsUbahPaket());
    btnTambahPaketTambahDataPaket.addActionListener(e -> simpanPaketBaru());
    btnBatalTambahDataPaket.addActionListener(e -> initsDataPaket());
    btnUbahPaketUbahDataPaket.addActionListener(e -> simpanUbahPaket());
    btnBatalUbahDataPaket.addActionListener(e -> initsDataPaket());

    // --- request saldo & calon mitra ---
    btnLihatBerhasilRequestSaldo.addActionListener(e -> initsRequestSaldoDone());
    btnLihatPendingRequestSaldoDone.addActionListener(e -> initsRequestSaldo());
    btnApproveRequestSaldo.addActionListener(e -> setujuiSaldo());
    btnApproveCalonMitra.addActionListener(e -> setujuiCalonMitra());

    bilahsamping.add(menuBeranda);
    bilahsamping.add(menuDataMitra);
    bilahsamping.add(menuDataCustomer);
    bilahsamping.add(menuDataPaket);
    bilahsamping.add(menuRequestSaldo);
    bilahsamping.add(menuCalonMitra);
    bilahsamping.add(menuTransaksiPulsa);
    bilahsamping.add(menuTransaksiPaket);
    bilahsamping.add(menuLogout);

    initsBeranda();
  }

  /** Membuat listener klik mouse dari sebuah aksi. */
  private java.awt.event.MouseAdapter klik(Runnable aksi)
  {
    return new java.awt.event.MouseAdapter() {
      @Override
      public void mouseClicked(java.awt.event.MouseEvent me) {
        aksi.run();
      }
    };
  }

  // ==================================================================
  // HALAMAN
  // ==================================================================

  private void initsBeranda()
  {
    mulaiHalaman(menuBeranda, "Beranda");
    valueJmlDataMitraBeranda.setText(String.valueOf(cModel.hitungmitraterverifikasi()));
    valueJmlDataCustomerBeranda.setText(String.valueOf(cModel.hitungpelanggan()));
    valueJmlTransaksiPulsaBeranda.setText(String.valueOf(cModel.hitungtransaksipulsaselesai()));
    valueJmlTransaksiPaketBeranda.setText(String.valueOf(cModel.hitungtransaksipaketselesai()));
    valueJmlCalonMitraBeranda.setText(String.valueOf(cModel.hitungmitratidakterverifikasi()));
    valueJmlRequestSaldoBeranda.setText(String.valueOf(cModel.hitungtransaksisaldoundur()));
    kontenutama.add(labelJmlDataMitraBeranda);
    kontenutama.add(valueJmlDataMitraBeranda);
    kontenutama.add(labelJmlDataCustomerBeranda);
    kontenutama.add(valueJmlDataCustomerBeranda);
    kontenutama.add(labelJmlTransaksiPulsaBeranda);
    kontenutama.add(valueJmlTransaksiPulsaBeranda);
    kontenutama.add(labelJmlTransaksiPaketBeranda);
    kontenutama.add(valueJmlTransaksiPaketBeranda);
    kontenutama.add(labelJmlCalonMitraBeranda);
    kontenutama.add(valueJmlCalonMitraBeranda);
    kontenutama.add(labelJmlRequestSaldoBeranda);
    kontenutama.add(valueJmlRequestSaldoBeranda);
    selesaiHalaman();
  }

  private void initsDataMitra()
  {
    mulaiHalaman(menuDataMitra, "Data Mitra");
    txtCariDataMitra.setText("");
    isiTabel(tblDataDataMitra, cModel.ambilsemuasaldomitra(""), 0, 1);
    kontenutama.add(labelDataMitra);
    kontenutama.add(labelCariDataMitra);
    kontenutama.add(txtCariDataMitra);
    kontenutama.add(spDataDataMitra);
    kontenutama.add(btnHapusDataMitra);
    selesaiHalaman();
  }

  private void hapusMitra()
  {
    Object idMitra = tblDataDataMitra.nilaiTerpilih(1);
    if (idMitra == null) {
      pesanError("Pilih dulu mitra yang akan dihapus.");
      return;
    }
    String nama = String.valueOf(tblDataDataMitra.nilaiTerpilih(2));
    if (konfirmasi("Hapus mitra \"" + nama + "\"?")) {
      if (cModel.hapusmitra(((Number) idMitra).intValue())) {
        pesan("Mitra berhasil dihapus.");
      } else {
        pesanError("Mitra gagal dihapus.");
      }
      isiTabel(tblDataDataMitra, cModel.ambilsemuasaldomitra(txtCariDataMitra.getText()), 0, 1);
    }
  }

  private void initsDataCustomer()
  {
    mulaiHalaman(menuDataCustomer, "Data Customer");
    txtCariDataCustomer.setText("");
    isiTabel(tblDataDataCustomer, cModel.ambilpulsakuotapelanggan(""), 0, 1);
    kontenutama.add(labelDataCustomer);
    kontenutama.add(labelCariDataCustomer);
    kontenutama.add(txtCariDataCustomer);
    kontenutama.add(spDataDataCustomer);
    kontenutama.add(btnHapusDataCustomer);
    selesaiHalaman();
  }

  private void hapusCustomer()
  {
    Object idCustomer = tblDataDataCustomer.nilaiTerpilih(1);
    if (idCustomer == null) {
      pesanError("Pilih dulu customer yang akan dihapus.");
      return;
    }
    String nama = String.valueOf(tblDataDataCustomer.nilaiTerpilih(2));
    if (konfirmasi("Hapus customer \"" + nama + "\"?")) {
      if (cModel.hapuspelanggan(((Number) idCustomer).intValue())) {
        pesan("Customer berhasil dihapus.");
      } else {
        pesanError("Customer gagal dihapus.");
      }
      isiTabel(tblDataDataCustomer, cModel.ambilpulsakuotapelanggan(txtCariDataCustomer.getText()), 0, 1);
    }
  }

  // ------------------------- PAKET -------------------------

  private void muatTabelPaket()
  {
    String filter = groupActionDataPaket.getSelection() == null
      ? "all" : groupActionDataPaket.getSelection().getActionCommand();
    isiTabel(tblDataDataPaket, cModel.ambilpaket(filter, txtCariDataPaket.getText()), 0);
    valueDeskripsiPaketDataPaket.setText("Klik salah satu paket untuk melihat deskripsinya.");
  }

  private void tampilkanDeskripsiPaket()
  {
    // getSelectedRow() bernilai -1 jika belum ada baris dipilih -> dicek di nilaiTerpilih()
    Object idPaket = tblDataDataPaket.nilaiTerpilih(0);
    if (idPaket == null) {
      return;
    }
    Object[] detail = cModel.ambildetailpaket(((Number) idPaket).intValue());
    valueDeskripsiPaketDataPaket.setText(detail == null ? "-" : String.valueOf(detail[2]));
  }

  private void initsDataPaket()
  {
    mulaiHalaman(menuDataPaket, "Data Paket");
    muatTabelPaket();
    kontenutama.add(labelDataPaket);
    kontenutama.add(labelCariDataPaket);
    kontenutama.add(txtCariDataPaket);
    kontenutama.add(btnTambahDataPaket);
    kontenutama.add(rdSemuaDataPaket);
    kontenutama.add(rdAktifDataPaket);
    kontenutama.add(rdTidakAktifDataPaket);
    kontenutama.add(spDataDataPaket);
    kontenutama.add(btnUbahDataPaket);
    kontenutama.add(labelDeskripsiPaketDataPaket);
    kontenutama.add(valueDeskripsiPaketDataPaket);
    selesaiHalaman();
  }

  private void initsTambahPaket()
  {
    mulaiHalaman(menuDataPaket, "Tambah Data Paket");
    txtNamaPaketTambahDataPaket.setText("");
    txtKuotaPaketTambahDataPaket.setText("");
    txtHargaPaketTambahDataPaket.setText("");
    txtDeskripsiPaketTambahDataPaket.setText("");
    chAktifTambahDataPaket.setSelected(true);
    kontenutama.add(labelTambahDataPaket);
    kontenutama.add(labelNamaPaketTambahDataPaket);
    kontenutama.add(txtNamaPaketTambahDataPaket);
    kontenutama.add(labelKuotaPaketTambahDataPaket);
    kontenutama.add(txtKuotaPaketTambahDataPaket);
    kontenutama.add(labelHargaPaketTambahDataPaket);
    kontenutama.add(txtHargaPaketTambahDataPaket);
    kontenutama.add(chAktifTambahDataPaket);
    kontenutama.add(btnTambahPaketTambahDataPaket);
    kontenutama.add(btnBatalTambahDataPaket);
    kontenutama.add(labelDeskripsiPaketTambahDataPaket);
    kontenutama.add(spTxtDeskripsiPaketTambahDataPaket);
    // label error TIDAK ditambahkan di sini; hanya muncul jika isian salah
    selesaiHalaman();
  }

  /**
   * Validasi form paket. Label error ditambah/dihapus sesuai isian.
   * Mengembalikan {kuota, harga} jika semua valid, atau null jika ada yang salah.
   */
  private int[] validasiPaket(cTextfield nama, cTextfield kuota, cTextfield harga, cTeksarea deskripsi,
                              cErrorlabel errNama, cErrorlabel errKuota, cErrorlabel errHarga, cErrorlabel errDeskripsi)
  {
    kontenutama.remove(errNama);
    kontenutama.remove(errKuota);
    kontenutama.remove(errHarga);
    kontenutama.remove(errDeskripsi);
    boolean valid = true;
    if (nama.getText().trim().isEmpty()) {
      kontenutama.add(errNama); valid = false;
    }
    int nilaiKuota = angkaPositif(kuota.getText());
    if (nilaiKuota < 0) {
      errKuota.setText("kuota harus angka lebih dari 0 (dalam GB)!");
      kontenutama.add(errKuota); valid = false;
    }
    int nilaiHarga = angkaPositif(harga.getText());
    if (nilaiHarga < 0) {
      errHarga.setText("harga harus angka lebih dari 0!");
      kontenutama.add(errHarga); valid = false;
    }
    if (deskripsi.getText().trim().isEmpty()) {
      kontenutama.add(errDeskripsi); valid = false;
    }
    selesaiHalaman();
    return valid ? new int[] {nilaiKuota, nilaiHarga} : null;
  }

  private void simpanPaketBaru()
  {
    int[] angka = validasiPaket(txtNamaPaketTambahDataPaket, txtKuotaPaketTambahDataPaket,
      txtHargaPaketTambahDataPaket, txtDeskripsiPaketTambahDataPaket,
      errorNamaPaketTambahDataPaket, errorKuotaPaketTambahDataPaket,
      errorHargaPaketTambahDataPaket, errorDeskripsiPaketTambahDataPaket);
    if (angka == null) {
      return;
    }
    boolean berhasil = cModel.tambahpaket(txtNamaPaketTambahDataPaket.getText().trim(),
      txtDeskripsiPaketTambahDataPaket.getText().trim(), angka[0], angka[1],
      chAktifTambahDataPaket.isSelected());
    if (berhasil) {
      pesan("Paket berhasil ditambahkan.");
      initsDataPaket();
    } else {
      pesanError("Paket gagal ditambahkan.");
    }
  }

  private void initsUbahPaket()
  {
    Object idPaket = tblDataDataPaket.nilaiTerpilih(0);
    if (idPaket == null) {
      pesanError("Pilih dulu paket yang akan diubah.");
      return;
    }
    Object[] detail = cModel.ambildetailpaket(((Number) idPaket).intValue());
    if (detail == null) {
      pesanError("Data paket tidak ditemukan.");
      return;
    }
    mulaiHalaman(menuDataPaket, "Ubah Data Paket");
    idSelected = ((Number) idPaket).intValue();   // diisi SETELAH mulaiHalaman (yang me-reset idSelected)
    txtNamaPaketUbahDataPaket.setText(String.valueOf(detail[1]));
    txtDeskripsiPaketUbahDataPaket.setText(String.valueOf(detail[2]));
    txtKuotaPaketUbahDataPaket.setText(String.valueOf(detail[3]));
    txtHargaPaketUbahDataPaket.setText(String.valueOf(detail[4]));
    chAktifUbahDataPaket.setSelected("1".equals(String.valueOf(detail[5])));
    kontenutama.add(labelUbahDataPaket);
    kontenutama.add(labelNamaPaketUbahDataPaket);
    kontenutama.add(txtNamaPaketUbahDataPaket);
    kontenutama.add(labelKuotaPaketUbahDataPaket);
    kontenutama.add(txtKuotaPaketUbahDataPaket);
    kontenutama.add(labelHargaPaketUbahDataPaket);
    kontenutama.add(txtHargaPaketUbahDataPaket);
    kontenutama.add(chAktifUbahDataPaket);
    kontenutama.add(btnUbahPaketUbahDataPaket);
    kontenutama.add(btnBatalUbahDataPaket);
    kontenutama.add(labelDeskripsiPaketUbahDataPaket);
    kontenutama.add(spTxtDeskripsiPaketUbahDataPaket);
    selesaiHalaman();
  }

  private void simpanUbahPaket()
  {
    if (idSelected == null) {
      initsDataPaket();
      return;
    }
    int[] angka = validasiPaket(txtNamaPaketUbahDataPaket, txtKuotaPaketUbahDataPaket,
      txtHargaPaketUbahDataPaket, txtDeskripsiPaketUbahDataPaket,
      errorNamaPaketUbahDataPaket, errorKuotaPaketUbahDataPaket,
      errorHargaPaketUbahDataPaket, errorDeskripsiPaketUbahDataPaket);
    if (angka == null) {
      return;
    }
    boolean berhasil = cModel.ubahpaket(idSelected, txtNamaPaketUbahDataPaket.getText().trim(),
      txtDeskripsiPaketUbahDataPaket.getText().trim(), angka[0], angka[1],
      chAktifUbahDataPaket.isSelected());
    if (berhasil) {
      pesan("Paket berhasil diubah.");
      initsDataPaket();
    } else {
      pesanError("Paket gagal diubah.");
    }
  }

  // ------------------------- REQUEST SALDO -------------------------

  private void initsRequestSaldo()
  {
    mulaiHalaman(menuRequestSaldo, "Request Saldo Pending");
    txtCariRequestSaldo.setText("");
    isiTabel(tblDataRequestSaldo, cModel.ambiltransaksisaldopending(""), 0, 1);
    kontenutama.add(labelRequestSaldo);
    kontenutama.add(labelCariRequestSaldo);
    kontenutama.add(txtCariRequestSaldo);
    kontenutama.add(btnLihatBerhasilRequestSaldo);
    kontenutama.add(spDataRequestSaldo);
    kontenutama.add(btnApproveRequestSaldo);
    selesaiHalaman();
  }

  private void setujuiSaldo()
  {
    Object idTransaksi = tblDataRequestSaldo.nilaiTerpilih(0);
    if (idTransaksi == null) {
      pesanError("Pilih dulu request saldo yang akan disetujui.");
      return;
    }
    String nama = String.valueOf(tblDataRequestSaldo.nilaiTerpilih(2));
    String jumlah = String.valueOf(tblDataRequestSaldo.nilaiTerpilih(3));
    if (!konfirmasi("Setujui request saldo " + jumlah + " untuk " + nama + "?")) {
      return;
    }
    int hasil = cModel.setujuisaldo(((Number) idTransaksi).intValue());
    if (hasil == cModel.BERHASIL) {
      pesan("Request saldo disetujui. Saldo mitra sudah bertambah.");
    } else if (hasil == cModel.SUDAH_DIPROSES) {
      pesanError("Request ini sudah diproses sebelumnya.");
    } else {
      pesanError("Gagal menyetujui request saldo.");
    }
    isiTabel(tblDataRequestSaldo, cModel.ambiltransaksisaldopending(txtCariRequestSaldo.getText()), 0, 1);
  }

  private void initsRequestSaldoDone()
  {
    mulaiHalaman(menuRequestSaldo, "Request Saldo Berhasil");
    txtCariRequestSaldoDone.setText("");
    isiTabel(tblDataRequestSaldoDone, cModel.ambiltransaksisaldoselesai(""), 0, 1);
    kontenutama.add(labelRequestSaldoDone);
    kontenutama.add(labelCariRequestSaldoDone);
    kontenutama.add(txtCariRequestSaldoDone);
    kontenutama.add(btnLihatPendingRequestSaldoDone);
    kontenutama.add(spDataRequestSaldoDone);
    selesaiHalaman();
  }

  // ------------------------- CALON MITRA -------------------------

  private void initsCalonMitra()
  {
    mulaiHalaman(menuCalonMitra, "Calon Mitra");
    txtCariCalonMitra.setText("");
    isiTabel(tblDataCalonMitra, cModel.ambilmitratidakterverifikasi(""), 0);
    kontenutama.add(labelCalonMitra);
    kontenutama.add(labelCariCalonMitra);
    kontenutama.add(txtCariCalonMitra);
    kontenutama.add(spDataCalonMitra);
    kontenutama.add(btnApproveCalonMitra);
    selesaiHalaman();
  }

  private void setujuiCalonMitra()
  {
    Object idMitra = tblDataCalonMitra.nilaiTerpilih(0);
    if (idMitra == null) {
      pesanError("Pilih dulu calon mitra yang akan disetujui.");
      return;
    }
    String nama = String.valueOf(tblDataCalonMitra.nilaiTerpilih(1));
    if (!konfirmasi("Setujui \"" + nama + "\" sebagai mitra?")) {
      return;
    }
    if (cModel.setujuimitra(((Number) idMitra).intValue())) {
      pesan("Mitra berhasil diverifikasi dan sekarang bisa login.");
    } else {
      pesanError("Gagal memverifikasi mitra.");
    }
    isiTabel(tblDataCalonMitra, cModel.ambilmitratidakterverifikasi(txtCariCalonMitra.getText()), 0);
  }

  // ------------------------- TRANSAKSI -------------------------

  private void initsTransaksiPulsa()
  {
    mulaiHalaman(menuTransaksiPulsa, "Transaksi Pulsa");
    txtCariTransaksiPulsa.setText("");
    isiTabel(tblDataTransaksiPulsa, cModel.ambilsemuatransaksipulsa(""), 0);
    kontenutama.add(labelTransaksiPulsa);
    kontenutama.add(labelCariTransaksiPulsa);
    kontenutama.add(txtCariTransaksiPulsa);
    kontenutama.add(spDataTransaksiPulsa);
    selesaiHalaman();
  }

  private void initsTransaksiPaket()
  {
    mulaiHalaman(menuTransaksiPaket, "Transaksi Paket");
    txtCariTransaksiPaket.setText("");
    isiTabel(tblDataTransaksiPaket, cModel.ambilsemuatransaksipaket(""), 0);
    kontenutama.add(labelTransaksiPaket);
    kontenutama.add(labelCariTransaksiPaket);
    kontenutama.add(txtCariTransaksiPaket);
    kontenutama.add(spDataTransaksiPaket);
    selesaiHalaman();
  }

  private void initsLogout()
  {
    if (konfirmasi("Yakin ingin logout?")) {
      // cController menutup (dispose) jendela dashboard ini lalu membuka halaman login
      cController.tampilanmasukadmin();
    }
  }
}
