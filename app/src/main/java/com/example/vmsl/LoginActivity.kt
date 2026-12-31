package com.example.vmsl

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.util.Patterns
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat

class LoginActivity : AppCompatActivity() {

    private lateinit var tabOwner: TextView
    private lateinit var tabGarage: TextView
    private lateinit var layoutGarageName: View
    private lateinit var etGarageName: EditText
    private lateinit var etEmail: EditText
    private lateinit var etPassword: EditText
    private lateinit var btnSignIn: Button
    private lateinit var tvForgot: TextView
    private lateinit var tvCreateAccount: TextView

    private var accountType = "owner"   // "owner" or "garage"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_login)

        // White status bar icons because the header is dark
        WindowCompat.getInsetsController(window, window.decorView)
            .isAppearanceLightStatusBars = false

        // Push the header below the status bar and content above the nav bar
        val root = findViewById<View>(R.id.root)
        val header = findViewById<View>(R.id.headerLayout)
        val headerTop = header.paddingTop
        val rootBottom = root.paddingBottom
        ViewCompat.setOnApplyWindowInsetsListener(root) { _, insets ->
            val bars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            header.setPadding(
                header.paddingLeft, headerTop + bars.top,
                header.paddingRight, header.paddingBottom
            )
            root.setPadding(
                root.paddingLeft, root.paddingTop,
                root.paddingRight, rootBottom + bars.bottom
            )
            insets
        }

        tabOwner = findViewById(R.id.tabOwner)
        tabGarage = findViewById(R.id.tabGarage)
        layoutGarageName = findViewById(R.id.layoutGarageName)
        etGarageName = findViewById(R.id.etGarageName)
        etEmail = findViewById(R.id.etEmail)
        etPassword = findViewById(R.id.etPassword)
        btnSignIn = findViewById(R.id.btnSignIn)
        tvForgot = findViewById(R.id.tvForgot)
        tvCreateAccount = findViewById(R.id.tvCreateAccount)

        selectTab("owner")
        tabOwner.setOnClickListener { selectTab("owner") }
        tabGarage.setOnClickListener { selectTab("garage") }

        btnSignIn.setOnClickListener { attemptLogin() }

        // Opens the Forgot password screen
        tvForgot.setOnClickListener {
            startActivity(Intent(this, ForgotPasswordActivity::class.java))
        }

        // Opens the Register screen
        tvCreateAccount.setOnClickListener {
            startActivity(Intent(this, RegisterActivity::class.java))
        }
    }

    private fun selectTab(type: String) {
        accountType = type
        val selected = R.drawable.bg_toggle_selected
        if (type == "owner") {
            tabOwner.setBackgroundResource(selected)
            tabOwner.setTextColor(Color.WHITE)
            tabGarage.background = null
            tabGarage.setTextColor(ContextCompat.getColor(this, R.color.al_text))
            layoutGarageName.visibility = View.GONE
        } else {
            tabGarage.setBackgroundResource(selected)
            tabGarage.setTextColor(Color.WHITE)
            tabOwner.background = null
            tabOwner.setTextColor(ContextCompat.getColor(this, R.color.al_text))
            layoutGarageName.visibility = View.VISIBLE
        }
    }

    private fun attemptLogin() {
        val garageName = etGarageName.text.toString().trim()
        val email = etEmail.text.toString().trim()
        val password = etPassword.text.toString()

        if (accountType == "garage" && garageName.isEmpty()) {
            etGarageName.error = "Garage name is required"
            etGarageName.requestFocus()
            return
        }
        if (email.isEmpty()) {
            etEmail.error = "Email is required"
            etEmail.requestFocus()
            return
        }
        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            etEmail.error = "Enter a valid email"
            etEmail.requestFocus()
            return
        }
        if (password.isEmpty()) {
            etPassword.error = "Password is required"
            etPassword.requestFocus()
            return
        }
        if (password.length < 6) {
            etPassword.error = "Password must be at least 6 characters"
            etPassword.requestFocus()
            return
        }

        // TODO: replace with real authentication (Firebase / API).
        val who = if (accountType == "garage") "garage \"$garageName\"" else "owner"
        Toast.makeText(this, "Signing in as $who...", Toast.LENGTH_SHORT).show()

        // After successful login, open the home screen:
        // val intent = Intent(this, MainActivity::class.java)
        // intent.putExtra("accountType", accountType)
        // intent.putExtra("garageName", garageName)
        // startActivity(intent)
        // finish()
    }
}