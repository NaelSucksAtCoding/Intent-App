package com.example.intentapp

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.intentapp.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    private var registeredUsername: String? = null
    private var registeredEmail: String? = null
    private var registeredPhone: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        registeredUsername = intent.getStringExtra("EXTRA_USERNAME")
        registeredEmail = intent.getStringExtra("EXTRA_EMAIL")
        registeredPhone = intent.getStringExtra("EXTRA_PHONE")

        binding.etUsername.setText(registeredUsername)

        setupActionListeners()
    }

    private fun setupActionListeners() {
        binding.btnLogin.setOnClickListener {
            val username = binding.etUsername.text.toString()

            if (username == registeredUsername && registeredUsername != null) {
                val intent = Intent(this, ThirdActivity::class.java)

                intent.putExtra("EXTRA_USERNAME", registeredUsername)
                intent.putExtra("EXTRA_EMAIL", registeredEmail)
                intent.putExtra("EXTRA_PHONE", registeredPhone)

                startActivity(intent)
                finish()
            } else {
                Toast.makeText(this, "Username tidak ditemukan atau belum register!", Toast.LENGTH_SHORT).show()
            }
        }

        binding.tvRegister.setOnClickListener {
            val intent = Intent(this, SecondActivity::class.java)
            startActivity(intent)
        }

        binding.cbRememberMe.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                Toast.makeText(this, "Remember Me: Dicentang", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Remember Me: Dihilangkan", Toast.LENGTH_SHORT).show()
            }
        }

        binding.tvForgotPassword.setOnClickListener {
            Toast.makeText(this, "Passwordnya kok lupa sih?", Toast.LENGTH_SHORT).show()
        }
    }
}