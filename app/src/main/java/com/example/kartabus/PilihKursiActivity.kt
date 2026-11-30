package com.example.kartabus

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.GridLayout
import android.widget.TextView
import android.widget.Toast
import android.content.res.ColorStateList
import androidx.appcompat.app.AppCompatActivity
import android.graphics.Color

class PilihKursiActivity : AppCompatActivity() {

    private val kursiTerpilih = mutableListOf<String>()
    private val kursiTidakTersedia = listOf("A2", "B3", "C1", "D4")

    private var namaBus = "Bus"
    private var jamBerangkat = "-"
    private var jamTiba = "-"
    private var harga = 0
    private var asal = "-"
    private var tujuan = "-"
    private var tanggal = "-"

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
            "Rp${String.format("%,d", harga).replace(',', '.')}"

        findViewById<TextView>(R.id.btnKembaliKursi).setOnClickListener {
            finish()
        }

        buatDaftarKursi()

        findViewById<Button>(R.id.btnLanjutKursi).setOnClickListener {
            if (kursiTerpilih.isEmpty()) {
                Toast.makeText(
                    this,
                    "Silakan pilih kursi terlebih dahulu",
                    Toast.LENGTH_SHORT
                ).show()
            } else {
                val intent = Intent(this, DataPemesanActivity::class.java)

                intent.putExtra("BUS_NAMA", namaBus)
                intent.putExtra("JAM_BERANGKAT", jamBerangkat)
                intent.putExtra("JAM_TIBA", jamTiba)
                intent.putExtra("HARGA", harga)
                intent.putExtra("ASAL", asal)
                intent.putExtra("TUJUAN", tujuan)
                intent.putExtra("TANGGAL", tanggal)
                intent.putExtra("KURSI", kursiTerpilih.joinToString(","))

                startActivity(intent)
            }
        }
    }

    private fun buatDaftarKursi() {
        val gridKursi = findViewById<GridLayout>(R.id.gridKursi)
        gridKursi.columnCount = 4

        val baris = listOf("A", "B", "C", "D", "E")
        val nomor = listOf("1", "2", "3", "4")

        for (huruf in baris) {
            for (angka in nomor) {

                val kodeKursi = "$huruf$angka"
                val tombol = Button(this)

                tombol.text = kodeKursi
                tombol.textSize = 13f
                tombol.isAllCaps = false

                val params = GridLayout.LayoutParams()
                params.width = 0
                params.height = 55
                params.columnSpec = GridLayout.spec(
                    GridLayout.UNDEFINED,
                    1f
                )
                params.setMargins(6, 6, 6, 6)
                tombol.layoutParams = params

                if (kodeKursi in kursiTidakTersedia) {
                    tombol.isEnabled = false
                    tombol.backgroundTintList =
                        ColorStateList.valueOf(Color.LTGRAY)
                    tombol.setTextColor(Color.DKGRAY)
                } else {
                    tombol.backgroundTintList =
                        ColorStateList.valueOf(Color.parseColor("#E8F0FF"))
                    tombol.setTextColor(Color.parseColor("#1557E8"))

                    tombol.setOnClickListener {
                        if (kodeKursi in kursiTerpilih) {
                            kursiTerpilih.remove(kodeKursi)
                            tombol.backgroundTintList =
                                ColorStateList.valueOf(
                                    Color.parseColor("#E8F0FF")
                                )
                            tombol.setTextColor(Color.parseColor("#1557E8"))
                        } else {
                            kursiTerpilih.add(kodeKursi)
                            tombol.backgroundTintList =
                                ColorStateList.valueOf(
                                    Color.parseColor("#1557E8")
                                )
                            tombol.setTextColor(Color.WHITE)
                        }

                        findViewById<TextView>(R.id.tvKursiTerpilih).text =
                            if (kursiTerpilih.isEmpty()) {
                                "Belum ada kursi dipilih"
                            } else {
                                "Kursi: ${kursiTerpilih.joinToString(", ")}"
                            }
                    }
                }

                gridKursi.addView(tombol)
            }
        }
    }
}
