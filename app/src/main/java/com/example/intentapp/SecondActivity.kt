package com.example.intentapp

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Toast
import com.example.intentapp.databinding.ActivitySecondBinding

class SecondActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySecondBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySecondBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupActionListeners()
    }

    private fun setupActionListeners() {
        binding.btnRegister.setOnClickListener {
            val username = binding.etUsernameRegister.text.toString()
            val email = binding.etEmailRegister.text.toString()
            val phone = binding.etPhoneRegister.text.toString()

            if (binding.cbTerms.isChecked) {
                val intent = Intent(this, MainActivity::class.java)

                intent.putExtra("EXTRA_USERNAME", username)
                intent.putExtra("EXTRA_EMAIL", email)
                intent.putExtra("EXTRA_PHONE", phone)

                startActivity(intent)
                finish()
            } else {
                Toast.makeText(this, "Anda harus menyetujui syarat dan ketentuan", Toast.LENGTH_SHORT).show()
            }
        }

        binding.tvLoginHere.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
            finish()
        }
    }
}