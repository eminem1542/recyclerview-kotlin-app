package com.example.recyclerviewapp

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        // 1. Creamos una lista simulada con datos de software y APIs
        val datosDePrueba = listOf(

            Component("Autenticación JWT", "Módulo de seguridad para manejo de tokens de acceso y sesiones.", "Backend"),
            Component("Notificaciones Push", "Servicio integrado para alertas en tiempo real nativas.", "Mobile"),
            Component("Conector KNIME", "API de extracción de datos optimizada para minería de procesos.", "Data Science"),
            Component("Módulo Balanceador", "Configuración de túneles Cloudflare y ruteo de carga.", "Infraestructura"),
            Component("Pasarela de Pagos", "Integración con SDK externo para transacciones con tarjeta.", "E-Commerce"),
            Component("PokeAPI Client", "Consumo de servicio REST público para visualización de entidades.", "Integraciones"),
            Component("Kotlin","Clase de Android","Sistemas")
        )

        // 2. Vinculamos el RecyclerView del XML
        val recyclerView = findViewById<RecyclerView>(R.id.recyclerViewComponentes)

        // 3. Le decimos que se comporte de forma lineal y vertical
        recyclerView.layoutManager = LinearLayoutManager(this)

        // 4. Inicializamos el adaptador pasándole nuestros datos y lo asignamos al RecyclerView
        val adapter = ComponenteAdapter(datosDePrueba)
        recyclerView.adapter = adapter

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}