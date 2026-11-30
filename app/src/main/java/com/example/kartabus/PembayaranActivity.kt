package com.example.kartabus

import android.os.Bundle
import android.content.Intent
import android.widget.Button
import android.widget.RadioGroup
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity

class PembayaranActivity : AppCompatActivity() {

    private var totalHarga = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_pembayaran)

        supportActionBar?.hide()

        totalHarga = intent.getIntExtra("TOTAL_HARGA", 0)

        val tvTotal = findViewById<TextView>(
            R.id.tvTotalPembayaran
        )

        val rgMetode = findViewById<RadioGroup>(
            R.id.rgMetodePembayaran
        )

        val btnBayar = findViewById<Button>(
            R.id.btnBayar
        )

        val btnKembali = findViewById<TextView>(
            R.id.btnKembaliPembayaran
        )

        tvTotal.text = formatRupiah(totalHarga)

        btnKembali.setOnClickListener {
            finish()
        }

        btnBayar.setOnClickListener {

            val metode = when (rgMetode.checkedRadioButtonId) {
                R.id.rbTransfer -> "Transfer Bank"
                R.id.rbEwallet -> "E-Wallet"
                R.id.rbQris -> "QRIS"
                else -> ""
            }

            if (metode.isEmpty()) {
                Toast.makeText(
                    this,
                    "Silakan pilih metode pembayaran",
                    Toast.LENGTH_SHORT
                ).show()
                return@setOnClickListener
            }

            AlertDialog.Builder(this)
                .setTitle("Konfirmasi Pembayaran")
                .setMessage(
                    "Metode: $metode\n\n" +
                            "Total: ${formatRupiah(totalHarga)}\n\n" +
                            "Ini merupakan simulasi pembayaran KartaBus."
                )
                .setPositiveButton("Konfirmasi") { _, _ ->
                    Toast.makeText(
                        this,
                        "Metode $metode berhasil dipilih",
                        Toast.LENGTH_LONG
                    ).show()
                }
                .setNegativeButton("Batal", null)
                .show()
        }
    }

    private fun formatRupiah(nominal: Int): String {
        return "Rp${String.format("%,d", nominal).replace(',', '.')}"
    }
}
