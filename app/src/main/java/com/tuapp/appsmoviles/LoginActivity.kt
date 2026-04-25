package com.tuapp.appsmoviles

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ProgressBar
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.gms.auth.api.signin.GoogleSignIn
import com.google.android.gms.auth.api.signin.GoogleSignInClient
import com.google.android.gms.auth.api.signin.GoogleSignInOptions
import com.google.android.gms.common.api.ApiException
import com.google.android.material.textfield.TextInputEditText
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.GoogleAuthProvider

class LoginActivity : AppCompatActivity() {

    // Variables principales
    private lateinit var auth: FirebaseAuth
    private lateinit var googleSignInClient: GoogleSignInClient
    private val RC_SIGN_IN = 100

    // Elementos del layout
    private lateinit var etEmail: TextInputEditText
    private lateinit var etPassword: TextInputEditText
    private lateinit var btnLogin: Button
    private lateinit var btnGoogle: Button
    private lateinit var tvRegistrar: TextView
    private lateinit var progressBar: ProgressBar

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        // Inicializar Firebase Auth
        auth = FirebaseAuth.getInstance()

        // Vincular elementos del layout
        etEmail = findViewById(R.id.etEmail)
        etPassword = findViewById(R.id.etPassword)
        btnLogin = findViewById(R.id.btnLogin)
        btnGoogle = findViewById(R.id.btnGoogle)
        tvRegistrar = findViewById(R.id.tvRegistrar)
        progressBar = findViewById(R.id.progressBar)

        // Configurar Google Sign-In
        val gso = GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN)
            .requestIdToken(getString(R.string.default_web_client_id))
            .requestEmail()
            .build()
        googleSignInClient = GoogleSignIn.getClient(this, gso)

        // --- BOTÓN LOGIN CON EMAIL ---
        btnLogin.setOnClickListener {
            val email = etEmail.text.toString().trim()
            val password = etPassword.text.toString().trim()

            // Validaciones básicas
            if (email.isEmpty()) {
                etEmail.error = "Ingresa tu correo"
                return@setOnClickListener
            }
            if (password.isEmpty()) {
                etPassword.error = "Ingresa tu contraseña"
                return@setOnClickListener
            }

            mostrarCarga(true)
            loginConEmail(email, password)
        }

        // --- BOTÓN LOGIN CON GOOGLE ---
        btnGoogle.setOnClickListener {
            mostrarCarga(true)
            val signInIntent = googleSignInClient.signInIntent
            startActivityForResult(signInIntent, RC_SIGN_IN)
        }

        // --- LINK REGISTRARSE ---
        tvRegistrar.setOnClickListener {
            Toast.makeText(this, "Función de registro próximamente", Toast.LENGTH_SHORT).show()
        }
    }

    // Login con email y contraseña
    private fun loginConEmail(email: String, password: String) {
        auth.signInWithEmailAndPassword(email, password)
            .addOnCompleteListener(this) { task ->
                mostrarCarga(false)
                if (task.isSuccessful) {
                    // Login exitoso → ir a MenuActivity
                    irAlMenu()
                } else {
                    // Login fallido → mostrar error
                    Toast.makeText(
                        this,
                        "Error: ${task.exception?.message}",
                        Toast.LENGTH_LONG
                    ).show()
                }
            }
    }

    // Resultado del selector de cuenta Google
    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == RC_SIGN_IN) {
            val task = GoogleSignIn.getSignedInAccountFromIntent(data)
            try {
                val account = task.getResult(ApiException::class.java)
                // Autenticar en Firebase con el token de Google
                firebaseAuthConGoogle(account.idToken!!)
            } catch (e: ApiException) {
                mostrarCarga(false)
                Toast.makeText(this, "Error Google: ${e.message}", Toast.LENGTH_LONG).show()
            }
        }
    }

    // Autenticar con Firebase usando credencial de Google
    private fun firebaseAuthConGoogle(idToken: String) {
        val credential = GoogleAuthProvider.getCredential(idToken, null)
        auth.signInWithCredential(credential)
            .addOnCompleteListener(this) { task ->
                mostrarCarga(false)
                if (task.isSuccessful) {
                    irAlMenu()
                } else {
                    Toast.makeText(
                        this,
                        "Error autenticación: ${task.exception?.message}",
                        Toast.LENGTH_LONG
                    ).show()
                }
            }
    }

    // Navegar a MenuActivity
    private fun irAlMenu() {
        val intent = Intent(this, MenuActivity::class.java)
        intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        startActivity(intent)
        finish()
    }

    // Mostrar u ocultar el indicador de carga
    private fun mostrarCarga(mostrar: Boolean) {
        progressBar.visibility = if (mostrar) View.VISIBLE else View.GONE
        btnLogin.isEnabled = !mostrar
        btnGoogle.isEnabled = !mostrar
    }

    // Si ya hay sesión activa, ir directo al menú
    override fun onStart() {
        super.onStart()
        if (auth.currentUser != null) {
            irAlMenu()
        }
    }
}