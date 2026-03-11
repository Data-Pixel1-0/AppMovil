package com.example.datapixel

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.bottomnavigation.BottomNavigationView

class InventarioActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_inventario)

        val btnEscanear = findViewById<Button>(R.id.btnEscanear)
        btnEscanear.setOnClickListener {
            // Acción de escanear producto
        }

        val bottomNav = findViewById<BottomNavigationView>(R.id.bottomNavigationView)

        // 🔹 Marcar como activo "Inventario"
        bottomNav.selectedItemId = R.id.nav_inventario

        bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> {
                    startActivity(Intent(this, MainActivity::class.java))
                    true
                }
                R.id.nav_inventario -> true
                R.id.nav_notificaciones -> {
                    startActivity(Intent(this, NotificacionesActivity::class.java))
                    true
                }
                R.id.nav_configuracion -> {
                    startActivity(Intent(this, ConfiguracionActivity::class.java))
                    true
                }
                else -> false
            }
        }
    }
}
