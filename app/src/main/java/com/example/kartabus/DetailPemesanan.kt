package com.example.kartabus

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class DetailPemesananActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail_pemesanan)

        supportActionBar?.hide()

        // Ambil data perjalanan
        val namaBus = intent.getStringExtra("BUS_NAMA") ?: "-"
        val asal = intent.getStringExtra("ASAL") ?: "-"
        val tujuan = intent.getStringExtra("TUJUAN") ?: "-"
        val tanggal = intent.getStringExtra("TANGGAL") ?: "-"
        val kursi = intent.getStringExtra("KURSI") ?: "-"
        val harga = intent.getIntExtra("HARGA", 0)
        val totalHarga = intent.getIntExtra("TOTAL_HARGA", 0)

        // Ambil data pemesan
        val nama = intent.getStringExtra("NAMA_PEMESAN") ?: "-"
        val nomorHp = intent.getStringExtra("NOMOR_HP") ?: "-"
        val email = intent.getStringExtra("EMAIL") ?: "-"

        val jumlahKursi = kursi.split(",").size

        // Format harga
        val hargaFormat =
            "Rp${String.format("%,d", harga).replace(',', '.')}"

        val totalFormat =
            "Rp${String.format("%,d", totalHarga).replace(',', '.')}"

        // Tampilkan detail perjalanan
        findViewById<TextView>(R.id.tvDetailBus).text = namaBus
        findViewById<TextView>(R.id.tvDetailRute).text =
            "$asal → $tujuan"
        findViewById<TextView>(R.id.tvDetailTanggal).text = tanggal
        findViewById<TextView>(R.id.tvDetailKursi).text =
            kursi.replace(",", ", ")

        // Tampilkan data pemesan
        findViewById<TextView>(R.id.tvDetailNama).text = nama
        findViewById<TextView>(R.id.tvDetailNomorHp).text = nomorHp
        findViewById<TextView>(R.id.tvDetailEmail).text = email

        // Tampilkan rincian harga
        findViewById<TextView>(R.id.tvDetailHarga).text = hargaFormat
        findViewById<TextView>(R.id.tvDetailJumlah).text =
            "$jumlahKursi kursi"
        findViewById<TextView>(R.id.tvDetailTotal).text = totalFormat

        // Tombol kembali
        findViewById<TextView>(R.id.btnKembaliDetail)
            .setOnClickListener {
                finish()
            }

        // Tombol pembayaran sementara
        findViewById<Button>(R.id.btnLanjutPembayaran)
            .setOnClickListener {
                Toast.makeText(
                    this,
                    "Detail pemesanan sudah benar. Selanjutnya pembayaran.",
                    Toast.LENGTH_LONG
                ).show()
            }
    }
}
