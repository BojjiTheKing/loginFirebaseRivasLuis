package com.rivasluis.practicaautenticacionrivasl

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth
import com.google.firebase.Firebase

class SignInActivity : AppCompatActivity() {
    private lateinit var auth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        auth = Firebase.auth
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_sign_in)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.layoutSignIn)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val email = findViewById<EditText>(R.id.etrEmail)
        val password = findViewById<EditText>(R.id.etrPassword)
        val confirmPassword = findViewById<EditText>(R.id.etrConfirmPassword)
        val errorTv = findViewById<TextView>(R.id.tvrError)
        val button = findViewById<Button>(R.id.btnRegister)

        errorTv.visibility = View.INVISIBLE

        button.setOnClickListener {
            when {
                email.text.isEmpty() || password.text.isEmpty() || confirmPassword.text.isEmpty() -> {
                    errorTv.text = "Todos los campos deben de ser llenados"
                    errorTv.visibility = View.VISIBLE
                }
                password.text.toString() != confirmPassword.text.toString() -> {
                    errorTv.text = "Las contraseñas no coinciden"
                    errorTv.visibility = View.VISIBLE
                }
                else -> {
                    errorTv.visibility = View.INVISIBLE
                    signIn(email.text.toString(), password.text.toString())
                }
            }
        }
    }

    private fun signIn(email: String, password: String) {
        Log.d("INFO", "email: $email, password: $password")
        auth.createUserWithEmailAndPassword(email, password)
            .addOnCompleteListener(this) { task ->
                if (task.isSuccessful) {
                    Log.d("INFO", "Usuario registrado correctamente")
                    Toast.makeText(this, "Usuario registrado correctamente", Toast.LENGTH_SHORT).show()

                    // ✅ Ir al LoginActivity tras registrarse
                    val intent = Intent(this, LoginActivity::class.java)
                    intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                    startActivity(intent)
                } else {
                    Log.w("ERROR", "Error al registrar usuario", task.exception)
                    Toast.makeText(this, "El registro falló: ${task.exception?.message}", Toast.LENGTH_LONG).show()
                }
            }
    }
}
