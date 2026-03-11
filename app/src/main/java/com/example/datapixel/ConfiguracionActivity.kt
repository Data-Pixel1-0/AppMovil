package com.example.datapixel

import android.content.Intent
import android.os.Bundle
import android.widget.LinearLayout
import com.google.android.material.bottomnavigation.BottomNavigationView
import androidx.appcompat.app.AppCompatActivity

class ConfiguracionActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_configuracion)

        // BottomNavigation funcionando correctamente
        val bottomNav = findViewById<BottomNavigationView>(R.id.bottomNavigationView)
        bottomNav.selectedItemId = R.id.nav_configuracion

        bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> {
                    startActivity(Intent(this, MainActivity::class.java))
                    overridePendingTransition(0, 0)
                    true
                }
                R.id.nav_inventario -> {
                    startActivity(Intent(this, InventarioActivity::class.java))
                    overridePendingTransition(0, 0)
                    true
                }
                R.id.nav_notificaciones -> {
                    startActivity(Intent(this, NotificacionesActivity::class.java))
                    overridePendingTransition(0, 0)
                    true
                }
                R.id.nav_configuracion -> true
                else -> false
            }
        }

        // Botones o secciones (Usuarios, Conexión, Actualizar)
        val btnUsuarios = findViewById<LinearLayout>(R.id.btnUsuarios)
        val btnConexion = findViewById<LinearLayout>(R.id.btnConexion)
        val btnActualizar = findViewById<LinearLayout>(R.id.btnActualizar)

        btnUsuarios.setOnClickListener {
            // Acción para "Usuarios y Roles"
        }

        btnConexion.setOnClickListener {
            // Acción para "Conexión WiFi/Bluetooth"
        }

        btnActualizar.setOnClickListener {
            // Acción para "Actualizar Software"
        }
    }
}
