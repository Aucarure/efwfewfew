package com.aucarure.prueba22223.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "cursos")
data class CursoEntity(
    @PrimaryKey val id: String,
    val nombre: String,
    val docente: String,
    val creditos: Int,
    val ciclo: String
)