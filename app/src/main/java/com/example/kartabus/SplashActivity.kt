package com.example.kartabus

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.appcompat.app.AppCompatActivity

class SplashActivity : AppCompatActivity() {

    private val handler = Handler(Looper.getMainLooper())

    private val splashRunnable = Runnable {
        val intent = Intent(this, RegisterActivity::class.java)
        startActivity(intent)
        finish()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        supportActionBar?.hide()

        window.statusBarColor = android.graphics.Color.rgb(40, 104, 199)
        window.navigationBarColor = android.graphics.Color.rgb(40, 104, 199)

        setContentView(R.layout.activity_splash)

        // Pindah ke Register setelah 5 detik
        handler.postDelayed(splashRunnable, 2000)    }

    override fun onDestroy() {
        handler.removeCallbacks(splashRunnable)
        super.onDestroy()
    }
}
