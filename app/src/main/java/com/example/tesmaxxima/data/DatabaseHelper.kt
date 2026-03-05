package com.example.tesmaxxima.data

import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class DatabaseHelper(context: Context) : SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {

    companion object {
        const val DATABASE_NAME = "akademik.db"
        const val DATABASE_VERSION = 1


        const val TABLE_SISWA = "SISWA"
        const val COL_NIS = "NIS"
        const val COL_NAMA = "Nama"
        const val COL_ALAMAT = "Alamat"


        const val TABLE_MATPEL = "MATA_PELAJARAN"
        const val COL_ID_MATPEL = "ID_MATPEL"
        const val COL_NAMA_MATPEL = "Nama_Matpel"


        const val TABLE_UJIAN = "UJIAN"
        const val COL_ID_UJIAN = "ID_UJIAN"
        const val COL_NAMA_UJIAN = "NAMA_UJIAN"
        const val COL_FK_MATPEL = "ID_MATPEL"
        const val COL_TANGGAL = "TANGGAL"


        const val TABLE_PESERTA = "PESERTA"
        const val COL_ID_PESERTA = "ID_UJIAN"
        const val COL_FK_NIS = "PESERTA"
        const val COL_FK_UJIAN_ID = "UJIAN_ID"
        const val COL_NILAI = "NILAI"
        const val COL_LULUS = "LULUS"
    }

    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL("""
            CREATE TABLE $TABLE_SISWA (
                $COL_NIS VARCHAR(20) PRIMARY KEY,
                $COL_NAMA VARCHAR(50) NOT NULL,
                $COL_ALAMAT VARCHAR(100)
            )
        """)

        db.execSQL("""
            CREATE TABLE $TABLE_MATPEL (
                $COL_ID_MATPEL INTEGER PRIMARY KEY AUTOINCREMENT,
                $COL_NAMA_MATPEL VARCHAR(50) NOT NULL
            )
        """)

        db.execSQL("""
            CREATE TABLE $TABLE_UJIAN (
                $COL_ID_UJIAN INTEGER PRIMARY KEY AUTOINCREMENT,
                $COL_NAMA_UJIAN VARCHAR(50) NOT NULL,
                $COL_FK_MATPEL INTEGER,
                $COL_TANGGAL DATETIME,
                FOREIGN KEY ($COL_FK_MATPEL) REFERENCES $TABLE_MATPEL($COL_ID_MATPEL)
            )
        """)

        db.execSQL("""
            CREATE TABLE $TABLE_PESERTA (
                $COL_ID_PESERTA INTEGER PRIMARY KEY AUTOINCREMENT,
                $COL_FK_NIS VARCHAR(20),
                $COL_FK_UJIAN_ID INTEGER,
                $COL_NILAI REAL DEFAULT 0,
                $COL_LULUS INTEGER DEFAULT 0,
                FOREIGN KEY ($COL_FK_NIS) REFERENCES $TABLE_SISWA($COL_NIS),
                FOREIGN KEY ($COL_FK_UJIAN_ID) REFERENCES $TABLE_UJIAN($COL_ID_UJIAN)
            )
        """)

        insertSeedData(db)
    }

    private fun insertSeedData(db: SQLiteDatabase) {
        db.execSQL("INSERT INTO $TABLE_SISWA VALUES ('001', 'Budi Santoso', 'Jl. Merdeka No.1')")
        db.execSQL("INSERT INTO $TABLE_SISWA VALUES ('002', 'Siti Rahayu', 'Jl. Pahlawan No.5')")
        db.execSQL("INSERT INTO $TABLE_SISWA VALUES ('003', 'Ahmad Fauzi', 'Jl. Sudirman No.10')")
        db.execSQL("INSERT INTO $TABLE_SISWA VALUES ('004', 'Dewi Lestari', 'Jl. Gatot Subroto No.3')")

        db.execSQL("INSERT INTO $TABLE_MATPEL (Nama_Matpel) VALUES ('Matematika')")
        db.execSQL("INSERT INTO $TABLE_MATPEL (Nama_Matpel) VALUES ('Bahasa Indonesia')")
        db.execSQL("INSERT INTO $TABLE_MATPEL (Nama_Matpel) VALUES ('IPA')")

        db.execSQL("INSERT INTO $TABLE_UJIAN (NAMA_UJIAN, ID_MATPEL, TANGGAL) VALUES ('UTS Matematika', 1, '2024-03-15 08:00:00')")
        db.execSQL("INSERT INTO $TABLE_UJIAN (NAMA_UJIAN, ID_MATPEL, TANGGAL) VALUES ('UAS Bahasa Indonesia', 2, '2024-06-20 10:00:00')")
        db.execSQL("INSERT INTO $TABLE_UJIAN (NAMA_UJIAN, ID_MATPEL, TANGGAL) VALUES ('UTS IPA', 3, '2024-03-17 09:00:00')")

        db.execSQL("INSERT INTO $TABLE_PESERTA (PESERTA, UJIAN_ID, NILAI, LULUS) VALUES ('001', 1, 85.0, 1)")
        db.execSQL("INSERT INTO $TABLE_PESERTA (PESERTA, UJIAN_ID, NILAI, LULUS) VALUES ('002', 1, 45.0, 0)")
        db.execSQL("INSERT INTO $TABLE_PESERTA (PESERTA, UJIAN_ID, NILAI, LULUS) VALUES ('003', 1, 75.0, 1)")
        db.execSQL("INSERT INTO $TABLE_PESERTA (PESERTA, UJIAN_ID, NILAI, LULUS) VALUES ('001', 2, 90.0, 1)")
        db.execSQL("INSERT INTO $TABLE_PESERTA (PESERTA, UJIAN_ID, NILAI, LULUS) VALUES ('002', 2, 60.0, 1)")
        db.execSQL("INSERT INTO $TABLE_PESERTA (PESERTA, UJIAN_ID, NILAI, LULUS) VALUES ('004', 2, 35.0, 0)")
        db.execSQL("INSERT INTO $TABLE_PESERTA (PESERTA, UJIAN_ID, NILAI, LULUS) VALUES ('003', 3, 55.0, 0)")
        db.execSQL("INSERT INTO $TABLE_PESERTA (PESERTA, UJIAN_ID, NILAI, LULUS) VALUES ('004', 3, 80.0, 1)")
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS $TABLE_PESERTA")
        db.execSQL("DROP TABLE IF EXISTS $TABLE_UJIAN")
        db.execSQL("DROP TABLE IF EXISTS $TABLE_MATPEL")
        db.execSQL("DROP TABLE IF EXISTS $TABLE_SISWA")
        onCreate(db)
    }
}