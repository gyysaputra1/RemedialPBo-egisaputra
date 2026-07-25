CREATE DATABASE IF NOT EXISTS klinik_db;
USE klinik_db;

CREATE TABLE IF NOT EXISTS users (
    username VARCHAR(50) PRIMARY KEY,
    password VARCHAR(50) NOT NULL,
    role VARCHAR(20) NOT NULL
);

INSERT INTO users (username, password, role) VALUES ('admin', 'admin123', 'Admin');

CREATE TABLE IF NOT EXISTS pasien (
    id_pasien VARCHAR(10) PRIMARY KEY,
    nama VARCHAR(100) NOT NULL,
    no_telp VARCHAR(15),
    alamat TEXT
);

CREATE TABLE IF NOT EXISTS dokter (
    id_dokter VARCHAR(10) PRIMARY KEY,
    nama VARCHAR(100) NOT NULL,
    spesialis VARCHAR(50),
    tarif DOUBLE NOT NULL
);

CREATE TABLE IF NOT EXISTS obat (
    id_obat VARCHAR(10) PRIMARY KEY,
    nama_obat VARCHAR(100) NOT NULL,
    harga DOUBLE NOT NULL,
    stok INT NOT NULL
);

CREATE TABLE IF NOT EXISTS transaksi (
    id_transaksi VARCHAR(10) PRIMARY KEY,
    id_pasien VARCHAR(10),
    id_dokter VARCHAR(10),
    total_biaya DOUBLE NOT NULL,
    tanggal VARCHAR(20) NOT NULL,
    FOREIGN KEY (id_pasien) REFERENCES pasien(id_pasien) ON DELETE CASCADE,
    FOREIGN KEY (id_dokter) REFERENCES dokter(id_dokter) ON DELETE CASCADE
);