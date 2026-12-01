-- =====================================================================
-- DATA CONTOH (DUMMY) untuk database dbbarang - Projek Penjualan Pulsa
-- Jalankan SETELAH perbaikan_dbbarang.sql, cukup SEKALI.
-- Semua nama, nomor HP, dan email di bawah ini fiktif.
--
-- Password semua pelanggan contoh : pelanggan123
-- Password semua mitra contoh     : mitra123
-- Saldo mitra, pulsa, dan kuota pelanggan sudah dihitung agar cocok
-- dengan riwayat transaksinya.
-- =====================================================================
START TRANSACTION;

-- ---------- PELANGGAN (trigger otomatis membuat baris pulsa & kuota = 0) ----------
INSERT INTO tblcustomer (idCustomer,namaCustomer,nomorHpCustomer,passwordCustomer,emailCustomer,statusAktif) VALUES (101,'Andi Pratama','087888483622','pelanggan123','andi.pratama@mail.com','1');
INSERT INTO tblcustomer (idCustomer,namaCustomer,nomorHpCustomer,passwordCustomer,emailCustomer,statusAktif) VALUES (102,'Budi Santoso','081333888273','pelanggan123','budi.santoso@mail.com','1');
INSERT INTO tblcustomer (idCustomer,namaCustomer,nomorHpCustomer,passwordCustomer,emailCustomer,statusAktif) VALUES (103,'Citra Lestari','081261272208','pelanggan123','citra.lestari@mail.com','1');
INSERT INTO tblcustomer (idCustomer,namaCustomer,nomorHpCustomer,passwordCustomer,emailCustomer,statusAktif) VALUES (104,'Dewi Anggraini','085751344094','pelanggan123',NULL,'1');
INSERT INTO tblcustomer (idCustomer,namaCustomer,nomorHpCustomer,passwordCustomer,emailCustomer,statusAktif) VALUES (105,'Eko Saputra','082162369405','pelanggan123','eko.saputra@mail.com','1');
INSERT INTO tblcustomer (idCustomer,namaCustomer,nomorHpCustomer,passwordCustomer,emailCustomer,statusAktif) VALUES (106,'Fajar Nugroho','081394971132','pelanggan123','fajar.nugroho@mail.com','1');
INSERT INTO tblcustomer (idCustomer,namaCustomer,nomorHpCustomer,passwordCustomer,emailCustomer,statusAktif) VALUES (107,'Gita Permata','087885610566','pelanggan123','gita.permata@mail.com','1');
INSERT INTO tblcustomer (idCustomer,namaCustomer,nomorHpCustomer,passwordCustomer,emailCustomer,statusAktif) VALUES (108,'Hendra Wijaya','087896769425','pelanggan123',NULL,'1');
INSERT INTO tblcustomer (idCustomer,namaCustomer,nomorHpCustomer,passwordCustomer,emailCustomer,statusAktif) VALUES (109,'Indah Sari','085293923224','pelanggan123','indah.sari@mail.com','1');
INSERT INTO tblcustomer (idCustomer,namaCustomer,nomorHpCustomer,passwordCustomer,emailCustomer,statusAktif) VALUES (110,'Joko Susilo','0895886960784','pelanggan123','joko.susilo@mail.com','1');
INSERT INTO tblcustomer (idCustomer,namaCustomer,nomorHpCustomer,passwordCustomer,emailCustomer,statusAktif) VALUES (111,'Kartika Putri','0812100055197','pelanggan123','kartika.putri@mail.com','1');
INSERT INTO tblcustomer (idCustomer,namaCustomer,nomorHpCustomer,passwordCustomer,emailCustomer,statusAktif) VALUES (112,'Lukman Hakim','083879172319','pelanggan123',NULL,'1');
INSERT INTO tblcustomer (idCustomer,namaCustomer,nomorHpCustomer,passwordCustomer,emailCustomer,statusAktif) VALUES (113,'Maya Rahmawati','085250686049','pelanggan123','maya.rahmawati@mail.com','1');
INSERT INTO tblcustomer (idCustomer,namaCustomer,nomorHpCustomer,passwordCustomer,emailCustomer,statusAktif) VALUES (114,'Nanda Firmansyah','0812566137510','pelanggan123','nanda.firmansyah@mail.com','1');
INSERT INTO tblcustomer (idCustomer,namaCustomer,nomorHpCustomer,passwordCustomer,emailCustomer,statusAktif) VALUES (115,'Oki Setiawan','081323912345','pelanggan123','oki.setiawan@mail.com','1');
INSERT INTO tblcustomer (idCustomer,namaCustomer,nomorHpCustomer,passwordCustomer,emailCustomer,statusAktif) VALUES (116,'Putri Ayu','085296019916','pelanggan123',NULL,'1');
INSERT INTO tblcustomer (idCustomer,namaCustomer,nomorHpCustomer,passwordCustomer,emailCustomer,statusAktif) VALUES (117,'Rizki Ramadhan','0812492121168','pelanggan123','rizki.ramadhan@mail.com','1');
INSERT INTO tblcustomer (idCustomer,namaCustomer,nomorHpCustomer,passwordCustomer,emailCustomer,statusAktif) VALUES (118,'Sinta Maharani','0838576447320','pelanggan123','sinta.maharani@mail.com','0');
INSERT INTO tblcustomer (idCustomer,namaCustomer,nomorHpCustomer,passwordCustomer,emailCustomer,statusAktif) VALUES (119,'Taufik Hidayat','083839413026','pelanggan123','taufik.hidayat@mail.com','1');
INSERT INTO tblcustomer (idCustomer,namaCustomer,nomorHpCustomer,passwordCustomer,emailCustomer,statusAktif) VALUES (120,'Wulan Dari','081360589235','pelanggan123',NULL,'1');

