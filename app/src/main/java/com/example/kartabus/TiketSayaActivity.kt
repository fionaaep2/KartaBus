package com.example.kartabus

import android.content.Intent
import android.os.Bundle
import android.widget.LinearLayout
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class TiketSayaActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_tiket_saya)

        supportActionBar?.hide()

        // Kembali ke Beranda
        findViewById<LinearLayout>(R.id.navBerandaTiket).setOnClickListener {
            finish()
        }

        // Menu Bus
        findViewById<LinearLayout>(R.id.navBusTiket).setOnClickListener {
            Toast.makeText(
                this,
                "Silakan cari perjalanan melalui Beranda",
                Toast.LENGTH_SHORT
            ).show()
        }

        // Menu Tiket Saya
        findViewById<LinearLayout>(R.id.navTiketAktif).setOnClickListener {
            Toast.makeText(
                this,
                "Kamu sedang berada di Tiket Saya",
                Toast.LENGTH_SHORT
            ).show()
        }

        // Menu Riwayat
        findViewById<LinearLayout>(R.id.navRiwayatTiket).setOnClickListener {
            startActivity(
                Intent(this, RiwayatActivity::class.java)
            )
        }

        // Menu Akun
        findViewById<LinearLayout>(R.id.navAkunTiket).setOnClickListener {
            startActivity(
                Intent(this, AkunActivity::class.java)
            )
        }
    }
}
