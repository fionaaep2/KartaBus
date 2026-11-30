package com.example.kartabus

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class BusActivity : AppCompatActivity() {

    private var asal = "Purwokerto"
    private var tujuan = "Semarang"
    private var tanggal = "Tanggal perjalanan"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_bus)

        supportActionBar?.hide()

        asal = intent.getStringExtra("ASAL") ?: "Purwokerto"
        tujuan = intent.getStringExtra("TUJUAN") ?: "Semarang"
        tanggal = intent.getStringExtra("TANGGAL") ?: "Tanggal perjalanan"

        findViewById<TextView>(R.id.tvRuteBus).text =
            "$asal  →  $tujuan"

        findViewById<TextView>(R.id.tvTanggalBus).text = tanggal

        findViewById<TextView>(R.id.btnKembali).setOnClickListener {
            finish()
        }

        findViewById<LinearLayout>(R.id.cardEditPerjalanan)
            .setOnClickListener {
                finish()
            }

        // BUS EKSEKUTIF
        findViewById<Button>(R.id.btnPilihBus1).setOnClickListener {
            bukaPilihKursi(
                "Bus Eksekutif",
                "08.00",
                "12.00",
                150000
            )
        }

        // BUS EKONOMI AC
        findViewById<Button>(R.id.btnPilihBus2).setOnClickListener {
            bukaPilihKursi(
                "Bus Ekonomi AC",
                "10.00",
                "14.00",
                100000
            )
        }

        // BUS PARIWISATA
        findViewById<Button>(R.id.btnPilihBus3).setOnClickListener {
            bukaPilihKursi(
                "Bus Pariwisata",
                "13.00",
                "17.00",
                125000
            )
        }

        findViewById<LinearLayout>(R.id.navBeranda).setOnClickListener {
            finish()
        }

        findViewById<LinearLayout>(R.id.navBus).setOnClickListener {
            tampilkanPesan("Kamu sedang berada di halaman Bus")
        }

        findViewById<LinearLayout>(R.id.navTiket).setOnClickListener {
            tampilkanPesan("Halaman Tiket Saya akan dibuat selanjutnya")
        }

        findViewById<LinearLayout>(R.id.navRiwayat).setOnClickListener {
            startActivity(
                Intent(this, RiwayatActivity::class.java)
            )
        }

        findViewById<LinearLayout>(R.id.navAkun).setOnClickListener {
            tampilkanPesan("Halaman Akun akan dibuat selanjutnya")
        }
    }

    private fun bukaPilihKursi(
        namaBus: String,
        jamBerangkat: String,
        jamTiba: String,
        harga: Int
    ) {
        val intent = Intent(this, PilihKursiActivity::class.java)

        intent.putExtra("BUS_NAMA", namaBus)
        intent.putExtra("JAM_BERANGKAT", jamBerangkat)
        intent.putExtra("JAM_TIBA", jamTiba)
        intent.putExtra("HARGA", harga)
        intent.putExtra("ASAL", asal)
        intent.putExtra("TUJUAN", tujuan)
        intent.putExtra("TANGGAL", tanggal)

        startActivity(intent)
    }

    private fun tampilkanPesan(pesan: String) {
        Toast.makeText(
            this,
            pesan,
            Toast.LENGTH_SHORT
        ).show()
    }
}
