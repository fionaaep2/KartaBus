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

    private lateinit var cardBus1: LinearLayout
    private lateinit var cardBus2: LinearLayout
    private lateinit var cardBus3: LinearLayout

    private lateinit var filterSemua: TextView
    private lateinit var filterEksekutif: TextView
    private lateinit var filterBisnis: TextView
    private lateinit var filterEkonomi: TextView

    private val biru = "#1557E8"
    private val abu = "#E5EAF4"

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

        cardBus1 = findViewById(R.id.cardBus1)
        cardBus2 = findViewById(R.id.cardBus2)
        cardBus3 = findViewById(R.id.cardBus3)

        filterSemua = findViewById(R.id.filterSemua)
        filterEksekutif = findViewById(R.id.filterEksekutif)
        filterBisnis = findViewById(R.id.filterBisnis)
        filterEkonomi = findViewById(R.id.filterEkonomi)

        // KEMBALI
        findViewById<TextView>(R.id.btnKembali).setOnClickListener {
            finish()
        }

        // PILIH BUS 1
        findViewById<Button>(R.id.btnPilihBus1).setOnClickListener {
            bukaPilihKursi(
                "Bus Eksekutif",
                "20:30",
                "20:30",
                150000
            )
        }

        // PILIH BUS 2
        findViewById<Button>(R.id.btnPilihBus2).setOnClickListener {
            bukaPilihKursi(
                "Bus Ekonomi AC",
                "20:30",
                "20:30",
                193000
            )
        }

        // PILIH BUS 3
        findViewById<Button>(R.id.btnPilihBus3).setOnClickListener {
            bukaPilihKursi(
                "Bus Pariwisata",
                "13:00",
                "17:00",
                125000
            )
        }

        // FILTER KATEGORI
        filterSemua.setOnClickListener {
            aturFilter("semua")
        }

        filterEksekutif.setOnClickListener {
            aturFilter("eksekutif")
        }

        filterBisnis.setOnClickListener {
            aturFilter("bisnis")
        }

        filterEkonomi.setOnClickListener {
            aturFilter("ekonomi")
        }

        // NAVIGASI BAWAH
        findViewById<LinearLayout>(R.id.navBeranda).setOnClickListener {
            finish()
        }

        findViewById<LinearLayout>(R.id.navBus).setOnClickListener {
            tampilkanPesan("Kamu sedang berada di halaman Bus")
        }

        findViewById<LinearLayout>(R.id.navTiket).setOnClickListener {
            startActivity(
                Intent(this, TiketSayaActivity::class.java)
            )
        }

        findViewById<LinearLayout>(R.id.navRiwayat).setOnClickListener {
            startActivity(
                Intent(this, RiwayatActivity::class.java)
            )
        }

        findViewById<LinearLayout>(R.id.navAkun).setOnClickListener {
            startActivity(
                Intent(this, AkunActivity::class.java)
            )
        }
    }

    private fun aturFilter(kategori: String) {

        cardBus1.visibility =
            if (kategori == "semua" || kategori == "eksekutif")
                android.view.View.VISIBLE
            else android.view.View.GONE

        cardBus2.visibility =
            if (kategori == "semua" || kategori == "ekonomi")
                android.view.View.VISIBLE
            else android.view.View.GONE

        cardBus3.visibility =
            if (kategori == "semua" || kategori == "bisnis")
                android.view.View.VISIBLE
            else android.view.View.GONE

        val semuaFilter = listOf(
            filterSemua,
            filterEksekutif,
            filterBisnis,
            filterEkonomi
        )

        semuaFilter.forEach {
            it.setBackgroundColor(
                android.graphics.Color.parseColor(abu)
            )
            it.setTextColor(
                android.graphics.Color.parseColor("#2468D8")
            )
        }

        val filterAktif = when (kategori) {
            "eksekutif" -> filterEksekutif
            "bisnis" -> filterBisnis
            "ekonomi" -> filterEkonomi
            else -> filterSemua
        }

        filterAktif.setBackgroundColor(
            android.graphics.Color.parseColor(biru)
        )

        filterAktif.setTextColor(
            android.graphics.Color.WHITE
        )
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
