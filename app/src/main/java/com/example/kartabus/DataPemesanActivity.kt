
package com.example.kartabus

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class DataPemesanActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_data_pemesan)

        supportActionBar?.hide()

        // Ambil data perjalanan
        val namaBus = intent.getStringExtra("BUS_NAMA") ?: "-"
        val asal = intent.getStringExtra("ASAL") ?: "-"
        val tujuan = intent.getStringExtra("TUJUAN") ?: "-"
        val tanggal = intent.getStringExtra("TANGGAL") ?: "-"
        val kursi = intent.getStringExtra("KURSI") ?: "-"
        val harga = intent.getIntExtra("HARGA", 0)
        val jamBerangkat = intent.getStringExtra("JAM_BERANGKAT") ?: "-"
        val jamTiba = intent.getStringExtra("JAM_TIBA") ?: "-"

        // Hitung total harga
        val jumlahKursi = if (kursi.isBlank() || kursi == "-") {
            0
        } else {
            kursi.split(",").size
        }

        val totalHarga = harga * jumlahKursi

        // Tampilkan ringkasan perjalanan
        findViewById<TextView>(R.id.tvRingkasanPemesan).text =
            "$namaBus\n$asal → $tujuan\nTanggal: $tanggal\nKursi: ${kursi.replace(",", ", ")}"

        findViewById<TextView>(R.id.tvTotalPemesan).text =
            "Rp${String.format("%,d", totalHarga).replace(',', '.')}"

        // Tombol kembali
        findViewById<TextView>(R.id.btnKembaliPemesan)
            .setOnClickListener {
                finish()
            }

        // Tombol lanjut
        findViewById<Button>(R.id.btnLanjutPemesan)
            .setOnClickListener {

                val nama = findViewById<EditText>(R.id.etNamaPemesan)
                    .text.toString().trim()

                val nomorHp = findViewById<EditText>(R.id.etNomorHpPemesan)
                    .text.toString().trim()

                val email = findViewById<EditText>(R.id.etEmailPemesan)
                    .text.toString().trim()

                if (nama.isEmpty() || nomorHp.isEmpty() || email.isEmpty()) {
                    Toast.makeText(
                        this,
                        "Lengkapi semua data pemesan terlebih dahulu",
                        Toast.LENGTH_SHORT
                    ).show()
                    return@setOnClickListener
                }

                if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                    Toast.makeText(
                        this,
                        "Format email belum benar",
                        Toast.LENGTH_SHORT
                    ).show()
                    return@setOnClickListener
                }

                if (!nomorHp.matches(Regex("^08[0-9]{8,11}$"))) {
                    Toast.makeText(
                        this,
                        "Nomor HP tidak valid",
                        Toast.LENGTH_SHORT
                    ).show()
                    return@setOnClickListener
                }

                // Kirim data ke Detail Pemesanan
                val pindah = Intent(
                    this,
                    DetailPemesananActivity::class.java
                )

                pindah.putExtra("BUS_NAMA", namaBus)
                pindah.putExtra("ASAL", asal)
                pindah.putExtra("TUJUAN", tujuan)
                pindah.putExtra("TANGGAL", tanggal)
                pindah.putExtra("KURSI", kursi)
                pindah.putExtra("HARGA", harga)
                pindah.putExtra("TOTAL_HARGA", totalHarga)
                pindah.putExtra("JAM_BERANGKAT", jamBerangkat)
                pindah.putExtra("JAM_TIBA", jamTiba)
                pindah.putExtra("NAMA_PEMESAN", nama)
                pindah.putExtra("NOMOR_HP", nomorHp)
                pindah.putExtra("EMAIL", email)

                startActivity(pindah)
            }
    }
}