-- ---------- MITRA (2 terakhir masih calon mitra / belum diverifikasi) ----------
INSERT INTO tblmitra (idMitra,namaMitra,emailMitra,passwordMitra,statusVerifikasi,statusAktif) VALUES (201,'Yudi Cell','yudicell@mail.com','mitra123','1','1');
INSERT INTO tblmitra (idMitra,namaMitra,emailMitra,passwordMitra,statusVerifikasi,statusAktif) VALUES (202,'Berkah Pulsa','berkahpulsa@mail.com','mitra123','1','1');
INSERT INTO tblmitra (idMitra,namaMitra,emailMitra,passwordMitra,statusVerifikasi,statusAktif) VALUES (203,'Sinar Jaya Cell','sinarjaya@mail.com','mitra123','1','1');
INSERT INTO tblmitra (idMitra,namaMitra,emailMitra,passwordMitra,statusVerifikasi,statusAktif) VALUES (204,'Mekar Reload','mekarreload@mail.com','mitra123','1','1');
INSERT INTO tblmitra (idMitra,namaMitra,emailMitra,passwordMitra,statusVerifikasi,statusAktif) VALUES (205,'Cahaya Phone','cahayaphone@mail.com','mitra123','1','1');
INSERT INTO tblmitra (idMitra,namaMitra,emailMitra,passwordMitra,statusVerifikasi,statusAktif) VALUES (206,'Maju Konter','majukonter@mail.com','mitra123','1','1');
INSERT INTO tblmitra (idMitra,namaMitra,emailMitra,passwordMitra,statusVerifikasi,statusAktif) VALUES (207,'Rejeki Cell','rejekicell@mail.com','mitra123','0','1');
INSERT INTO tblmitra (idMitra,namaMitra,emailMitra,passwordMitra,statusVerifikasi,statusAktif) VALUES (208,'Sumber Pulsa','sumberpulsa@mail.com','mitra123','0','1');

