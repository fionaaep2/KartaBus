
package com.example.kartabus

import android.os.Bundle
import android.content.Intent
import android.graphics.Color
import android.view.View
import android.text.method.PasswordTransformationMethod
import android.text.method.HideReturnsTransformationMethod
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class RegisterActivity : AppCompatActivity() {

    private lateinit var etNama: EditText
    private lateinit var etUsername: EditText
    private lateinit var etNomor: EditText
    private lateinit var etPassword: EditText
    private lateinit var btnShowPassword: TextView

    private var passwordVisible = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)

        // STATUS BAR BIRU, IKON PUTIH
        window.statusBarColor = Color.parseColor("#1557E8")
        window.decorView.systemUiVisibility = 0

        supportActionBar?.hide()

        etNama = findViewById(R.id.etNama)
        etUsername = findViewById(R.id.etUsername)
        etNomor = findViewById(R.id.etNomor)
        etPassword = findViewById(R.id.etPassword)
        btnShowPassword = findViewById(R.id.btnShowPassword)

        // Tombol Daftar
        findViewById<Button>(R.id.btnDaftar).setOnClickListener {
            validasiPendaftaran()
        }

        // Tampilkan atau sembunyikan password
        btnShowPassword.setOnClickListener {
            passwordVisible = !passwordVisible

            etPassword.transformationMethod =
                if (passwordVisible) {
                    HideReturnsTransformationMethod.getInstance()
                } else {
                    PasswordTransformationMethod.getInstance()
                }

            btnShowPassword.text =
                if (passwordVisible) "Sembunyikan" else "Lihat"

            etPassword.setSelection(etPassword.text.length)
        }

        // Tombol Masuk Sekarang
        findViewById<TextView>(R.id.tvMasuk).setOnClickListener {
            bukaHalamanLogin()
        }
    }

    private fun validasiPendaftaran() {

        val nama = etNama.text.toString().trim()
        val username = etUsername.text.toString().trim()
        val nomor = etNomor.text.toString().trim()
        val password = etPassword.text.toString()

        when {

            nama.length < 3 -> {
                etNama.error = "Nama minimal 3 karakter"
                etNama.requestFocus()
            }

            !username.matches(Regex("^[a-zA-Z0-9_]{4,20}$")) -> {
                etUsername.error = "Username harus 4-20 karakter"
                etUsername.requestFocus()
            }

            !nomor.matches(Regex("^08[0-9]{8,11}$")) -> {
                etNomor.error =
                    "Nomor harus diawali 08 dan berisi 10-13 digit"
                etNomor.requestFocus()
            }

            password.length < 8 -> {
                etPassword.error = "Password minimal 8 karakter"
                etPassword.requestFocus()
            }

            !password.any { it.isUpperCase() } -> {
                etPassword.error = "Password harus memiliki huruf besar"
                etPassword.requestFocus()
            }

            !password.any { it.isLowerCase() } -> {
                etPassword.error = "Password harus memiliki huruf kecil"
                etPassword.requestFocus()
            }

            !password.any { it.isDigit() } -> {
                etPassword.error = "Password harus memiliki angka"
                etPassword.requestFocus()
            }

            else -> {

                // Simpan data profil pengguna
                val preferences = getSharedPreferences(
                    "KartaBusPrefs",
                    MODE_PRIVATE
                )

                preferences.edit()
                    .putString("REGISTERED_NAME", nama)
                    .putString("REGISTERED_USERNAME", username)
                    .putString("REGISTERED_PHONE", nomor)
                    .apply()

                Toast.makeText(
                    this,
                    "Pendaftaran berhasil!",
                    Toast.LENGTH_SHORT
                ).show()

                // Pindah ke halaman Login
                val intent = Intent(this, LoginActivity::class.java)
                intent.putExtra("USERNAME", username)
                startActivity(intent)
                finish()
            }
        }
    }

    private fun bukaHalamanLogin() {
        startActivity(
            Intent(this, LoginActivity::class.java)
        )
    }
}
