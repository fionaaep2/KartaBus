
package com.example.kartabus

import android.os.Bundle
import android.content.Intent
import android.graphics.Color
import android.text.method.PasswordTransformationMethod
import android.text.method.HideReturnsTransformationMethod
import android.widget.*
import android.view.View
import androidx.appcompat.app.AppCompatActivity

class LoginActivity : AppCompatActivity() {

    private lateinit var etUsername: EditText
    private lateinit var etPassword: EditText
    private lateinit var btnShowPassword: TextView

    private var passwordVisible = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        // STATUS BAR BIRU, IKON PUTIH
        window.statusBarColor = Color.parseColor("#1557E8")
        window.decorView.systemUiVisibility = 0

        supportActionBar?.hide()

        etUsername = findViewById(R.id.etUsernameLogin)
        etPassword = findViewById(R.id.etPasswordLogin)
        btnShowPassword = findViewById(R.id.btnShowPasswordLogin)

        // Ambil username yang tersimpan dari proses pendaftaran
        val preferences = getSharedPreferences(
            "KartaBusPrefs",
            MODE_PRIVATE
        )

        val usernameTerdaftar = preferences.getString(
            "REGISTERED_USERNAME",
            ""
        )

        val usernameDariRegister = intent.getStringExtra("USERNAME")

        // Isi otomatis kolom username
        val usernameOtomatis =
            usernameDariRegister?.takeIf { it.isNotBlank() }
                ?: usernameTerdaftar.orEmpty()

        if (usernameOtomatis.isNotEmpty()) {
            etUsername.setText(usernameOtomatis)
            etPassword.requestFocus()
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

        // Tombol Masuk
        findViewById<Button>(R.id.btnLogin).setOnClickListener {
            prosesLogin()
        }

        // Menu Daftar
        findViewById<TextView>(R.id.tvDaftar).setOnClickListener {
            startActivity(
                Intent(this, RegisterActivity::class.java)
            )
        }

        // Lupa Password
        findViewById<TextView>(R.id.tvLupaPassword).setOnClickListener {
            Toast.makeText(
                this,
                "Fitur lupa password akan dibuat selanjutnya",
                Toast.LENGTH_SHORT
            ).show()
        }

        // Google Sign-In sementara
        findViewById<View>(R.id.btnGoogle).setOnClickListener {
            Toast.makeText(
                this,
                "Google Sign-In akan dihubungkan selanjutnya",
                Toast.LENGTH_SHORT
            ).show()
        }
    }

    // Proses Login
    private fun prosesLogin() {

        val username = etUsername.text.toString().trim()
        val password = etPassword.text.toString()

        when {
            username.isEmpty() -> {
                etUsername.error = "Username wajib diisi"
                etUsername.requestFocus()
            }

            password.isEmpty() -> {
                etPassword.error = "Password wajib diisi"
                etPassword.requestFocus()
            }

            else -> {

                // Simpan identitas pengguna yang login
                val preferences = getSharedPreferences(
                    "KartaBusPrefs",
                    MODE_PRIVATE
                )

                preferences.edit()
                    .putString("USER_IDENTIFIER", username)
                    .apply()

                // Masuk ke halaman Home
                val intent = Intent(
                    this@LoginActivity,
                    MainActivity::class.java
                )

                intent.putExtra("USERNAME", username)

                startActivity(intent)
                finish()
            }
        }
    }
}
