package com.example.kartabus

import android.os.Bundle
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class RiwayatActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_riwayat)

        supportActionBar?.hide()

        // Tombol kembali
        findViewById<TextView>(R.id.btnKembaliRiwayat).setOnClickListener {
            finish()
        }

        // Navigasi bawah: Beranda
        findViewById<LinearLayout>(R.id.navBerandaRiwayat).setOnClickListener {
            finish()
        }

        // Navigasi bawah: Bus
        findViewById<LinearLayout>(R.id.navBusRiwayat).setOnClickListener {
            finish()
        }

        // Navigasi bawah: Tiket Saya
        findViewById<LinearLayout>(R.id.navTiketRiwayat).setOnClickListener {
            finish()
        }

        // Navigasi bawah: Riwayat
        findViewById<LinearLayout>(R.id.navRiwayatRiwayat).setOnClickListener {
            // Sedang berada di halaman Riwayat
        }

        // Navigasi bawah: Akun
        findViewById<LinearLayout>(R.id.navAkunRiwayat).setOnClickListener {
            finish()
        }
    }
}
