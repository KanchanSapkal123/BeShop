package com.example.ecommerce.activities.signup

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.ecommerce.activities.signup.LoginActivity
import com.example.ecommerce.databinding.ActivitySignupBinding
import com.google.firebase.database.FirebaseDatabase

class SignupActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySignupBinding
    private val database = FirebaseDatabase.getInstance().reference

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySignupBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnContinue.setOnClickListener {
            val name = binding.etName.text.toString().trim()
            val mobile = binding.etMobile.text.toString().trim()
            val password = binding.etPassword.text.toString().trim()

            if (name.isEmpty() || mobile.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            saveUserToDatabase(name, mobile, password)
        }
    }

    private fun saveUserToDatabase(name: String, mobile: String, password: String) {

        val userMap = HashMap<String, Any>()
        userMap["name"] = name
        userMap["mobile"] = mobile
        userMap["password"] = password

        database.child("users").child(mobile)
            .setValue(userMap)
            .addOnSuccessListener {
                Toast.makeText(this, "Signup Successful!", Toast.LENGTH_LONG).show()

                startActivity(Intent(this, LoginActivity::class.java))
                finish()
            }
            .addOnFailureListener { error ->
                Toast.makeText(this, "Error: ${error.message}", Toast.LENGTH_LONG).show()
            }
    }
}