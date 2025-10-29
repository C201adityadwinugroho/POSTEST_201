package com.aditya.post4;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Transaction; // <-- 1. TAMBAHKAN IMPORT INI

import java.util.List;

@Dao
public interface WargaDao {

    @Insert
    long insertWarga(Warga warga);

    @Query("SELECT * FROM warga ORDER BY id ASC")
    List<Warga> getAllWarga();

    @Query("DELETE FROM warga")
    void deleteAllWarga(); // Ini tetap ada, untuk dipanggil oleh fungsi Transaction

    @Query("SELECT COUNT(*) FROM warga")
    int getWargaCount();

    // ----- TAMBAHKAN DUA FUNGSI DI BAWAH INI -----

    /**
     * Query untuk me-reset counter auto-increment.
     * Pastikan 'warga' adalah nama tabel Anda (sesuai nama class Entity).
     */
    @Query("DELETE FROM sqlite_sequence WHERE name='warga'")
    void resetAutoIncrement();

    /**
     * Fungsi Transaksi untuk menggabungkan hapus data dan reset counter.
     * Ini adalah fungsi yang akan kita panggil dari Repository.
     */
    @Transaction
    default void resetData() {
        // 1. Hapus semua data
        deleteAllWarga();
        // 2. Reset counter ID
        resetAutoIncrement();
    }
}