-- ---------- PAKET KUOTA (2 terakhir tidak aktif) ----------
INSERT INTO tblpaket (idPaket,namaPaket,deskripsiPaket,kuota,hargaPaket,statusAktif) VALUES (301,'Hemat 3GB','Kuota 3 GB berlaku 7 hari. Cocok untuk chatting dan media sosial ringan.',3,15000,'1');
INSERT INTO tblpaket (idPaket,namaPaket,deskripsiPaket,kuota,hargaPaket,statusAktif) VALUES (302,'Harian 1GB','Kuota 1 GB berlaku 1 hari untuk kebutuhan mendadak.',1,5000,'1');
INSERT INTO tblpaket (idPaket,namaPaket,deskripsiPaket,kuota,hargaPaket,statusAktif) VALUES (303,'Mingguan 7GB','Kuota 7 GB berlaku 7 hari, bisa dipakai 24 jam.',7,30000,'1');
INSERT INTO tblpaket (idPaket,namaPaket,deskripsiPaket,kuota,hargaPaket,statusAktif) VALUES (304,'Bulanan 15GB','Kuota 15 GB berlaku 30 hari untuk pemakaian sehari-hari.',15,65000,'1');
INSERT INTO tblpaket (idPaket,namaPaket,deskripsiPaket,kuota,hargaPaket,statusAktif) VALUES (305,'Bulanan 30GB','Kuota 30 GB berlaku 30 hari, cocok untuk streaming dan kuliah online.',30,100000,'1');
INSERT INTO tblpaket (idPaket,namaPaket,deskripsiPaket,kuota,hargaPaket,statusAktif) VALUES (306,'Pelajar 10GB','Kuota 10 GB berlaku 30 hari khusus aplikasi belajar dan video conference.',10,35000,'1');
INSERT INTO tblpaket (idPaket,namaPaket,deskripsiPaket,kuota,hargaPaket,statusAktif) VALUES (307,'Gamer 20GB','Kuota 20 GB berlaku 30 hari dengan prioritas jaringan untuk game online.',20,85000,'1');
INSERT INTO tblpaket (idPaket,namaPaket,deskripsiPaket,kuota,hargaPaket,statusAktif) VALUES (308,'Malam 25GB','Kuota 25 GB berlaku 30 hari, hanya untuk pukul 00.00 - 06.00.',25,40000,'1');
INSERT INTO tblpaket (idPaket,namaPaket,deskripsiPaket,kuota,hargaPaket,statusAktif) VALUES (309,'Lebaran 50GB','Paket promo musim lebaran, kuota 50 GB berlaku 30 hari.',50,120000,'0');
INSERT INTO tblpaket (idPaket,namaPaket,deskripsiPaket,kuota,hargaPaket,statusAktif) VALUES (310,'Lama 2GB','Paket lama yang sudah tidak dijual.',2,12000,'0');

