package com.lorenzocalifano.shieldup

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.lorenzocalifano.shieldup.databinding.ActivityLoginBinding

class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Al clic su Accedi, vai alla MainActivity
        binding.btnAccedi.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
            finish() // Chiude la LoginActivity così non si torna indietro col tasto back
        }

        // Al clic su Registrati (per ora fa la stessa cosa o potresti aggiungere logica)
        binding.btnRegistrati.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
            finish()
        }
    }
}