package com.asep.posttest3


import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.asep.posttest3.databinding.ActivityMainBinding


class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.submitButton.setOnClickListener {
            val namaLengkap = binding.etFullName.text.toString().trim()
            val namaPengguna = binding.etUsername.text.toString().trim()
            val umur = binding.etAge.text.toString().trim()
            val email = binding.etEmail.text.toString().trim()
            val password = binding.etPassword.text.toString().trim()
            val konfirmasiPassword = binding.etConfirmPassword.text.toString().trim()

            val selectedGenderId = binding.genderGroup.checkedRadioButtonId
            val gender = when (selectedGenderId) {
                R.id.rbMale -> "Laki-laki"
                R.id.rbFemale -> "Perempuan"
                else -> ""
            }

            val emptyFields = mutableListOf<String>()
            if (namaLengkap.isEmpty()) emptyFields.add("Nama Lengkap")
            if (namaPengguna.isEmpty()) emptyFields.add("Nama Pengguna")
            if (umur.isEmpty()) emptyFields.add("Umur")
            if (email.isEmpty()) emptyFields.add("Email")
            if (gender.isEmpty()) emptyFields.add("Jenis Kelamin")
            if (password.isEmpty()) emptyFields.add("Password")
            if (konfirmasiPassword.isEmpty()) emptyFields.add("Konfirmasi Password")

            if (emptyFields.isNotEmpty()) {
                Toast.makeText(
                    this,
                    "Kolom belum diisi: ${emptyFields.joinToString(", ")}",
                    Toast.LENGTH_LONG
                ).show()
                return@setOnClickListener
            }

            if (password != konfirmasiPassword) {
                Toast.makeText(this, "Password dan konfirmasi tidak sama!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val intent = Intent(this, ResultActivity::class.java)
            intent.putExtra("Nama Lengkap", namaLengkap)
            intent.putExtra("Nama Pengguna", namaPengguna)
            intent.putExtra("Umur", umur)
            intent.putExtra("Email", email)
            intent.putExtra("Jenis Kelamin", gender)
            startActivity(intent)
        }
    }
}



