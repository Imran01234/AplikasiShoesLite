package com.uilover.project264.activities

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.uilover.project264.databinding.ActivitySplashBinding

class SplashActivity : AppCompatActivity() {
    private lateinit var binding: ActivitySplashBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivitySplashBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.startBtn.setOnClickListener {
            // Kode di bawah ini langsung mengarahkan ke LoginActivity
            // tanpa mengecek apakah user sudah login atau belum
            val intent = Intent(this, LoginActivity::class.java)
            startActivity(intent)

            // Menutup splash screen agar tidak bisa kembali lagi
            finish()
        }
    }
}