-- ---------- TRANSAKSI PULSA (selesai = sudah diisi mitra, diproses = menunggu mitra) ----------
INSERT INTO tbltransaksipulsa (idTransaksiPulsa,idCustomer,jumlahPulsa,idMitra,waktuTransaksi,statusTransaksi,statusAktif) VALUES (501,119,10000,205,'2026-11-18 15:12:43','selesai','1');
INSERT INTO tbltransaksipulsa (idTransaksiPulsa,idCustomer,jumlahPulsa,idMitra,waktuTransaksi,statusTransaksi,statusAktif) VALUES (502,102,5000,204,'2026-11-08 16:31:23','selesai','1');
INSERT INTO tbltransaksipulsa (idTransaksiPulsa,idCustomer,jumlahPulsa,idMitra,waktuTransaksi,statusTransaksi,statusAktif) VALUES (503,104,5000,202,'2026-11-06 08:03:49','selesai','1');
INSERT INTO tbltransaksipulsa (idTransaksiPulsa,idCustomer,jumlahPulsa,idMitra,waktuTransaksi,statusTransaksi,statusAktif) VALUES (504,105,10000,204,'2026-11-07 07:28:31','selesai','1');
INSERT INTO tbltransaksipulsa (idTransaksiPulsa,idCustomer,jumlahPulsa,idMitra,waktuTransaksi,statusTransaksi,statusAktif) VALUES (505,106,5000,201,'2026-11-16 11:04:41','selesai','1');
INSERT INTO tbltransaksipulsa (idTransaksiPulsa,idCustomer,jumlahPulsa,idMitra,waktuTransaksi,statusTransaksi,statusAktif) VALUES (506,119,10000,204,'2026-11-10 21:58:22','selesai','1');
INSERT INTO tbltransaksipulsa (idTransaksiPulsa,idCustomer,jumlahPulsa,idMitra,waktuTransaksi,statusTransaksi,statusAktif) VALUES (507,103,100000,205,'2026-11-10 09:56:15','selesai','1');
INSERT INTO tbltransaksipulsa (idTransaksiPulsa,idCustomer,jumlahPulsa,idMitra,waktuTransaksi,statusTransaksi,statusAktif) VALUES (508,111,50000,204,'2026-11-15 15:34:46','selesai','1');
INSERT INTO tbltransaksipulsa (idTransaksiPulsa,idCustomer,jumlahPulsa,idMitra,waktuTransaksi,statusTransaksi,statusAktif) VALUES (509,111,25000,203,'2026-11-19 20:13:55','selesai','1');
INSERT INTO tbltransaksipulsa (idTransaksiPulsa,idCustomer,jumlahPulsa,idMitra,waktuTransaksi,statusTransaksi,statusAktif) VALUES (510,106,50000,205,'2026-11-07 19:14:58','selesai','1');
INSERT INTO tbltransaksipulsa (idTransaksiPulsa,idCustomer,jumlahPulsa,idMitra,waktuTransaksi,statusTransaksi,statusAktif) VALUES (511,106,25000,204,'2026-11-19 21:04:15','selesai','1');
INSERT INTO tbltransaksipulsa (idTransaksiPulsa,idCustomer,jumlahPulsa,idMitra,waktuTransaksi,statusTransaksi,statusAktif) VALUES (512,109,100000,204,'2026-11-12 17:45:56','selesai','1');
INSERT INTO tbltransaksipulsa (idTransaksiPulsa,idCustomer,jumlahPulsa,idMitra,waktuTransaksi,statusTransaksi,statusAktif) VALUES (513,117,25000,204,'2026-11-07 21:25:07','selesai','1');
INSERT INTO tbltransaksipulsa (idTransaksiPulsa,idCustomer,jumlahPulsa,idMitra,waktuTransaksi,statusTransaksi,statusAktif) VALUES (514,110,100000,203,'2026-11-06 13:53:57','selesai','1');
INSERT INTO tbltransaksipulsa (idTransaksiPulsa,idCustomer,jumlahPulsa,idMitra,waktuTransaksi,statusTransaksi,statusAktif) VALUES (515,112,50000,202,'2026-11-10 20:44:57','selesai','1');
INSERT INTO tbltransaksipulsa (idTransaksiPulsa,idCustomer,jumlahPulsa,idMitra,waktuTransaksi,statusTransaksi,statusAktif) VALUES (516,111,10000,205,'2026-11-20 13:54:58','selesai','1');
INSERT INTO tbltransaksipulsa (idTransaksiPulsa,idCustomer,jumlahPulsa,idMitra,waktuTransaksi,statusTransaksi,statusAktif) VALUES (517,103,5000,205,'2026-11-16 07:06:46','selesai','1');
INSERT INTO tbltransaksipulsa (idTransaksiPulsa,idCustomer,jumlahPulsa,idMitra,waktuTransaksi,statusTransaksi,statusAktif) VALUES (518,111,50000,205,'2026-11-08 10:59:19','selesai','1');
INSERT INTO tbltransaksipulsa (idTransaksiPulsa,idCustomer,jumlahPulsa,idMitra,waktuTransaksi,statusTransaksi,statusAktif) VALUES (519,110,50000,202,'2026-11-10 17:49:11','selesai','1');
INSERT INTO tbltransaksipulsa (idTransaksiPulsa,idCustomer,jumlahPulsa,idMitra,waktuTransaksi,statusTransaksi,statusAktif) VALUES (520,111,25000,204,'2026-11-07 13:02:38','selesai','1');
INSERT INTO tbltransaksipulsa (idTransaksiPulsa,idCustomer,jumlahPulsa,idMitra,waktuTransaksi,statusTransaksi,statusAktif) VALUES (521,108,100000,206,'2026-11-06 14:58:21','selesai','1');
INSERT INTO tbltransaksipulsa (idTransaksiPulsa,idCustomer,jumlahPulsa,idMitra,waktuTransaksi,statusTransaksi,statusAktif) VALUES (522,119,100000,205,'2026-11-10 18:27:46','selesai','1');
INSERT INTO tbltransaksipulsa (idTransaksiPulsa,idCustomer,jumlahPulsa,idMitra,waktuTransaksi,statusTransaksi,statusAktif) VALUES (523,112,25000,202,'2026-11-14 07:29:27','selesai','1');
INSERT INTO tbltransaksipulsa (idTransaksiPulsa,idCustomer,jumlahPulsa,idMitra,waktuTransaksi,statusTransaksi,statusAktif) VALUES (524,120,10000,204,'2026-11-07 07:29:59','selesai','1');
INSERT INTO tbltransaksipulsa (idTransaksiPulsa,idCustomer,jumlahPulsa,idMitra,waktuTransaksi,statusTransaksi,statusAktif) VALUES (525,105,25000,202,'2026-11-09 07:24:18','selesai','1');
INSERT INTO tbltransaksipulsa (idTransaksiPulsa,idCustomer,jumlahPulsa,idMitra,waktuTransaksi,statusTransaksi,statusAktif) VALUES (526,114,5000,204,'2026-11-15 18:45:01','selesai','1');
INSERT INTO tbltransaksipulsa (idTransaksiPulsa,idCustomer,jumlahPulsa,idMitra,waktuTransaksi,statusTransaksi,statusAktif) VALUES (527,112,5000,202,'2026-11-08 19:25:06','selesai','1');
INSERT INTO tbltransaksipulsa (idTransaksiPulsa,idCustomer,jumlahPulsa,idMitra,waktuTransaksi,statusTransaksi,statusAktif) VALUES (528,120,5000,203,'2026-11-07 16:14:31','selesai','1');
INSERT INTO tbltransaksipulsa (idTransaksiPulsa,idCustomer,jumlahPulsa,idMitra,waktuTransaksi,statusTransaksi,statusAktif) VALUES (529,104,50000,203,'2026-11-07 07:50:31','selesai','1');
INSERT INTO tbltransaksipulsa (idTransaksiPulsa,idCustomer,jumlahPulsa,idMitra,waktuTransaksi,statusTransaksi,statusAktif) VALUES (530,117,10000,204,'2026-11-14 18:06:20','selesai','1');
INSERT INTO tbltransaksipulsa (idTransaksiPulsa,idCustomer,jumlahPulsa,idMitra,waktuTransaksi,statusTransaksi,statusAktif) VALUES (531,116,50000,205,'2026-11-13 08:09:07','selesai','1');
INSERT INTO tbltransaksipulsa (idTransaksiPulsa,idCustomer,jumlahPulsa,idMitra,waktuTransaksi,statusTransaksi,statusAktif) VALUES (532,116,10000,206,'2026-11-18 12:30:00','selesai','1');
INSERT INTO tbltransaksipulsa (idTransaksiPulsa,idCustomer,jumlahPulsa,idMitra,waktuTransaksi,statusTransaksi,statusAktif) VALUES (533,104,50000,201,'2026-11-18 18:41:12','selesai','1');
INSERT INTO tbltransaksipulsa (idTransaksiPulsa,idCustomer,jumlahPulsa,idMitra,waktuTransaksi,statusTransaksi,statusAktif) VALUES (534,120,5000,206,'2026-11-10 14:38:05','selesai','1');
INSERT INTO tbltransaksipulsa (idTransaksiPulsa,idCustomer,jumlahPulsa,idMitra,waktuTransaksi,statusTransaksi,statusAktif) VALUES (535,116,5000,202,'2026-11-09 11:17:59','selesai','1');
INSERT INTO tbltransaksipulsa (idTransaksiPulsa,idCustomer,jumlahPulsa,idMitra,waktuTransaksi,statusTransaksi,statusAktif) VALUES (536,108,100000,205,'2026-11-11 21:08:28','selesai','1');
INSERT INTO tbltransaksipulsa (idTransaksiPulsa,idCustomer,jumlahPulsa,idMitra,waktuTransaksi,statusTransaksi,statusAktif) VALUES (537,101,5000,NULL,'2026-11-27 08:42:56','diproses','1');
INSERT INTO tbltransaksipulsa (idTransaksiPulsa,idCustomer,jumlahPulsa,idMitra,waktuTransaksi,statusTransaksi,statusAktif) VALUES (538,103,100000,NULL,'2026-11-29 14:43:33','diproses','1');
INSERT INTO tbltransaksipulsa (idTransaksiPulsa,idCustomer,jumlahPulsa,idMitra,waktuTransaksi,statusTransaksi,statusAktif) VALUES (539,107,5000,NULL,'2026-11-28 08:58:18','diproses','1');
INSERT INTO tbltransaksipulsa (idTransaksiPulsa,idCustomer,jumlahPulsa,idMitra,waktuTransaksi,statusTransaksi,statusAktif) VALUES (540,111,50000,NULL,'2026-11-28 20:00:58','diproses','1');
INSERT INTO tbltransaksipulsa (idTransaksiPulsa,idCustomer,jumlahPulsa,idMitra,waktuTransaksi,statusTransaksi,statusAktif) VALUES (541,104,10000,NULL,'2026-11-27 07:37:15','diproses','1');
INSERT INTO tbltransaksipulsa (idTransaksiPulsa,idCustomer,jumlahPulsa,idMitra,waktuTransaksi,statusTransaksi,statusAktif) VALUES (542,114,50000,NULL,'2026-11-28 07:30:59','diproses','1');
INSERT INTO tbltransaksipulsa (idTransaksiPulsa,idCustomer,jumlahPulsa,idMitra,waktuTransaksi,statusTransaksi,statusAktif) VALUES (543,107,5000,NULL,'2026-11-27 19:27:37','diproses','1');
INSERT INTO tbltransaksipulsa (idTransaksiPulsa,idCustomer,jumlahPulsa,idMitra,waktuTransaksi,statusTransaksi,statusAktif) VALUES (544,105,10000,NULL,'2026-11-30 15:48:40','diproses','1');
INSERT INTO tbltransaksipulsa (idTransaksiPulsa,idCustomer,jumlahPulsa,idMitra,waktuTransaksi,statusTransaksi,statusAktif) VALUES (545,112,100000,NULL,'2026-11-28 13:23:24','diproses','1');

