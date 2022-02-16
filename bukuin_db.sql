-- phpMyAdmin SQL Dump
-- version 5.1.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Generation Time: Feb 16, 2022 at 08:55 AM
-- Server version: 10.4.20-MariaDB
-- PHP Version: 8.0.9

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `bukuin_db`
--

-- --------------------------------------------------------

--
-- Table structure for table `buku`
--

CREATE TABLE `buku` (
  `ID` int(10) UNSIGNED NOT NULL,
  `KategoriID` varchar(3) DEFAULT NULL,
  `Judul` varchar(100) NOT NULL,
  `Penulis` varchar(255) NOT NULL,
  `Penerbit` varchar(50) NOT NULL,
  `Tahun_Terbit` varchar(4) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

--
-- Dumping data for table `buku`
--

INSERT INTO `buku` (`ID`, `KategoriID`, `Judul`, `Penulis`, `Penerbit`, `Tahun_Terbit`) VALUES
(1, '510', 'Kalkulus Edisi Kesembilan Jilid 1', 'Varberg, Purcell, Rigdon', 'Erlangga', '2010'),
(5, '100', 'Algoritma', 'Rinaldi Munir', 'Informatika', '2017'),
(6, '100', 'Python', 'Rinaldi Munir', 'Informatika', '2017'),
(8, '010', 'Ilmu Meracik Obat', 'Moh. Anief', 'Gadjah mada univ press', '2016'),
(9, '020', 'Pengelolaan Perpustakaan Sekolah', 'Drs.Ibrahim Bafadal', 'Bumi Aksara', '2010'),
(10, '030', 'Enslikopedia Sejarah Nasional dan Dunia', 'Retno Sasongkowati ', 'Indo laksa', '2015'),
(11, '050', 'Jurnal Ekonomi dan Pembangunan', 'Aisyah Ajibah Nabilah', 'Media Kita', '2016'),
(12, '100', 'Filsafat Ilmu', 'Drs H Agus Thoha M.Si.', 'Media Kita', '2015'),
(13, '110', 'Metafisika Nusantara', 'Joko Siswanto', 'Gadjha Mada Univ Press', '2016'),
(14, '110', 'Maskulinisme dalam Kontruksi Ilmu', 'Rachmat Hidayat', 'Gadjah Mada Univ Press', '2016'),
(15, '120', 'Epistomologi Islam', 'Drs H Tohar Bayoangin , M.Ag', 'Pustaka Publishing', '2016'),
(16, '120', 'Epistemologi Kiri', 'Listiyono Santoso Dkk', 'Media Kita', '2011'),
(17, '150', 'Modifikasi prilaku', 'Sujoko ', 'Gudang Buku', '2018'),
(18, '150', 'Psikologi Sastra', 'Albertine Minderop', 'Buku Obor', '2016'),
(19, '310', 'Statistik Deskriptif Untuk Ekonomi ', 'Saiful Ghozi', 'Cv Budi Usaha', '2017'),
(20, '310', 'Statistik Nonparematik Terapan', 'Mohammad Farqan Quadratullah,M.si.', 'Penerbit Andi', '2015'),
(21, '310', 'Statistika Penelitian Pendidikan ', 'Dr H Rostina Sundayana ,M.pd.', 'Alfabeta', '2017'),
(22, '320', 'Pengantar Ilmu Politik', 'Miriam Budiarjo', 'Universitas Terbuka', '2016'),
(23, '320', 'Pengantar Ilmu Politik', 'Leo Agustino', 'Cv Budi Usaha', '2013'),
(24, '340', 'Hukum Orang dan Keluarga', 'Soedharyo Soimin', 'Sinar Grafika', '2016'),
(25, '340', 'Praktik Hukum Acara Perdata', 'R Soeroso', 'Sinar Grafika', '2015'),
(26, '340', 'Yurisorudensi Hukum Acara Perdata', 'R Soeroso', 'Sinar Grafika', '2016'),
(27, '510', 'Matematika Ekonomi dan Bisnis ', 'Josep Bintang Kalangi', 'Salemba Empat', '2016'),
(28, '510', 'Matematika Bisnis', 'Supriyanto', 'Graha Ilmu', '2016'),
(29, '510', 'Matematika Ekonomi', 'Wahyu Hidayat', 'Penerbit Universitas Terbuka', '2015'),
(30, '670', 'Produk Manufaktur', 'Prof. Dr. Agustinus Purna Irawan,IPM.', 'Penerbit Andi', '2014'),
(31, '670', 'Praktikum Akuntansi Perusahaan Manufaktur', 'Dwi Harti', 'Penerbit Erlangga', '2013'),
(32, '720', 'Biaya Membangu Rumah Tinggal', 'Drs. Sukardi. M.Si.', 'deepublish', '2017'),
(33, '720', 'Desain Rumah Aplikatif', 'Artati, Dkk.', 'deepublish', '2018'),
(34, '720', 'Ilustrasi Konstruksi Bangunan', 'Francis D.K', 'Penerbit Erlangga', '2018'),
(35, '720', 'Teknik Kuantatif untuk Arsitektur dan Perancangan Kota', 'Agus B Purnomo', 'Sinar Grafika', '2018'),
(36, '900', 'Bumi Manusia', 'Pramoedya Ananta Toer', 'Penerbit Erlangga', '2011'),
(37, '900', 'Halaman Terahir', 'Yudi Heriwibowo', 'Media Kita', '2011'),
(38, '900', 'History of Madura', 'Drs H Muhammad Syamsudin. M.Si.', 'Penerbit Erlangga', '2011'),
(39, '020', 'Pengelolaan Perpustakaan Sekolah', 'Drs.Ibrahim Bafadal', 'Bumi Aksara', '2010'),
(40, '030', 'Enslikopedia Sejarah Nasional dan Dunia', 'Retno Sasongkowati ', 'Indo laksa', '2015'),
(41, '050', 'Jurnal Ekonomi dan Pembangunan', 'Aisyah Ajibah Nabilah', 'Media Kita', '2016'),
(42, '100', 'Filsafat Ilmu', 'Drs H Agus Thoha M.Si.', 'Media Kita', '2015'),
(43, '110', 'Metafisika Nusantara', 'Joko Siswanto', 'Gadjha Mada Univ Press', '2016'),
(44, '110', 'Maskulinisme dalam Kontruksi Ilmu', 'Rachmat Hidayat', 'Gadjah Mada Univ Press', '2016'),
(45, '120', 'Epistomologi Islam', 'Drs H Tohar Bayoangin , M.Ag', 'Pustaka Publishing', '2016'),
(46, '120', 'Epistemologi Kiri', 'Listiyono Santoso Dkk', 'Media Kita', '2011'),
(47, '150', 'Modifikasi prilaku', 'Sujoko ', 'Gudang Buku', '2018'),
(48, '150', 'Psikologi Sastra', 'Albertine Minderop', 'Buku Obor', '2016'),
(49, '310', 'Statistik Deskriptif Untuk Ekonomi ', 'Saiful Ghozi', 'Cv Budi Usaha', '2017'),
(50, '310', 'Statistik Nonparematik Terapan', 'Mohammad Farqan Quadratullah,M.si.', 'Penerbit Andi', '2015'),
(51, '310', 'Statistika Penelitian Pendidikan ', 'Dr H Rostina Sundayana ,M.pd.', 'Alfabeta', '2017'),
(52, '320', 'Pengantar Ilmu Politik', 'Miriam Budiarjo', 'Universitas Terbuka', '2016'),
(53, '320', 'Pengantar Ilmu Politik', 'Leo Agustino', 'Cv Budi Usaha', '2013'),
(54, '340', 'Hukum Orang dan Keluarga', 'Soedharyo Soimin', 'Sinar Grafika', '2016'),
(55, '340', 'Praktik Hukum Acara Perdata', 'R Soeroso', 'Sinar Grafika', '2015'),
(56, '340', 'Yurisorudensi Hukum Acara Perdata', 'R Soeroso', 'Sinar Grafika', '2016'),
(57, '510', 'Matematika Ekonomi dan Bisnis ', 'Josep Bintang Kalangi', 'Salemba Empat', '2016'),
(58, '510', 'Matematika Bisnis', 'Supriyanto', 'Graha Ilmu', '2016'),
(59, '510', 'Matematika Ekonomi', 'Wahyu Hidayat', 'Penerbit Universitas Terbuka', '2015'),
(60, '670', 'Produk Manufaktur', 'Prof. Dr. Agustinus Purna Irawan,IPM.', 'Penerbit Andi', '2014'),
(61, '670', 'Praktikum Akuntansi Perusahaan Manufaktur', 'Dwi Harti', 'Penerbit Erlangga', '2013'),
(62, '720', 'Biaya Membangu Rumah Tinggal', 'Drs. Sukardi. M.Si.', 'deepublish', '2017'),
(63, '720', 'Desain Rumah Aplikatif', 'Artati, Dkk.', 'deepublish', '2018'),
(64, '720', 'Ilustrasi Konstruksi Bangunan', 'Francis D.K', 'Penerbit Erlangga', '2018'),
(65, '720', 'Teknik Kuantatif untuk Arsitektur dan Perancangan Kota', 'Agus B Purnomo', 'Sinar Grafika', '2018'),
(66, '900', 'Bumi Manusia', 'Pramoedya Ananta Toer', 'Penerbit Erlangga', '2011'),
(67, '900', 'Halaman Terahir', 'Yudi Heriwibowo', 'Media Kita', '2011'),
(68, '900', 'History of Madura', 'Drs H Muhammad Syamsudin. M.Si.', 'Penerbit Erlangga', '2011');

-- --------------------------------------------------------

--
-- Table structure for table `kategori_buku`
--

CREATE TABLE `kategori_buku` (
  `ID` varchar(3) NOT NULL,
  `Nama` varchar(60) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

--
-- Dumping data for table `kategori_buku`
--

INSERT INTO `kategori_buku` (`ID`, `Nama`) VALUES
('000', 'Publikasi Umum, informasi umum dan komputer'),
('010', 'Bibiliografi'),
('020', 'Perpustakan dan Informasi'),
('030', 'Ensiklopedia dan buku yang memuat fakta-fakta'),
('050', 'Majalah dan Jurnal'),
('060', 'Asosiasi, Organisasi dan Museum'),
('070', 'Media massa, junalisme dan publikasi'),
('080', 'Kutipan'),
('090', 'Manuskrip dan buku langka'),
('100', 'Filsafat dan Psikologi'),
('110', 'Metafisika'),
('120', 'Epistimologi'),
('130', 'Parapsikologi dan Okultisme'),
('140', 'Pemikiran Filosofis'),
('150', 'Psikologi'),
('160', 'Filosofis Logis'),
('170', 'Etik'),
('180', 'Filosofi kuno, zaman pertengahan, dan filosofi ketimuran'),
('190', 'Filosofi barat modern'),
('200', 'Agama'),
('300', 'Ilmu sosial, sosiologi dan antropologi'),
('310', 'Statistik'),
('320', 'Ilmu politik'),
('330', 'Ekonomi'),
('340', 'Hukum'),
('350', 'Administrasi publik dan ilmu kemiliteran'),
('360', 'Masalah dan layanan sosial'),
('370', 'Pendidikan'),
('380', 'Perdagangan, komunikasi dan transportasi'),
('390', 'Norma, etika dan tradisi'),
('400', 'Bahasa'),
('500', 'Sains'),
('510', 'Matematika'),
('520', 'Astronomi'),
('530', 'Fisika'),
('540', 'Kimia'),
('550', 'Ilmu kebumian dan geologi'),
('560', 'Fosil dan kehidupan prasejarah'),
('570', 'Biologi'),
('580', 'Tanaman'),
('590', 'Zoologi'),
('600', 'Teknologi'),
('610', 'Kesehatan dan Obat-Obatan'),
('620', 'Teknik'),
('630', 'Pertanian'),
('640', 'Managemen Rumah Tangga dan Keluarga'),
('650', 'Manajemen dan Hubungan dengan Publik'),
('660', 'Teknik Kimia'),
('670', 'Manufaktur'),
('680', 'Manufaktur untuk Keperluan Khusus'),
('690', 'Konstruksi'),
('700', 'Kesenian dan rekreasi'),
('710', 'Perencanan dan Arsitektur Lanskap'),
('720', 'Arsitektur'),
('730', 'Patung, Keramik dan Seni Metal'),
('740', 'Seni Grafis dan Dekoratif'),
('750', 'Lukisan'),
('760', 'Percetakan'),
('770', 'Fotografi, Film, Video'),
('780', 'Musik'),
('790', 'Olahraga, Permainan dan Hiburan'),
('800', 'Literatur, Sastra, Retorika dan Kritik'),
('900', 'Sejarah'),
('910', 'Geografi dan Perjalanan'),
('920', 'Biografi dan Asal-Usul'),
('930', 'Sejarah Dunia Lama'),
('940', 'Asal-Usul Eropa'),
('950', 'Asal-Usul Asia'),
('960', 'Asal-Usul Afrika'),
('970', 'Asal-Usul Amerika Utara'),
('980', 'Asal-Usul Amerika Selatan'),
('990', 'Asal-Usul Wilayah Lain');

-- --------------------------------------------------------

--
-- Table structure for table `peminjaman`
--

CREATE TABLE `peminjaman` (
  `ID` int(11) NOT NULL,
  `UID` int(4) UNSIGNED ZEROFILL DEFAULT NULL,
  `BukuID` int(10) UNSIGNED DEFAULT NULL,
  `Tanggal_Peminjaman` datetime NOT NULL DEFAULT current_timestamp(),
  `Tanggal_Berakhir` datetime NOT NULL,
  `Status` varchar(20) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- --------------------------------------------------------

--
-- Table structure for table `role`
--

CREATE TABLE `role` (
  `ID` tinyint(3) UNSIGNED NOT NULL,
  `Nama` varchar(25) NOT NULL,
  `Keterangan` varchar(100) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

--
-- Dumping data for table `role`
--

INSERT INTO `role` (`ID`, `Nama`, `Keterangan`) VALUES
(1, 'Owner', 'Menambah Admin dan Melakukan Pekerjaan Admin'),
(2, 'Admin', 'Mengelola Buku, Mengelola Customer dan Melihat Semua Transaksi'),
(3, 'Customer', 'Melakukan Transaksi Peminjaman');

-- --------------------------------------------------------

--
-- Table structure for table `user`
--

CREATE TABLE `user` (
  `UID` int(4) UNSIGNED ZEROFILL NOT NULL,
  `RoleID` tinyint(3) UNSIGNED DEFAULT NULL,
  `Nama` varchar(64) NOT NULL,
  `Email` varchar(320) NOT NULL,
  `Username` varchar(36) NOT NULL,
  `Password` varchar(127) NOT NULL,
  `Tanggal_Dibuat` date NOT NULL DEFAULT current_timestamp()
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

--
-- Dumping data for table `user`
--

INSERT INTO `user` (`UID`, `RoleID`, `Nama`, `Email`, `Username`, `Password`, `Tanggal_Dibuat`) VALUES
(0001, 1, 'Bukuin', 'bukuin@bukuin.com', 'bukuin', 'bukuinaja', '2022-01-26'),
(0002, 2, 'Admin Bukuin', 'admin@bukuin.com', 'bukuin_admin', 'admin123', '2022-02-16');

--
-- Indexes for dumped tables
--

--
-- Indexes for table `buku`
--
ALTER TABLE `buku`
  ADD PRIMARY KEY (`ID`),
  ADD KEY `KategoriID` (`KategoriID`);

--
-- Indexes for table `kategori_buku`
--
ALTER TABLE `kategori_buku`
  ADD PRIMARY KEY (`ID`);

--
-- Indexes for table `peminjaman`
--
ALTER TABLE `peminjaman`
  ADD PRIMARY KEY (`ID`),
  ADD KEY `UID` (`UID`) USING BTREE,
  ADD KEY `BukuID` (`BukuID`) USING BTREE;

--
-- Indexes for table `role`
--
ALTER TABLE `role`
  ADD PRIMARY KEY (`ID`);

--
-- Indexes for table `user`
--
ALTER TABLE `user`
  ADD PRIMARY KEY (`UID`),
  ADD UNIQUE KEY `Email` (`Email`),
  ADD UNIQUE KEY `Username` (`Username`),
  ADD KEY `RoleID` (`RoleID`);

--
-- AUTO_INCREMENT for dumped tables
--

--
-- AUTO_INCREMENT for table `buku`
--
ALTER TABLE `buku`
  MODIFY `ID` int(10) UNSIGNED NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=69;

--
-- AUTO_INCREMENT for table `peminjaman`
--
ALTER TABLE `peminjaman`
  MODIFY `ID` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=13;

--
-- AUTO_INCREMENT for table `role`
--
ALTER TABLE `role`
  MODIFY `ID` tinyint(3) UNSIGNED NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=5;

--
-- AUTO_INCREMENT for table `user`
--
ALTER TABLE `user`
  MODIFY `UID` int(4) UNSIGNED ZEROFILL NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=20;

--
-- Constraints for dumped tables
--

--
-- Constraints for table `buku`
--
ALTER TABLE `buku`
  ADD CONSTRAINT `buku_ibfk_1` FOREIGN KEY (`KategoriID`) REFERENCES `kategori_buku` (`ID`);

--
-- Constraints for table `peminjaman`
--
ALTER TABLE `peminjaman`
  ADD CONSTRAINT `peminjaman_ibfk_1` FOREIGN KEY (`UID`) REFERENCES `user` (`UID`),
  ADD CONSTRAINT `peminjaman_ibfk_2` FOREIGN KEY (`BukuID`) REFERENCES `buku` (`ID`) ON DELETE CASCADE ON UPDATE CASCADE;

--
-- Constraints for table `user`
--
ALTER TABLE `user`
  ADD CONSTRAINT `user_ibfk_1` FOREIGN KEY (`RoleID`) REFERENCES `role` (`ID`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
