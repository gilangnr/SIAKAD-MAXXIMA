package com.example.tesmaxxima.data

import android.content.ContentValues
import android.content.Context

class AkademikRepository(context: Context) {

    private val dbHelper = DatabaseHelper(context)


    fun getAllSiswa(): List<Siswa> {
        val list = mutableListOf<Siswa>()
        val db = dbHelper.readableDatabase
        val cursor = db.rawQuery("SELECT * FROM ${DatabaseHelper.TABLE_SISWA}", null)
        while (cursor.moveToNext()) {
            list.add(Siswa(
                nis = cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COL_NIS)),
                nama = cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COL_NAMA)),
                alamat = cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COL_ALAMAT))
            ))
        }
        cursor.close()
        return list
    }

    fun insertSiswa(siswa: Siswa): Boolean {
        val db = dbHelper.writableDatabase
        val values = ContentValues().apply {
            put(DatabaseHelper.COL_NIS, siswa.nis)
            put(DatabaseHelper.COL_NAMA, siswa.nama)
            put(DatabaseHelper.COL_ALAMAT, siswa.alamat)
        }
        return db.insert(DatabaseHelper.TABLE_SISWA, null, values) != -1L
    }

    fun updateSiswa(siswa: Siswa): Boolean {
        val db = dbHelper.writableDatabase
        val values = ContentValues().apply {
            put(DatabaseHelper.COL_NAMA, siswa.nama)
            put(DatabaseHelper.COL_ALAMAT, siswa.alamat)
        }
        return db.update(DatabaseHelper.TABLE_SISWA, values, "${DatabaseHelper.COL_NIS}=?", arrayOf(siswa.nis)) > 0
    }

    fun deleteSiswa(nis: String): Boolean {
        val db = dbHelper.writableDatabase
        db.delete(DatabaseHelper.TABLE_PESERTA, "${DatabaseHelper.COL_FK_NIS}=?", arrayOf(nis))
        return db.delete(DatabaseHelper.TABLE_SISWA, "${DatabaseHelper.COL_NIS}=?", arrayOf(nis)) > 0
    }


    fun getAllMatpel(): List<MataPelajaran> {
        val list = mutableListOf<MataPelajaran>()
        val db = dbHelper.readableDatabase
        val cursor = db.rawQuery("SELECT * FROM ${DatabaseHelper.TABLE_MATPEL}", null)
        while (cursor.moveToNext()) {
            list.add(MataPelajaran(
                idMatpel = cursor.getInt(cursor.getColumnIndexOrThrow(DatabaseHelper.COL_ID_MATPEL)),
                namaMatpel = cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COL_NAMA_MATPEL))
            ))
        }
        cursor.close()
        return list
    }

    fun insertMatpel(matpel: MataPelajaran): Boolean {
        val db = dbHelper.writableDatabase
        val values = ContentValues().apply {
            put(DatabaseHelper.COL_NAMA_MATPEL, matpel.namaMatpel)
        }
        return db.insert(DatabaseHelper.TABLE_MATPEL, null, values) != -1L
    }

    fun updateMatpel(matpel: MataPelajaran): Boolean {
        val db = dbHelper.writableDatabase
        val values = ContentValues().apply {
            put(DatabaseHelper.COL_NAMA_MATPEL, matpel.namaMatpel)
        }
        return db.update(DatabaseHelper.TABLE_MATPEL, values, "${DatabaseHelper.COL_ID_MATPEL}=?", arrayOf(matpel.idMatpel.toString())) > 0
    }

    fun deleteMatpel(id: Int): Boolean {
        val db = dbHelper.writableDatabase
        return db.delete(DatabaseHelper.TABLE_MATPEL, "${DatabaseHelper.COL_ID_MATPEL}=?", arrayOf(id.toString())) > 0
    }


    fun getAllUjian(): List<Ujian> {
        val list = mutableListOf<Ujian>()
        val db = dbHelper.readableDatabase
        val cursor = db.rawQuery("SELECT * FROM ${DatabaseHelper.TABLE_UJIAN}", null)
        while (cursor.moveToNext()) {
            list.add(Ujian(
                idUjian = cursor.getInt(cursor.getColumnIndexOrThrow(DatabaseHelper.COL_ID_UJIAN)),
                namaUjian = cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COL_NAMA_UJIAN)),
                idMatpel = cursor.getInt(cursor.getColumnIndexOrThrow(DatabaseHelper.COL_FK_MATPEL)),
                tanggal = cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COL_TANGGAL))
            ))
        }
        cursor.close()
        return list
    }

    fun insertUjian(ujian: Ujian): Boolean {
        val db = dbHelper.writableDatabase
        val values = ContentValues().apply {
            put(DatabaseHelper.COL_NAMA_UJIAN, ujian.namaUjian)
            put(DatabaseHelper.COL_FK_MATPEL, ujian.idMatpel)
            put(DatabaseHelper.COL_TANGGAL, ujian.tanggal)
        }
        return db.insert(DatabaseHelper.TABLE_UJIAN, null, values) != -1L
    }

    fun updateUjian(ujian: Ujian): Boolean {
        val db = dbHelper.writableDatabase
        val values = ContentValues().apply {
            put(DatabaseHelper.COL_NAMA_UJIAN, ujian.namaUjian)
            put(DatabaseHelper.COL_FK_MATPEL, ujian.idMatpel)
            put(DatabaseHelper.COL_TANGGAL, ujian.tanggal)
        }
        return db.update(DatabaseHelper.TABLE_UJIAN, values, "${DatabaseHelper.COL_ID_UJIAN}=?", arrayOf(ujian.idUjian.toString())) > 0
    }

    fun deleteUjian(id: Int): Boolean {
        val db = dbHelper.writableDatabase
        db.delete(DatabaseHelper.TABLE_PESERTA, "${DatabaseHelper.COL_FK_UJIAN_ID}=?", arrayOf(id.toString()))
        return db.delete(DatabaseHelper.TABLE_UJIAN, "${DatabaseHelper.COL_ID_UJIAN}=?", arrayOf(id.toString())) > 0
    }


    fun getAllPeserta(): List<Peserta> {
        val list = mutableListOf<Peserta>()
        val db = dbHelper.readableDatabase
        val cursor = db.rawQuery("SELECT * FROM ${DatabaseHelper.TABLE_PESERTA}", null)
        while (cursor.moveToNext()) {
            list.add(Peserta(
                idPeserta = cursor.getInt(cursor.getColumnIndexOrThrow(DatabaseHelper.COL_ID_PESERTA)),
                nis = cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COL_FK_NIS)),
                ujianId = cursor.getInt(cursor.getColumnIndexOrThrow(DatabaseHelper.COL_FK_UJIAN_ID)),
                nilai = cursor.getDouble(cursor.getColumnIndexOrThrow(DatabaseHelper.COL_NILAI)),
                lulus = cursor.getInt(cursor.getColumnIndexOrThrow(DatabaseHelper.COL_LULUS)) == 1
            ))
        }
        cursor.close()
        return list
    }

    fun insertPeserta(peserta: Peserta): Boolean {
        val db = dbHelper.writableDatabase
        val values = ContentValues().apply {
            put(DatabaseHelper.COL_FK_NIS, peserta.nis)
            put(DatabaseHelper.COL_FK_UJIAN_ID, peserta.ujianId)
            put(DatabaseHelper.COL_NILAI, peserta.nilai)
            put(DatabaseHelper.COL_LULUS, if (peserta.lulus) 1 else 0)
        }
        return db.insert(DatabaseHelper.TABLE_PESERTA, null, values) != -1L
    }

    fun updatePeserta(peserta: Peserta): Boolean {
        val db = dbHelper.writableDatabase
        val values = ContentValues().apply {
            put(DatabaseHelper.COL_NILAI, peserta.nilai)
            put(DatabaseHelper.COL_LULUS, if (peserta.lulus) 1 else 0)
        }
        return db.update(DatabaseHelper.TABLE_PESERTA, values, "${DatabaseHelper.COL_ID_PESERTA}=?", arrayOf(peserta.idPeserta.toString())) > 0
    }

    fun deletePeserta(id: Int): Boolean {
        val db = dbHelper.writableDatabase
        return db.delete(DatabaseHelper.TABLE_PESERTA, "${DatabaseHelper.COL_ID_PESERTA}=?", arrayOf(id.toString())) > 0
    }



    fun getUjianByTanggal(tanggal: String): List<Ujian> {
        val list = mutableListOf<Ujian>()
        val db = dbHelper.readableDatabase
        val cursor = db.rawQuery("SELECT * FROM ${DatabaseHelper.TABLE_UJIAN} WHERE TANGGAL LIKE ?", arrayOf("$tanggal%"))
        while (cursor.moveToNext()) {
            list.add(Ujian(
                idUjian = cursor.getInt(cursor.getColumnIndexOrThrow(DatabaseHelper.COL_ID_UJIAN)),
                namaUjian = cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COL_NAMA_UJIAN)),
                idMatpel = cursor.getInt(cursor.getColumnIndexOrThrow(DatabaseHelper.COL_FK_MATPEL)),
                tanggal = cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COL_TANGGAL))
            ))
        }
        cursor.close()
        return list
    }

    fun getUjianDetail(): List<UjianDetail> {
        val list = mutableListOf<UjianDetail>()
        val db = dbHelper.readableDatabase
        val sql = """
            SELECT U.NAMA_UJIAN, M.Nama_Matpel, U.TANGGAL, COUNT(P.ID_UJIAN) as JUMLAH_PESERTA
            FROM UJIAN U
            LEFT JOIN MATA_PELAJARAN M ON U.ID_MATPEL = M.ID_MATPEL
            LEFT JOIN PESERTA P ON U.ID_UJIAN = P.UJIAN_ID
            GROUP BY U.ID_UJIAN
        """
        val cursor = db.rawQuery(sql, null)
        while (cursor.moveToNext()) {
            list.add(UjianDetail(
                namaUjian = cursor.getString(0),
                namaMatpel = cursor.getString(1) ?: "-",
                tanggal = cursor.getString(2) ?: "-",
                jumlahPeserta = cursor.getInt(3)
            ))
        }
        cursor.close()
        return list
    }

    fun getSiswaLulus(): List<SiswaLulus> {
        val list = mutableListOf<SiswaLulus>()
        val db = dbHelper.readableDatabase
        val sql = """
            SELECT S.Nama, S.NIS, COUNT(P.ID_UJIAN) as JUMLAH_LULUS
            FROM SISWA S
            JOIN PESERTA P ON S.NIS = P.PESERTA
            WHERE P.LULUS = 1
            GROUP BY S.NIS
            ORDER BY JUMLAH_LULUS DESC
        """
        val cursor = db.rawQuery(sql, null)
        while (cursor.moveToNext()) {
            list.add(SiswaLulus(
                nama = cursor.getString(0),
                nis = cursor.getString(1),
                jumlahLulus = cursor.getInt(2)
            ))
        }
        cursor.close()
        return list
    }

    fun getSiswaTidakLulus(): List<SiswaTidakLulus> {
        val list = mutableListOf<SiswaTidakLulus>()
        val db = dbHelper.readableDatabase
        val sql = """
            SELECT S.Nama, S.NIS, U.NAMA_UJIAN, M.Nama_Matpel, P.NILAI
            FROM SISWA S
            JOIN PESERTA P ON S.NIS = P.PESERTA
            JOIN UJIAN U ON P.UJIAN_ID = U.ID_UJIAN
            JOIN MATA_PELAJARAN M ON U.ID_MATPEL = M.ID_MATPEL
            WHERE P.LULUS = 0
            ORDER BY S.Nama
        """
        val cursor = db.rawQuery(sql, null)
        while (cursor.moveToNext()) {
            list.add(SiswaTidakLulus(
                nama = cursor.getString(0),
                nis = cursor.getString(1),
                namaUjian = cursor.getString(2),
                namaMatpel = cursor.getString(3),
                nilai = cursor.getDouble(4)
            ))
        }
        cursor.close()
        return list
    }
}