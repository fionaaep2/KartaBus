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

        // Hitung total harga
        val jumlahKursi = kursi.split(",").size
        val totalHarga = harga * jumlahKursi

        // Tampilkan ringkasan perjalanan
        findViewById<TextView>(R.id.tvRingkasanPemesan).text =
            "$namaBus\n$asal → $tujuan\nTanggal: $tanggal\nKursi: ${kursi.replace(",", ", ")}"

        findViewById<TextView>(R.id.tvTotalPemesan).text =
            "Rp${String.format("%,d", totalHarga).replace(',', '.')}"

        // Tombol kembali
        findViewById<TextView>(R.id.btnKembaliPemesan).setOnClickListener {
            finish()
        }

        // Tombol lanjutkan
        findViewById<Button>(R.id.btnLanjutPemesan).setOnClickListener {

            val nama = findViewById<EditText>(R.id.etNamaPemesan)
                .text.toString().trim()

            val nomorHp = findViewById<EditText>(R.id.etNomorHpPemesan)
                .text.toString().trim()

            val email = findViewById<EditText>(R.id.etEmailPemesan)
                .text.toString().trim()

            // Validasi data kosong
            if (nama.isEmpty() || nomorHp.isEmpty() || email.isEmpty()) {
                Toast.makeText(
                    this,
                    "Lengkapi semua data pemesan terlebih dahulu",
                    Toast.LENGTH_SHORT
                ).show()
                return@setOnClickListener
            }

            // Validasi email
            if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                Toast.makeText(
                    this,
                    "Format email belum benar",
                    Toast.LENGTH_SHORT
                ).show()
                return@setOnClickListener
            }

            // Validasi nomor HP
            if (nomorHp.length < 10) {
                Toast.makeText(
                    this,
                    "Nomor HP tidak valid",
                    Toast.LENGTH_SHORT
                ).show()
                return@setOnClickListener
            }

            // Pindah ke Detail Pemesanan
            val intent = Intent(
                this,
                DetailPemesananActivity::class.java
            )

            intent.putExtra("BUS_NAMA", namaBus)
            intent.putExtra("ASAL", asal)
            intent.putExtra("TUJUAN", tujuan)
            intent.putExtra("TANGGAL", tanggal)
            intent.putExtra("KURSI", kursi)
            intent.putExtra("HARGA", harga)
            intent.putExtra("TOTAL_HARGA", totalHarga)
            intent.putExtra("NAMA_PEMESAN", nama)
            intent.putExtra("NOMOR_HP", nomorHp)
            intent.putExtra("EMAIL", email)

            startActivity(intent)
        }
    }
}
