package com.example.kartabus

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class DetailPemesananActivity : AppCompatActivity() {

    private var totalHarga = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail_pemesanan)

        supportActionBar?.hide()

        val namaBus = intent.getStringExtra("BUS_NAMA") ?: "-"
        val asal = intent.getStringExtra("ASAL") ?: "-"
        val tujuan = intent.getStringExtra("TUJUAN") ?: "-"
        val tanggal = intent.getStringExtra("TANGGAL") ?: "-"
        val kursi = intent.getStringExtra("KURSI") ?: "-"
        val jamBerangkat = intent.getStringExtra("JAM_BERANGKAT") ?: "-"
        val jamTiba = intent.getStringExtra("JAM_TIBA") ?: "-"
        val nama = intent.getStringExtra("NAMA_PEMESAN") ?: "-"
        val nomorHp = intent.getStringExtra("NOMOR_HP") ?: "-"
        val email = intent.getStringExtra("EMAIL") ?: ""

        totalHarga = intent.getIntExtra("TOTAL_HARGA", 0)

        findViewById<TextView>(R.id.tvDetailBus).text = namaBus
        findViewById<TextView>(R.id.tvDetailRute).text = "$asal → $tujuan"
        findViewById<TextView>(R.id.tvDetailTanggal).text = "Tanggal: $tanggal"
        findViewById<TextView>(R.id.tvDetailJam).text =
            "Waktu: $jamBerangkat - $jamTiba"
        findViewById<TextView>(R.id.tvDetailKursi).text =
            "Kursi: ${kursi.replace(",", ", ")}"

        findViewById<TextView>(R.id.tvDetailNama).text = nama
        findViewById<TextView>(R.id.tvDetailNomor).text = nomorHp
        findViewById<TextView>(R.id.tvDetailEmail).text = email

        findViewById<TextView>(R.id.tvDetailTotal).text =
            formatRupiah(totalHarga)

        // Kembali
        findViewById<TextView>(R.id.btnKembaliDetail)
            .setOnClickListener {
                finish()
            }

        // Lanjut ke pembayaran
        findViewById<Button>(R.id.btnLanjutPembayaran)
            .setOnClickListener {

                val intent = Intent(
                    this,
                    PembayaranActivity::class.java
                )

                intent.putExtra("TOTAL_HARGA", totalHarga)
                intent.putExtra("BUS_NAMA", namaBus)
                intent.putExtra("ASAL", asal)
                intent.putExtra("TUJUAN", tujuan)
                intent.putExtra("TANGGAL", tanggal)
                intent.putExtra("KURSI", kursi)

                startActivity(intent)
            }
    }

    private fun formatRupiah(nominal: Int): String {
        return "Rp${String.format("%,d", nominal).replace(',', '.')}"
    }
}
