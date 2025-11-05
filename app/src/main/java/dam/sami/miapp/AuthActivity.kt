package dam.sami.miapp

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import kotlin.random.Random

class AuthActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_auth)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.auth_root)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    // Botón "Acceder" en XML; abre ProfileActivity
    fun onAccessClicked(view: View) {
        // pequeño feedback
        view.isEnabled = false
        view.postDelayed({ view.isEnabled = true }, 250)

        // Recoger datos del formulario
        val usernameInput = findViewById<EditText>(R.id.et_username)
        val emailInput = findViewById<EditText>(R.id.et_email)
        val username = usernameInput?.text?.toString()?.trim().orEmpty()
        val email = emailInput?.text?.toString()?.trim().orEmpty()

        // Generar edad aleatoria entre 18 y 90 (inclusive)
        val age = Random.nextInt(18, 91)

        // Crear intent y pasar extras
        val intent = Intent(this, ProfileActivity::class.java)
        intent.putExtra(ProfileActivity.EXTRA_USERNAME, username)
        intent.putExtra(ProfileActivity.EXTRA_EMAIL, email)
        intent.putExtra(ProfileActivity.EXTRA_AGE, age)
        startActivity(intent)
    }

    // Enlace "He olvidado mi contraseña"
    fun onForgotPasswordClicked(view: View) {
        // small feedback
        view.isEnabled = false
        view.postDelayed({ view.isEnabled = true }, 250)
        Toast.makeText(this, getString(R.string.forgot_password_toast), Toast.LENGTH_SHORT).show()
    }

    // Enlace "¿No tienes cuenta? Regístrate aquí"
    fun onRegisterHereClicked(view: View) {
        // small feedback
        view.isEnabled = false
        view.postDelayed({ view.isEnabled = true }, 250)
        Toast.makeText(this, getString(R.string.register_link_toast), Toast.LENGTH_SHORT).show()
    }
}