-- ---------- TRANSAKSI PAKET (dibayar memakai pulsa pelanggan) ----------
INSERT INTO tbltransaksipaket (idTransaksiPaket,idCustomer,idPaket,waktuTransaksi,statusTransaksi,statusAktif) VALUES (601,104,302,'2026-11-25 16:59:47','selesai','1');
INSERT INTO tbltransaksipaket (idTransaksiPaket,idCustomer,idPaket,waktuTransaksi,statusTransaksi,statusAktif) VALUES (602,103,308,'2026-11-25 19:37:21','selesai','1');
INSERT INTO tbltransaksipaket (idTransaksiPaket,idCustomer,idPaket,waktuTransaksi,statusTransaksi,statusAktif) VALUES (603,119,302,'2026-11-23 11:48:42','selesai','1');
INSERT INTO tbltransaksipaket (idTransaksiPaket,idCustomer,idPaket,waktuTransaksi,statusTransaksi,statusAktif) VALUES (604,108,307,'2026-11-23 21:22:00','selesai','1');
INSERT INTO tbltransaksipaket (idTransaksiPaket,idCustomer,idPaket,waktuTransaksi,statusTransaksi,statusAktif) VALUES (605,119,307,'2026-11-26 20:11:33','selesai','1');
INSERT INTO tbltransaksipaket (idTransaksiPaket,idCustomer,idPaket,waktuTransaksi,statusTransaksi,statusAktif) VALUES (606,109,304,'2026-11-23 20:42:47','selesai','1');
INSERT INTO tbltransaksipaket (idTransaksiPaket,idCustomer,idPaket,waktuTransaksi,statusTransaksi,statusAktif) VALUES (607,110,305,'2026-11-24 17:42:58','selesai','1');
INSERT INTO tbltransaksipaket (idTransaksiPaket,idCustomer,idPaket,waktuTransaksi,statusTransaksi,statusAktif) VALUES (608,112,301,'2026-11-26 14:21:29','selesai','1');
INSERT INTO tbltransaksipaket (idTransaksiPaket,idCustomer,idPaket,waktuTransaksi,statusTransaksi,statusAktif) VALUES (609,103,306,'2026-11-22 13:24:36','selesai','1');
INSERT INTO tbltransaksipaket (idTransaksiPaket,idCustomer,idPaket,waktuTransaksi,statusTransaksi,statusAktif) VALUES (610,106,306,'2026-11-23 21:33:59','selesai','1');
INSERT INTO tbltransaksipaket (idTransaksiPaket,idCustomer,idPaket,waktuTransaksi,statusTransaksi,statusAktif) VALUES (611,119,302,'2026-11-26 09:51:06','selesai','1');
INSERT INTO tbltransaksipaket (idTransaksiPaket,idCustomer,idPaket,waktuTransaksi,statusTransaksi,statusAktif) VALUES (612,111,304,'2026-11-21 11:14:24','selesai','1');
INSERT INTO tbltransaksipaket (idTransaksiPaket,idCustomer,idPaket,waktuTransaksi,statusTransaksi,statusAktif) VALUES (613,106,303,'2026-11-21 18:49:05','selesai','1');
INSERT INTO tbltransaksipaket (idTransaksiPaket,idCustomer,idPaket,waktuTransaksi,statusTransaksi,statusAktif) VALUES (614,108,301,'2026-11-24 17:19:15','selesai','1');
INSERT INTO tbltransaksipaket (idTransaksiPaket,idCustomer,idPaket,waktuTransaksi,statusTransaksi,statusAktif) VALUES (615,105,301,'2026-11-25 19:29:35','selesai','1');
INSERT INTO tbltransaksipaket (idTransaksiPaket,idCustomer,idPaket,waktuTransaksi,statusTransaksi,statusAktif) VALUES (616,104,305,'2026-11-21 10:02:45','selesai','1');
INSERT INTO tbltransaksipaket (idTransaksiPaket,idCustomer,idPaket,waktuTransaksi,statusTransaksi,statusAktif) VALUES (617,110,308,'2026-11-24 10:15:39','selesai','1');
INSERT INTO tbltransaksipaket (idTransaksiPaket,idCustomer,idPaket,waktuTransaksi,statusTransaksi,statusAktif) VALUES (618,116,306,'2026-11-24 13:31:36','selesai','1');
INSERT INTO tbltransaksipaket (idTransaksiPaket,idCustomer,idPaket,waktuTransaksi,statusTransaksi,statusAktif) VALUES (619,116,303,'2026-11-25 14:29:38','selesai','1');
INSERT INTO tbltransaksipaket (idTransaksiPaket,idCustomer,idPaket,waktuTransaksi,statusTransaksi,statusAktif) VALUES (620,114,302,'2026-11-21 11:48:02','selesai','1');
INSERT INTO tbltransaksipaket (idTransaksiPaket,idCustomer,idPaket,waktuTransaksi,statusTransaksi,statusAktif) VALUES (621,108,303,'2026-11-21 13:43:34','selesai','1');
INSERT INTO tbltransaksipaket (idTransaksiPaket,idCustomer,idPaket,waktuTransaksi,statusTransaksi,statusAktif) VALUES (622,106,302,'2026-11-22 08:36:42','selesai','1');
INSERT INTO tbltransaksipaket (idTransaksiPaket,idCustomer,idPaket,waktuTransaksi,statusTransaksi,statusAktif) VALUES (623,103,303,'2026-11-25 16:53:21','selesai','1');
INSERT INTO tbltransaksipaket (idTransaksiPaket,idCustomer,idPaket,waktuTransaksi,statusTransaksi,statusAktif) VALUES (624,109,301,'2026-11-24 20:05:49','selesai','1');
INSERT INTO tbltransaksipaket (idTransaksiPaket,idCustomer,idPaket,waktuTransaksi,statusTransaksi,statusAktif) VALUES (625,108,302,'2026-11-22 07:05:50','selesai','1');

