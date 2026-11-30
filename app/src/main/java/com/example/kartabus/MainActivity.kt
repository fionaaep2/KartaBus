
package com.example.kartabus

import android.app.DatePickerDialog
import android.content.Intent
import android.os.Bundle
import android.graphics.Color
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.FrameLayout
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

        // STATUS BAR TRANSPARAN MENYATU DENGAN FOTO BUS
        window.statusBarColor = Color.TRANSPARENT

        window.decorView.systemUiVisibility =
            View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN or
                    View.SYSTEM_UI_FLAG_LAYOUT_STABLE

        supportActionBar?.hide()

        etKotaAsal = findViewById(R.id.etKotaAsal)
        etKotaTujuan = findViewById(R.id.etKotaTujuan)
        tvTanggal = findViewById(R.id.tvTanggal)

        val btnTukarKota =
            findViewById<ImageButton>(R.id.btnTukarKota)

        val btnHariIni =
            findViewById<Button>(R.id.btnHariIni)

        val btnBesok =
            findViewById<Button>(R.id.btnBesok)

        val btnCariBus =
            findViewById<Button>(R.id.btnCariBus)

        // TANGGAL HARI INI
        perbaruiTanggal()

        // TUKAR KOTA
        btnTukarKota.setOnClickListener {
            val asal = etKotaAsal.text.toString()
            val tujuan = etKotaTujuan.text.toString()

            etKotaAsal.setText(tujuan)
            etKotaTujuan.setText(asal)
        }

        // HARI INI
        btnHariIni.setOnClickListener {
            kalender.timeInMillis = System.currentTimeMillis()
            perbaruiTanggal()
        }

        // BESOK
        btnBesok.setOnClickListener {
            kalender.timeInMillis = System.currentTimeMillis()
            kalender.add(Calendar.DAY_OF_MONTH, 1)
            perbaruiTanggal()
        }

        // KALENDER
        tvTanggal.setOnClickListener {
            tampilkanKalender()
        }

        // CARI BUS
        btnCariBus.setOnClickListener {
            cariBus()
        }

        // HUBUNGKAN TUJUAN POPULER
        hubungkanTujuanPopuler()

        // NAVIGASI BUS
        findViewById<LinearLayout>(R.id.navBus)
            .setOnClickListener {
                bukaHalamanBus()
            }

        // NAVIGASI TIKET SAYA
        findViewById<LinearLayout>(R.id.navTiket)
            .setOnClickListener {
                startActivity(
                    Intent(this, TiketSayaActivity::class.java)
                )
            }

        // NAVIGASI AKUN
        findViewById<LinearLayout>(R.id.navAkun)
            .setOnClickListener {
                startActivity(
                    Intent(this, AkunActivity::class.java)
                )
            }
    }

    // TUJUAN POPULER BISA DIKLIK
    private fun hubungkanTujuanPopuler() {

        val daftarTujuan = listOf(
            R.id.cardSemarang to "Semarang",
            R.id.cardYogyakarta to "Yogyakarta",
            R.id.cardCilacap to "Cilacap",
            R.id.cardSurakarta to "Surakarta",
            R.id.cardMagelang to "Magelang"
        )

        daftarTujuan.forEach { (idKartu, namaKota) ->

            findViewById<FrameLayout>(idKartu)
                .setOnClickListener {

                    etKotaTujuan.setText(namaKota)

                    Toast.makeText(
                        this,
                        "Tujuan dipilih: $namaKota",
                        Toast.LENGTH_SHORT
                    ).show()
                }
        }
    }

    // PERBARUI TANGGAL
    private fun perbaruiTanggal() {
        tvTanggal.text = formatTanggal.format(kalender.time)
    }

    // TAMPILKAN KALENDER
    private fun tampilkanKalender() {

        val dialog = DatePickerDialog(
            this,
            { _, tahun, bulan, hari ->

                kalender.set(tahun, bulan, hari, 0, 0, 0)
                perbaruiTanggal()
            },
            kalender.get(Calendar.YEAR),
            kalender.get(Calendar.MONTH),
            kalender.get(Calendar.DAY_OF_MONTH)
        )

        dialog.datePicker.minDate = System.currentTimeMillis()
        dialog.show()
    }

    // VALIDASI PENCARIAN BUS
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

    // PINDAH KE HALAMAN BUS
    private fun bukaHalamanBus() {

        val asal = etKotaAsal.text.toString().trim()
        val tujuan = etKotaTujuan.text.toString().trim()
        val tanggal = tvTanggal.text.toString()

        val intent = Intent(
            this,
            BusActivity::class.java
        ).apply {
            putExtra("ASAL", asal)
            putExtra("TUJUAN", tujuan)
            putExtra("TANGGAL", tanggal)
        }

        startActivity(intent)
    }
}
