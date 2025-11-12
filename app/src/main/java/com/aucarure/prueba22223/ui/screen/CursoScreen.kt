package com.aucarure.prueba22223.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.aucarure.prueba22223.data.local.CursoEntity
import com.aucarure.prueba22223.ui.viewmodel.CursoViewModel

@Composable
fun CursoScreen(viewModel: CursoViewModel) {
    val cursos = viewModel.cursos.collectAsState()
    val mensaje = viewModel.mensaje.collectAsState()

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("Cursos TECSUP", style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(8.dp))

        Button(onClick = { viewModel.sincronizar() }) {
            Text("Sincronizar")
        }

        if (mensaje.value.isNotEmpty()) {
            Text(mensaje.value, color = MaterialTheme.colorScheme.primary)
        }

        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn {
            items(cursos.value) { curso ->
                CursoItem(curso)
            }
        }
    }
}

@Composable
fun CursoItem(curso: CursoEntity) {
    Card(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(curso.nombre, style = MaterialTheme.typography.titleMedium)
            Text("Docente: ${curso.docente}")
            Text("Créditos: ${curso.creditos} - Ciclo: ${curso.ciclo}")
        }
    }
}