-- =====================================================================
-- PERBAIKAN DATABASE dbbarang (Projek Penjualan Pulsa)
-- Jalankan SEKALI lewat phpMyAdmin: pilih database dbbarang -> tab Import.
-- Data lama tidak dihapus.
-- =====================================================================

-- 1) Transaksi pulsa belum punya AUTO_INCREMENT, sehingga INSERT tanpa ID gagal.
ALTER TABLE `tbltransaksipulsa`
  MODIFY `idTransaksiPulsa` int NOT NULL AUTO_INCREMENT;

-- 2) Form daftar pelanggan tidak meminta email. Email dibuat boleh kosong (NULL)
--    dan bisa diisi nanti di menu Akun. UNIQUE tetap berlaku untuk email yang diisi.
ALTER TABLE `tblcustomer`
  MODIFY `emailCustomer` varchar(255) COLLATE utf8mb4_general_ci NULL;

-- 3) Nomor HP Indonesia bisa 13 digit, char(12) terlalu pendek.
ALTER TABLE `tblcustomer`
  MODIFY `nomorHpCustomer` varchar(15) COLLATE utf8mb4_general_ci NOT NULL;

-- 4) Trigger lama menambah pulsa/saldo SETIAP kali baris transaksi di-UPDATE
--    (misalnya saat dihapus/nonaktifkan pun ikut menambah).
--    Sekarang hanya menambah saat status berubah dari 'diproses' menjadi 'selesai'.
DROP TRIGGER IF EXISTS `updatePulsaCustomer`;
DROP TRIGGER IF EXISTS `updateSaldoMitra`;

DELIMITER $$
CREATE TRIGGER `updatePulsaCustomer` AFTER UPDATE ON `tbltransaksipulsa` FOR EACH ROW
BEGIN
  IF OLD.statusTransaksi = 'diproses' AND NEW.statusTransaksi = 'selesai' THEN
    UPDATE tblpulsakuotacustomer
      SET pulsaCustomer = pulsaCustomer + NEW.jumlahPulsa
      WHERE idCustomer = NEW.idCustomer;
  END IF;
END$$

CREATE TRIGGER `updateSaldoMitra` AFTER UPDATE ON `tbltransaksisaldo` FOR EACH ROW
BEGIN
  IF OLD.statusTransaksi = 'diproses' AND NEW.statusTransaksi = 'selesai' THEN
    UPDATE tblsaldomitra
      SET saldoMitra = saldoMitra + NEW.jumlahSaldo
      WHERE idMitra = NEW.idMitra;
  END IF;
END$$
DELIMITER ;

-- 5) View semua transaksi pulsa memakai INNER JOIN ke mitra, sehingga pembelian
--    yang belum diisi mitra (idMitra masih NULL) tidak pernah terlihat.
--    Diganti LEFT JOIN supaya transaksi 'diproses' ikut tampil.
CREATE OR REPLACE VIEW `vwalltransaksipulsa` AS
SELECT t.idTransaksiPulsa, t.idCustomer, c.namaCustomer, c.nomorHpCustomer,
       t.jumlahPulsa, t.idMitra, m.namaMitra, t.waktuTransaksi, t.statusTransaksi
FROM tbltransaksipulsa t
JOIN tblcustomer c ON t.idCustomer = c.idCustomer
LEFT JOIN tblmitra m ON t.idMitra = m.idMitra
WHERE t.statusAktif = '1';

-- 6) View request pulsa pending membandingkan kolom ENUM dengan angka:
--    `tblcustomer.statusAktif = 1`. Untuk ENUM('0','1'), angka 1 berarti
--    "pilihan pertama" yaitu '0' (nonaktif)! Akibatnya request pulsa dari
--    pelanggan aktif TIDAK PERNAH muncul. Diganti menjadi teks '1'.
CREATE OR REPLACE VIEW `vwpendingtransaksipulsa` AS
SELECT t.idTransaksiPulsa, t.idCustomer, c.namaCustomer, c.nomorHpCustomer,
       t.jumlahPulsa, t.waktuTransaksi, t.statusTransaksi
FROM tbltransaksipulsa t
JOIN tblcustomer c ON t.idCustomer = c.idCustomer
WHERE t.statusAktif = '1' AND t.statusTransaksi = 'diproses' AND c.statusAktif = '1';
