package com.example.kartabus

import android.app.DatePickerDialog
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageButton
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

class MainActivity : AppCompatActivity() {

    private lateinit var etKotaAsal: EditText
    private lateinit var etKotaTujuan: EditText
    private lateinit var tvTanggal: TextView

    private val kalender = Calendar.getInstance()

    private val formatTanggal =
        SimpleDateFormat("EEE, dd MMM yyyy", Locale("id", "ID"))

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        etKotaAsal = findViewById(R.id.etKotaAsal)
        etKotaTujuan = findViewById(R.id.etKotaTujuan)
        tvTanggal = findViewById(R.id.tvTanggal)

        val btnTukarKota = findViewById<ImageButton>(R.id.btnTukarKota)
        val btnHariIni = findViewById<Button>(R.id.btnHariIni)
        val btnBesok = findViewById<Button>(R.id.btnBesok)
        val btnCariBus = findViewById<Button>(R.id.btnCariBus)

        // Tampilkan tanggal hari ini
        perbaruiTanggal()

        // Tukar kota asal dan tujuan
        btnTukarKota.setOnClickListener {
            val asal = etKotaAsal.text.toString()
            val tujuan = etKotaTujuan.text.toString()

            etKotaAsal.setText(tujuan)
            etKotaTujuan.setText(asal)
        }

        // Pilih hari ini
        btnHariIni.setOnClickListener {
            kalender.timeInMillis = System.currentTimeMillis()
            perbaruiTanggal()
        }

        // Pilih besok
        btnBesok.setOnClickListener {
            kalender.timeInMillis = System.currentTimeMillis()
            kalender.add(Calendar.DAY_OF_MONTH, 1)
            perbaruiTanggal()
        }

        // Pilih tanggal melalui kalender
        tvTanggal.setOnClickListener {
            tampilkanKalender()
        }

        // Tombol cari bus
        btnCariBus.setOnClickListener {
            cariBus()
        }

        // Menu navigasi Bus
        val navBus = findViewById<LinearLayout>(R.id.navBus)

        navBus.setOnClickListener {
            bukaHalamanBus()
        }
    }

    private fun perbaruiTanggal() {
        tvTanggal.text = formatTanggal.format(kalender.time)
    }

    private fun tampilkanKalender() {
        val dialog = DatePickerDialog(
            this,
            { _, tahun, bulan, hari ->
                kalender.set(
                    tahun,
                    bulan,
                    hari,
                    0,
                    0,
                    0
                )
                perbaruiTanggal()
            },
            kalender.get(Calendar.YEAR),
            kalender.get(Calendar.MONTH),
            kalender.get(Calendar.DAY_OF_MONTH)
        )

        dialog.datePicker.minDate = System.currentTimeMillis()
        dialog.show()
    }

    private fun cariBus() {
        val asal = etKotaAsal.text.toString().trim()
        val tujuan = etKotaTujuan.text.toString().trim()

        if (asal.isEmpty()) {
            etKotaAsal.error = "Masukkan kota asal"
            etKotaAsal.requestFocus()
            return
        }

        if (tujuan.isEmpty()) {
            etKotaTujuan.error = "Masukkan kota tujuan"
            etKotaTujuan.requestFocus()
            return
        }

        if (asal.equals(tujuan, ignoreCase = true)) {
            Toast.makeText(
                this,
                "Kota asal dan tujuan tidak boleh sama",
                Toast.LENGTH_SHORT
            ).show()
            return
        }

        bukaHalamanBus()
    }

    private fun bukaHalamanBus() {
        val asal = etKotaAsal.text.toString().trim()
        val tujuan = etKotaTujuan.text.toString().trim()
        val tanggal = tvTanggal.text.toString()

        val intent = Intent(this, BusActivity::class.java).apply {
            putExtra("ASAL", asal)
            putExtra("TUJUAN", tujuan)
            putExtra("TANGGAL", tanggal)
        }

        startActivity(intent)
    }
}
