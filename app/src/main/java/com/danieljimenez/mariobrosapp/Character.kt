package com.danieljimenez.mariobrosapp

import java.io.Serializable

data class Character(
    val id: Int,
    val name: String,
    val shortDesc: String,
    val longDesc: String,
    val abilities: String,
    val imageRes: Int
) : Serializable