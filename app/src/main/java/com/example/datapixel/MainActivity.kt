package com.example.datapixel

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.bottomnavigation.BottomNavigationView

class MainActivity : AppCompatActivity() {

    private var robotEncendido = false // estado del robot

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Referencias del estado y botón
        val tvEstado = findViewById<TextView>(R.id.tvEstado)
        val btnEncender = findViewById<Button>(R.id.btnEncender)

        // Estado inicial del robot
        robotEncendido = savedInstanceState?.getBoolean("robotEncendido") ?: false
        actualizarEstado(tvEstado, btnEncender)

        // Acción del botón
        btnEncender.setOnClickListener {
            robotEncendido = !robotEncendido
            actualizarEstado(tvEstado, btnEncender)
        }

        // ------------------------------
        // NAVEGACIÓN INFERIOR
        // ------------------------------
        val bottomNav = findViewById<BottomNavigationView>(R.id.bottomNavigationView)
        bottomNav.selectedItemId = R.id.nav_home

        bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> true // ya estamos aquí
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
                R.id.nav_configuracion -> {
                    startActivity(Intent(this, ConfiguracionActivity::class.java))
                    overridePendingTransition(0, 0)
                    true
                }
                else -> false
            }
        }
    }

    // Actualiza texto y color del botón
    private fun actualizarEstado(tvEstado: TextView, btnEncender: Button) {
        if (robotEncendido) {
            tvEstado.text = "Estado: 🟢 Encendido"
            btnEncender.text = "🔌 Apagar Robot"
            btnEncender.setBackgroundColor(getColor(android.R.color.holo_red_light))
        } else {
            tvEstado.text = "Estado: ⚫ Apagado"
            btnEncender.text = "🔌 Encender Robot"
            btnEncender.setBackgroundColor(getColor(android.R.color.holo_green_light))
        }
    }

    // Guarda el estado si se gira la pantalla
    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putBoolean("robotEncendido", robotEncendido)
    }
}
