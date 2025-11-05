package dam.sami.miapp

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class ProfileActivity : AppCompatActivity() {
    private val tag = "ProfileActivity"

    companion object {
        const val EXTRA_USERNAME = "extra_username"
        const val EXTRA_EMAIL = "extra_email"
        const val EXTRA_AGE = "extra_age"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        try {
            enableEdgeToEdge()
            setContentView(R.layout.activity_profile)
            // Usar android.R.id.content para obtener la vista root y evitar dependencia de id específico
            val rootView = findViewById<View>(android.R.id.content)
            if (rootView != null) {
                ViewCompat.setOnApplyWindowInsetsListener(rootView) { v, insets ->
                    val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
                    v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
                    insets
                }
            } else {
                Log.w(tag, "rootView is null after setContentView")
            }

            // Leer extras pasados desde AuthActivity
            val username = intent?.getStringExtra(EXTRA_USERNAME).takeIf { !it.isNullOrEmpty() }
                ?: getString(R.string.profile_username_placeholder)
            val email = intent?.getStringExtra(EXTRA_EMAIL).takeIf { !it.isNullOrEmpty() }
                ?: getString(R.string.profile_email_value)
            val age = intent?.getIntExtra(EXTRA_AGE, -1) ?: -1

            // Asignar a las vistas
            val usernameView = findViewById<TextView>(R.id.profile_username)
            val emailView = findViewById<TextView>(R.id.profile_email)
            val ageView = findViewById<TextView>(R.id.profile_age)

            usernameView?.text = username
            emailView?.text = email
            ageView?.text = if (age > 0) age.toString() else getString(R.string.profile_age_value)

        } catch (t: Throwable) {
            // Atrapar cualquier fallo de inicialización y evitar crash directo
            Log.e(tag, "Error in onCreate: ", t)
            Toast.makeText(this, "Error al abrir el perfil", Toast.LENGTH_SHORT).show()
            finish()
            return
        }
    }

    // Botón "Cerrar sesión" en XML -> vuelve a MainActivity
    fun onLogoutClicked(view: View) {
        // pequeño feedback usando el parámetro view
        view.isEnabled = false
        view.postDelayed({ view.isEnabled = true }, 250)
        val intent = Intent(this, MainActivity::class.java)
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK)
        startActivity(intent)
        finish()
    }
}