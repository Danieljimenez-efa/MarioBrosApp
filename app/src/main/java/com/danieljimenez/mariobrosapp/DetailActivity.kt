package com.danieljimenez.mariobrosapp

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class DetailActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        // Recibir el personaje seleccionado
        val personaje = intent.getSerializableExtra("char") as Character

        // Mostrar datos en la pantalla de detalle
        findViewById<android.widget.ImageView>(R.id.ivDetail).setImageResource(personaje.imageRes)
        findViewById<android.widget.TextView>(R.id.tvName).text = personaje.name
        findViewById<android.widget.TextView>(R.id.tvDesc).text = personaje.longDesc
        findViewById<android.widget.TextView>(R.id.tvAbilities).text = personaje.abilities

        // Toast del apartado G
        Toast.makeText(this, "Se ha seleccionado el personaje ${personaje.name}", Toast.LENGTH_LONG).show()
    }
}