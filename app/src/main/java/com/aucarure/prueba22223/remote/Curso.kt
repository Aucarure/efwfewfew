package com.aucarure.prueba22223.remote

data class Curso(
    val id: String, // Cambiado de Int a String
    val nombre: String,
    val docente: String,
    val creditos: Int,
    val ciclo: String
)