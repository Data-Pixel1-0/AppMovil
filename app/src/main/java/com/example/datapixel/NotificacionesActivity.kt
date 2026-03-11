package com.example.datapixel

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.bottomnavigation.BottomNavigationView

class NotificacionesActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_notificaciones)

        val bottomNav = findViewById<BottomNavigationView>(R.id.bottomNavigationView)

        // 🔹 Marcar como activo "Notificaciones"
        bottomNav.selectedItemId = R.id.nav_notificaciones

        bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> {
                    startActivity(Intent(this, MainActivity::class.java))
                    true
                }
                R.id.nav_inventario -> {
                    startActivity(Intent(this, InventarioActivity::class.java))
                    true
                }
                R.id.nav_notificaciones -> true
                R.id.nav_configuracion -> {
                    startActivity(Intent(this, ConfiguracionActivity::class.java))
                    true
                }
                else -> false
            }
        }
    }
}
