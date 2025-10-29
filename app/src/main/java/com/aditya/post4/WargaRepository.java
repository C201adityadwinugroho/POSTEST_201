package com.aditya.post4;

import android.app.Application;
import java.util.List;

public class WargaRepository {

    private WargaDao wargaDao;

    public WargaRepository(Application application) {
        AppDatabase database = AppDatabase.getDatabase(application);
        wargaDao = database.wargaDao();
    }


    public long insert(Warga warga) {
        // PENTING: Ini harus dipanggil dari background thread (misal: Executor, Coroutine)
        return wargaDao.insertWarga(warga);
    }

    public List<Warga> getAllWarga() {
        // PENTING: Ini harus dipanggil dari background thread
        return wargaDao.getAllWarga();
    }

    public void deleteAll() {
        // PENTING: Ini harus dipanggil dari background thread

        // ---- UBAH BAGIAN INI ----
        // Jangan panggil deleteAllWarga() secara langsung
        // Panggil fungsi transaksi 'resetData' yang baru
        wargaDao.resetData();
    }

    public int getCount() {
        // PENTING: Ini harus dipanggil dari background thread
        return wargaDao.getWargaCount();
    }
}
