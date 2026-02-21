package com.sriram.loginregistration

import android.os.Bundle
import android.util.Patterns
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.textfield.TextInputEditText
import com.google.android.material.textfield.TextInputLayout

class MainActivity : AppCompatActivity() {

    private lateinit var emailLayout: TextInputLayout
    private lateinit var passwordLayout: TextInputLayout
    private lateinit var confirmPasswordLayout: TextInputLayout

    private lateinit var etEmail: TextInputEditText
    private lateinit var etPassword: TextInputEditText
    private lateinit var etConfirmPassword: TextInputEditText

    private lateinit var btnLogin: Button
    private lateinit var btnRegister: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        initViews()
        setupClickListeners()
    }

    private fun initViews() {
        emailLayout = findViewById(R.id.emailLayout)
        passwordLayout = findViewById(R.id.passwordLayout)
        confirmPasswordLayout = findViewById(R.id.confirmPasswordLayout)

        etEmail = findViewById(R.id.etEmail)
        etPassword = findViewById(R.id.etPassword)
        etConfirmPassword = findViewById(R.id.etConfirmPassword)

        btnLogin = findViewById(R.id.btnLogin)
        btnRegister = findViewById(R.id.btnRegister)
    }

    private fun setupClickListeners() {

        btnLogin.setOnClickListener {
            if (validateLogin()) {
                Toast.makeText(this, "Login Successful", Toast.LENGTH_SHORT).show()
            }
        }

        btnRegister.setOnClickListener {
            if (validateRegistration()) {
                Toast.makeText(this, "Registration Successful", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun validateLogin(): Boolean {
        val email = etEmail.text.toString().trim()
        val password = etPassword.text.toString().trim()

        clearErrors()

        if (email.isEmpty()) {
            emailLayout.error = "Email is required"
            return false
        }

        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            emailLayout.error = "Enter a valid email"
            return false
        }

        if (password.isEmpty()) {
            passwordLayout.error = "Password is required"
            return false
        }

        if (password.length < 6) {
            passwordLayout.error = "Password must be at least 6 characters"
            return false
        }

        return true
    }

    private fun validateRegistration(): Boolean {
        val email = etEmail.text.toString().trim()
        val password = etPassword.text.toString().trim()
        val confirmPassword = etConfirmPassword.text.toString().trim()

        clearErrors()

        if (!validateLogin()) return false

        if (confirmPassword.isEmpty()) {
            confirmPasswordLayout.error = "Confirm your password"
            return false
        }

        if (password != confirmPassword) {
            confirmPasswordLayout.error = "Passwords do not match"
            return false
        }

        return true
    }

    private fun clearErrors() {
        emailLayout.error = null
        passwordLayout.error = null
        confirmPasswordLayout.error = null
    }
}