-- ---------- TRANSAKSI SALDO MITRA (selesai = disetujui admin, diproses = menunggu admin) ----------
INSERT INTO tbltransaksisaldo (idTransaksiSaldo,idMitra,jumlahSaldo,waktuTransaksi,statusTransaksi,statusAktif) VALUES (401,201,455000,'2026-11-04 16:07:06','selesai','1');
INSERT INTO tbltransaksisaldo (idTransaksiSaldo,idMitra,jumlahSaldo,waktuTransaksi,statusTransaksi,statusAktif) VALUES (402,202,157500,'2026-11-03 12:50:51','selesai','1');
INSERT INTO tbltransaksisaldo (idTransaksiSaldo,idMitra,jumlahSaldo,waktuTransaksi,statusTransaksi,statusAktif) VALUES (403,202,157500,'2026-11-04 21:56:56','selesai','1');
INSERT INTO tbltransaksisaldo (idTransaksiSaldo,idMitra,jumlahSaldo,waktuTransaksi,statusTransaksi,statusAktif) VALUES (404,203,215000,'2026-11-03 21:14:06','selesai','1');
INSERT INTO tbltransaksisaldo (idTransaksiSaldo,idMitra,jumlahSaldo,waktuTransaksi,statusTransaksi,statusAktif) VALUES (405,203,215000,'2026-11-02 14:55:19','selesai','1');
INSERT INTO tbltransaksisaldo (idTransaksiSaldo,idMitra,jumlahSaldo,waktuTransaksi,statusTransaksi,statusAktif) VALUES (406,204,262500,'2026-11-02 12:57:33','selesai','1');
INSERT INTO tbltransaksisaldo (idTransaksiSaldo,idMitra,jumlahSaldo,waktuTransaksi,statusTransaksi,statusAktif) VALUES (407,204,262500,'2026-11-02 17:08:42','selesai','1');
INSERT INTO tbltransaksisaldo (idTransaksiSaldo,idMitra,jumlahSaldo,waktuTransaksi,statusTransaksi,statusAktif) VALUES (408,205,185000,'2026-11-04 10:19:04','selesai','1');
INSERT INTO tbltransaksisaldo (idTransaksiSaldo,idMitra,jumlahSaldo,waktuTransaksi,statusTransaksi,statusAktif) VALUES (409,205,185000,'2026-11-02 12:11:51','selesai','1');
INSERT INTO tbltransaksisaldo (idTransaksiSaldo,idMitra,jumlahSaldo,waktuTransaksi,statusTransaksi,statusAktif) VALUES (410,205,185000,'2026-11-05 07:44:31','selesai','1');
INSERT INTO tbltransaksisaldo (idTransaksiSaldo,idMitra,jumlahSaldo,waktuTransaksi,statusTransaksi,statusAktif) VALUES (411,206,67500,'2026-11-05 13:32:08','selesai','1');
INSERT INTO tbltransaksisaldo (idTransaksiSaldo,idMitra,jumlahSaldo,waktuTransaksi,statusTransaksi,statusAktif) VALUES (412,206,67500,'2026-11-03 08:27:53','selesai','1');
INSERT INTO tbltransaksisaldo (idTransaksiSaldo,idMitra,jumlahSaldo,waktuTransaksi,statusTransaksi,statusAktif) VALUES (413,205,200000,'2026-11-28 18:13:59','diproses','1');
INSERT INTO tbltransaksisaldo (idTransaksiSaldo,idMitra,jumlahSaldo,waktuTransaksi,statusTransaksi,statusAktif) VALUES (414,206,300000,'2026-11-28 11:36:38','diproses','1');

