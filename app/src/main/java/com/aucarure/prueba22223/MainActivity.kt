package com.aucarure.prueba22223

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.aucarure.prueba22223.data.local.AppDatabase
import com.aucarure.prueba22223.repository.CursoRepository
import com.aucarure.prueba22223.ui.screen.CursoScreen
import com.aucarure.prueba22223.ui.viewmodel.CursoViewModel
import com.aucarure.semana_13.data.remote.CursoApiService

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val database = AppDatabase.getDatabase(this)
        val api = CursoApiService.create()
        val repository = CursoRepository(database.cursoDao(), api)
        val viewModel = CursoViewModel(repository)

        setContent {
            CursoScreen(viewModel)
        }
    }
}