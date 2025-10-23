package com.asep.posttest3

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.asep.posttest3.databinding.ActivityResultBinding


class ResultActivity : AppCompatActivity() {
    private lateinit var binding: ActivityResultBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityResultBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val namaLengkap = intent.getStringExtra("Nama Lengkap")
        binding.tvFullname.text = namaLengkap
        val namaPengguna = intent.getStringExtra("Nama Pengguna")
        binding.tvUsername.text = namaPengguna
        val umur = intent.getStringExtra("Umur")
        binding.tvAge.text = umur
        val email = intent.getStringExtra("Email")
        binding.tvEmail.text = email
        val jenisKelamin = intent.getStringExtra("Jenis Kelamin")
        binding.tvGender.text = jenisKelamin

    }
}