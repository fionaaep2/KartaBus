package com.example.kartabus

import android.content.Intent
import android.os.Bundle
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.view.Gravity
import android.view.View
import android.widget.Button
import android.widget.GridLayout
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class PilihKursiActivity : AppCompatActivity() {

    private val kursiTerpilih = mutableListOf<String>()

    private val kursiTidakTersedia = setOf(
        "A2", "B3", "C1", "D4",
        "E2", "F3", "G1", "H4"
    )

    private var namaBus = "Bus"
    private var jamBerangkat = "-"
    private var jamTiba = "-"
    private var harga = 0
    private var asal = "-"
    private var tujuan = "-"
    private var tanggal = "-"

    private val warnaBiru = Color.parseColor("#1557E8")
    private val warnaTersedia = Color.parseColor("#E8F0FF")
    private val warnaTerisi = Color.LTGRAY

    private fun dp(nilai: Int): Int {
        return (nilai * resources.displayMetrics.density).toInt()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_pilih_kursi)

        supportActionBar?.hide()

        namaBus = intent.getStringExtra("BUS_NAMA") ?: "Bus"
        jamBerangkat = intent.getStringExtra("JAM_BERANGKAT") ?: "-"
        jamTiba = intent.getStringExtra("JAM_TIBA") ?: "-"
        harga = intent.getIntExtra("HARGA", 0)
        asal = intent.getStringExtra("ASAL") ?: "-"
        tujuan = intent.getStringExtra("TUJUAN") ?: "-"
        tanggal = intent.getStringExtra("TANGGAL") ?: "-"

        findViewById<TextView>(R.id.tvNamaBusKursi).text = namaBus
        findViewById<TextView>(R.id.tvRuteKursi).text = "$asal → $tujuan"
        findViewById<TextView>(R.id.tvJadwalKursi).text =
            "$jamBerangkat - $jamTiba"
        findViewById<TextView>(R.id.tvTanggalKursi).text = tanggal

        findViewById<TextView>(R.id.tvHargaKursi).text =
            formatRupiah(harga)

        findViewById<TextView>(R.id.btnKembaliKursi)
            .setOnClickListener {
                finish()
            }

        buatDaftarKursi()

        findViewById<Button>(R.id.btnLanjutKursi)
            .setOnClickListener {

                if (kursiTerpilih.isEmpty()) {
                    Toast.makeText(
                        this,
                        "Silakan pilih kursi terlebih dahulu",
                        Toast.LENGTH_SHORT
                    ).show()

                    return@setOnClickListener
                }

                val pindah = Intent(
                    this,
                    DataPemesanActivity::class.java
                )

                pindah.putExtra("BUS_NAMA", namaBus)
                pindah.putExtra("JAM_BERANGKAT", jamBerangkat)
                pindah.putExtra("JAM_TIBA", jamTiba)
                pindah.putExtra("HARGA", harga)
                pindah.putExtra("ASAL", asal)
                pindah.putExtra("TUJUAN", tujuan)
                pindah.putExtra("TANGGAL", tanggal)
                pindah.putExtra(
                    "KURSI",
                    kursiTerpilih.joinToString(",")
                )

                startActivity(pindah)
            }
    }

    private fun buatDaftarKursi() {
        val grid = findViewById<GridLayout>(R.id.gridKursi)

        grid.removeAllViews()
        grid.columnCount = 5

        // BAGIAN DEPAN: SOPIR DI KANAN
        val sopir = TextView(this).apply {
            text = "SOPIR\n🛞"
            gravity = Gravity.CENTER
            textSize = 12f
            setTextColor(Color.WHITE)
            setTypeface(null, Typeface.BOLD)
            background = bentukKotak(warnaBiru, 10)
        }

        tambahKeGrid(grid, sopir, 3, 2, 1f, dp(65))

        val dashboard = TextView(this).apply {
            text = "DASHBOARD"
            gravity = Gravity.CENTER
            textSize = 11f
            setTextColor(Color.DKGRAY)
            setTypeface(null, Typeface.BOLD)
            background = bentukKotak(
                Color.parseColor("#DCE5F2"),
                10
            )
        }

        tambahKeGrid(grid, dashboard, 0, 2, 1f, dp(65))

        // PEMISAH BAGIAN DEPAN
        val pemisah = TextView(this)
        tambahKeGrid(grid, pemisah, 0, 5, 1f, dp(15))

        // 10 BARIS KURSI: A SAMPAI J
        for (huruf in 'A'..'J') {

            for (kolom in 0..4) {

                when (kolom) {

                    0, 1 -> {
                        val kode = "$huruf${kolom + 1}"
                        val kursi = buatTampilanKursi(kode)

                        tambahKeGrid(
                            grid, kursi, kolom, 1, 1f, dp(65)
                        )
                    }

                    2 -> {
                        val lorong = View(this)

                        tambahKeGrid(
                            grid, lorong, 2, 1, 0.5f, dp(65)
                        )
                    }

                    3, 4 -> {
                        val kode = "$huruf${kolom - 1}"
                        val kursi = buatTampilanKursi(kode)

                        tambahKeGrid(
                            grid, kursi, kolom, 1, 1f, dp(65)
                        )
                    }
                }
            }
        }
    }

    private fun buatTampilanKursi(kode: String): LinearLayout {

        val tersedia = kode !in kursiTidakTersedia

        val wadah = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(dp(2), dp(2), dp(2), dp(2))
        }

        // SANDARAN KURSI
        val sandaran = View(this).apply {
            background = bentukKotak(
                if (tersedia) warnaBiru else warnaTerisi,
                6
            )
        }

        wadah.addView(
            sandaran,
            LinearLayout.LayoutParams(
                dp(30),
                dp(9)
            ).apply {
                bottomMargin = dp(2)
            }
        )

        // DUDUKAN KURSI
        val dudukan = TextView(this).apply {
            text = kode
            gravity = Gravity.CENTER
            textSize = 12f
            setTypeface(null, Typeface.BOLD)

            setTextColor(
                if (tersedia) warnaBiru else Color.DKGRAY
            )

            background = bentukKotak(
                if (tersedia) warnaTersedia else warnaTerisi,
                7
            )
        }

        wadah.addView(
            dudukan,
            LinearLayout.LayoutParams(
                dp(43),
                dp(35)
            )
        )

        // PILIH DAN BATALKAN KURSI
        if (tersedia) {
            wadah.setOnClickListener {

                if (kode in kursiTerpilih) {
                    kursiTerpilih.remove(kode)
                } else {
                    kursiTerpilih.add(kode)
                }

                perbaruiWarnaKursi(
                    sandaran,
                    dudukan,
                    kode
                )

                perbaruiRingkasan()
            }
        }

        return wadah
    }

    private fun perbaruiWarnaKursi(
        sandaran: View,
        dudukan: TextView,
        kode: String
    ) {
        val dipilih = kode in kursiTerpilih
        val warna = if (dipilih) warnaBiru else warnaTersedia

        sandaran.background = bentukKotak(warna, 6)
        dudukan.background = bentukKotak(warna, 7)

        dudukan.setTextColor(
            if (dipilih) Color.WHITE else warnaBiru
        )
    }

    private fun perbaruiRingkasan() {
        findViewById<TextView>(R.id.tvKursiTerpilih).text =
            if (kursiTerpilih.isEmpty()) {
                "Belum ada kursi dipilih"
            } else {
                "Kursi: ${kursiTerpilih.joinToString(", ")}"
            }
    }

    private fun tambahKeGrid(
        grid: GridLayout,
        view: View,
        kolom: Int,
        rentang: Int,
        bobot: Float,
        tinggi: Int
    ) {
        val params = GridLayout.LayoutParams().apply {
            width = 0
            height = tinggi
            columnSpec = GridLayout.spec(kolom, rentang, bobot)
            setMargins(dp(2), dp(3), dp(2), dp(3))
        }

        grid.addView(view, params)
    }

    private fun bentukKotak(
        warna: Int,
        radius: Int
    ): GradientDrawable {
        return GradientDrawable().apply {
            setColor(warna)
            cornerRadius = dp(radius).toFloat()
        }
    }

    private fun formatRupiah(nominal: Int): String {
        return "Rp${String.format("%,d", nominal).replace(',', '.')}"
    }
}