-- ---------- SALDO AKHIR (hasil hitungan dari riwayat transaksi di atas) ----------
UPDATE tblpulsakuotacustomer SET pulsaCustomer = 0, kuotaCustomer = 0 WHERE idCustomer = 101;
UPDATE tblpulsakuotacustomer SET pulsaCustomer = 5000, kuotaCustomer = 0 WHERE idCustomer = 102;
UPDATE tblpulsakuotacustomer SET pulsaCustomer = 0, kuotaCustomer = 42 WHERE idCustomer = 103;
UPDATE tblpulsakuotacustomer SET pulsaCustomer = 0, kuotaCustomer = 31 WHERE idCustomer = 104;
UPDATE tblpulsakuotacustomer SET pulsaCustomer = 20000, kuotaCustomer = 3 WHERE idCustomer = 105;
UPDATE tblpulsakuotacustomer SET pulsaCustomer = 10000, kuotaCustomer = 18 WHERE idCustomer = 106;
UPDATE tblpulsakuotacustomer SET pulsaCustomer = 0, kuotaCustomer = 0 WHERE idCustomer = 107;
UPDATE tblpulsakuotacustomer SET pulsaCustomer = 65000, kuotaCustomer = 31 WHERE idCustomer = 108;
UPDATE tblpulsakuotacustomer SET pulsaCustomer = 20000, kuotaCustomer = 18 WHERE idCustomer = 109;
UPDATE tblpulsakuotacustomer SET pulsaCustomer = 10000, kuotaCustomer = 55 WHERE idCustomer = 110;
UPDATE tblpulsakuotacustomer SET pulsaCustomer = 95000, kuotaCustomer = 15 WHERE idCustomer = 111;
UPDATE tblpulsakuotacustomer SET pulsaCustomer = 65000, kuotaCustomer = 3 WHERE idCustomer = 112;
UPDATE tblpulsakuotacustomer SET pulsaCustomer = 0, kuotaCustomer = 0 WHERE idCustomer = 113;
UPDATE tblpulsakuotacustomer SET pulsaCustomer = 0, kuotaCustomer = 1 WHERE idCustomer = 114;
UPDATE tblpulsakuotacustomer SET pulsaCustomer = 0, kuotaCustomer = 0 WHERE idCustomer = 115;
UPDATE tblpulsakuotacustomer SET pulsaCustomer = 0, kuotaCustomer = 17 WHERE idCustomer = 116;
UPDATE tblpulsakuotacustomer SET pulsaCustomer = 35000, kuotaCustomer = 0 WHERE idCustomer = 117;
UPDATE tblpulsakuotacustomer SET pulsaCustomer = 0, kuotaCustomer = 0 WHERE idCustomer = 118;
UPDATE tblpulsakuotacustomer SET pulsaCustomer = 25000, kuotaCustomer = 22 WHERE idCustomer = 119;
UPDATE tblpulsakuotacustomer SET pulsaCustomer = 20000, kuotaCustomer = 0 WHERE idCustomer = 120;
UPDATE tblsaldomitra SET saldoMitra = 400000 WHERE idMitra = 201;
UPDATE tblsaldomitra SET saldoMitra = 150000 WHERE idMitra = 202;
UPDATE tblsaldomitra SET saldoMitra = 250000 WHERE idMitra = 203;
UPDATE tblsaldomitra SET saldoMitra = 250000 WHERE idMitra = 204;
UPDATE tblsaldomitra SET saldoMitra = 80000 WHERE idMitra = 205;
UPDATE tblsaldomitra SET saldoMitra = 20000 WHERE idMitra = 206;

COMMIT;
