package com.example.kartabus

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity

class AkunActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_akun)

        supportActionBar?.hide()

        // Ambil data pengguna yang tersimpan
        val preferences = getSharedPreferences(
            "KartaBusPrefs",
            MODE_PRIVATE
        )

        val nama = preferences.getString(
            "REGISTERED_NAME",
            "Pengguna KartaBus"
        ) ?: "Pengguna KartaBus"

        val username = preferences.getString(
            "REGISTERED_USERNAME",
            ""
        ) ?: ""

        val nomor = preferences.getString(
            "REGISTERED_PHONE",
            ""
        ) ?: ""

        // Hubungkan komponen tampilan
        val tvNamaAkun = findViewById<TextView>(R.id.tvNamaAkun)
        val tvEmailAkun = findViewById<TextView>(R.id.tvEmailAkun)
        val tvInfoNama = findViewById<TextView>(R.id.tvInfoNama)
        val tvInfoEmail = findViewById<TextView>(R.id.tvInfoEmail)
        val tvInfoNomorHp = findViewById<TextView>(R.id.tvInfoNomorHp)

        // Tampilkan data profil
        tvNamaAkun.text = nama
        tvInfoNama.text = nama

        tvEmailAkun.text = if (username.isNotEmpty()) {
            "@$username"
        } else {
            "Username belum tersedia"
        }

        tvInfoEmail.text = if (username.isNotEmpty()) {
            username
        } else {
            "Belum ditambahkan"
        }

        tvInfoNomorHp.text = if (nomor.isNotEmpty()) {
            nomor
        } else {
            "Belum ditambahkan"
        }

        // Navigasi Beranda
        findViewById<LinearLayout>(R.id.navBerandaAkun).setOnClickListener {
            finish()
        }

        // Navigasi Bus
        findViewById<LinearLayout>(R.id.navBusAkun).setOnClickListener {
            Toast.makeText(
                this,
                "Silakan cari perjalanan melalui Beranda",
                Toast.LENGTH_SHORT
            ).show()
        }

        // Navigasi Tiket Saya
        findViewById<LinearLayout>(R.id.navTiketAkun).setOnClickListener {
            startActivity(
                Intent(this, TiketSayaActivity::class.java)
            )
        }

        // Navigasi Riwayat
        findViewById<LinearLayout>(R.id.navRiwayatAkun).setOnClickListener {
            startActivity(
                Intent(this, RiwayatActivity::class.java)
            )
        }

        // Navigasi Akun
        findViewById<LinearLayout>(R.id.navAkunAktif).setOnClickListener {
            Toast.makeText(
                this,
                "Kamu sedang berada di Akun Saya",
                Toast.LENGTH_SHORT
            ).show()
        }

        // Edit Profil
        findViewById<ImageView>(R.id.btnEditProfil).setOnClickListener {
            Toast.makeText(
                this,
                "Fitur Edit Profil akan dibuat",
                Toast.LENGTH_SHORT
            ).show()
        }

        // Ubah Kata Sandi
        findViewById<TextView>(R.id.btnUbahPassword).setOnClickListener {
            Toast.makeText(
                this,
                "Fitur Ubah Kata Sandi akan dibuat",
                Toast.LENGTH_SHORT
            ).show()
        }

        // Notifikasi
        findViewById<TextView>(R.id.btnNotifikasi).setOnClickListener {
            Toast.makeText(
                this,
                "Pengaturan Notifikasi akan dibuat",
                Toast.LENGTH_SHORT
            ).show()
        }

        // Bantuan
        findViewById<TextView>(R.id.btnBantuan).setOnClickListener {
            Toast.makeText(
                this,
                "Pusat Bantuan KartaBus",
                Toast.LENGTH_SHORT
            ).show()
        }

        // Keluar Akun
        findViewById<TextView>(R.id.btnKeluarAkun).setOnClickListener {
            AlertDialog.Builder(this)
                .setTitle("Keluar Akun")
                .setMessage("Apakah kamu yakin ingin keluar dari akun?")
                .setPositiveButton("Ya, Keluar") { _, _ ->

                    // Hapus status login saja
                    // Data pendaftaran tetap tersimpan
                    preferences.edit()
                        .remove("USER_IDENTIFIER")
                        .apply()

                    val intent = Intent(
                        this,
                        LoginActivity::class.java
                    ).apply {
                        flags =
                            Intent.FLAG_ACTIVITY_NEW_TASK or
                                    Intent.FLAG_ACTIVITY_CLEAR_TASK
                    }

                    startActivity(intent)
                    finish()
                }
                .setNegativeButton("Batal", null)
                .show()
        }
    }
}
