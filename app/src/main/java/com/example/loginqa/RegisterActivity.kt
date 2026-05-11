package com.example.loginqa

import android.content.Intent
import android.os.Bundle
import android.view.WindowManager
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class RegisterActivity : AppCompatActivity() {

    private lateinit var databaseHelper: DatabaseHelper

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        /*window.setFlags(
            WindowManager.LayoutParams.FLAG_SECURE,
            WindowManager.LayoutParams.FLAG_SECURE
        )


         */
        setContentView(R.layout.activity_register)

        databaseHelper = DatabaseHelper(this)

        val emailEditText =
            findViewById<EditText>(R.id.registerEmail)

        val passwordEditText =
            findViewById<EditText>(R.id.registerPassword)

        val registerButton =
            findViewById<Button>(R.id.registerButton)

        registerButton.setOnClickListener {

            val email =
                emailEditText.text.toString().trim()

            val password =
                passwordEditText.text.toString().trim()

            if (
                email.length >= 6
                &&
                password.length >= 6
            ) {

                val isRegistered =
                    databaseHelper.registerUser(
                        email,
                        password
                    )

                if (isRegistered) {

                    Toast.makeText(
                        this,
                        "Cuenta creada",
                        Toast.LENGTH_SHORT
                    ).show()

                    startActivity(
                        Intent(
                            this,
                            MainActivity::class.java
                        )
                    )

                    finish()

                } else {

                    Toast.makeText(
                        this,
                        "El usuario ya existe",
                        Toast.LENGTH_SHORT
                    ).show()
                }

            } else {

                Toast.makeText(
                    this,
                    "Mínimo 6 caracteres",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }
}