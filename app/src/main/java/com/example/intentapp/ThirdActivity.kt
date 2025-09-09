package com.example.intentapp

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import com.example.intentapp.databinding.ActivityThirdBinding

class ThirdActivity : AppCompatActivity() {

    private lateinit var binding: ActivityThirdBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityThirdBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val username = intent.getStringExtra("EXTRA_USERNAME")
        val email = intent.getStringExtra("EXTRA_EMAIL")
        val phone = intent.getStringExtra("EXTRA_PHONE")

        setupHomepageData(username, email, phone)
    }

    private fun setupHomepageData(username: String?, email: String?, phone: String?) {
        binding.tvHomepageUsername.text = username
        binding.tvHomepageEmail.text = email
        binding.tvHomepagePhone.text = phone
    }
}