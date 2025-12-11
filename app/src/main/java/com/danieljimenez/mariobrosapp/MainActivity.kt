package com.danieljimenez.mariobrosapp

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.android.material.snackbar.Snackbar

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        setupRecyclerView()

        Snackbar.make(findViewById(R.id.rvCharacters), "¡Bienvenidos al mundo de Mario!", Snackbar.LENGTH_LONG).show()
    }

    private fun setupRecyclerView() {
        val personajes = listOf(
            Character(1, "Mario", "Héroe del Reino", "El plomero más valiente.", "Salta alto · Bola de fuego", R.drawable.mario),
            Character(2, "Luigi", "Hermano de Mario", "El hermano alto y tímido.", "Salta más alto", R.drawable.luigi),
            Character(3, "Peach", "Princesa", "La princesa del Reino Champiñón.", "Flota · Sombrilla", R.drawable.peach),
            Character(4, "Toad", "Sirviente leal", "El pequeño champiñón.", "Corre rápido", R.drawable.toad)
        )

        findViewById<androidx.recyclerview.widget.RecyclerView>(R.id.rvCharacters).apply {
            layoutManager = LinearLayoutManager(this@MainActivity)
            adapter = CharacterAdapter(personajes) {
                val i = Intent(this@MainActivity, DetailActivity::class.java)
                i.putExtra("char", it)
                startActivity(i)
            }
        }
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.menu_main, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        if (item.itemId == R.id.action_about) {
            AlertDialog.Builder(this)
                .setTitle("Acerca de...")
                .setMessage("Aplicación desarrollada por DANIEL JIMÉNEZ\nVersión 1.0")
                .setIcon(R.mipmap.ic_launcher)
                .setPositiveButton("OK", null)
                .show()
            return true
        }
        return super.onOptionsItemSelected(item)
    }
}
