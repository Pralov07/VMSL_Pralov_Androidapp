package com.example.vmsl

import android.os.Bundle
import android.util.Patterns
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat

class ForgotPasswordActivity : AppCompatActivity() {

    private lateinit var etEmail: EditText
    private lateinit var btnSendCode: Button
    private lateinit var tvBackToSignIn: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_forgot_password)

        // White status bar icons because the header is dark
        WindowCompat.getInsetsController(window, window.decorView)
            .isAppearanceLightStatusBars = false

        // Keep the header below the status bar and content above the nav bar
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

        etEmail = findViewById(R.id.etEmail)
        btnSendCode = findViewById(R.id.btnSendCode)
        tvBackToSignIn = findViewById(R.id.tvBackToSignIn)

        btnSendCode.setOnClickListener { sendResetCode() }

        // Go back to the login screen
        tvBackToSignIn.setOnClickListener { finish() }
    }

    private fun sendResetCode() {
        val email = etEmail.text.toString().trim()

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

        // TODO: call your backend / Firebase to send the reset code to this email.
        Toast.makeText(this, "Reset code sent to $email", Toast.LENGTH_LONG).show()

        // Later: open a "Enter code" screen and pass the email along
        // val intent = Intent(this, VerifyCodeActivity::class.java)
        // intent.putExtra("email", email)
        // startActivity(intent)
    }
}