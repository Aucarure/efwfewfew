package com.aucarure.prueba22223.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.aucarure.prueba22223.data.local.CursoEntity
import com.aucarure.prueba22223.repository.CursoRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class CursoViewModel(private val repository: CursoRepository) : ViewModel() {

    private val _cursos = MutableStateFlow<List<CursoEntity>>(emptyList())
    val cursos: StateFlow<List<CursoEntity>> = _cursos

    private val _mensaje = MutableStateFlow("")
    val mensaje: StateFlow<String> = _mensaje

    init {
        cargarCursos()
    }

    fun cargarCursos() {
        viewModelScope.launch {
            _cursos.value = repository.getCursosLocal()
        }
    }

    fun sincronizar() {
        viewModelScope.launch {
            try {
                repository.sincronizarCursos()
                _cursos.value = repository.getCursosLocal()
                _mensaje.value = "Sincronización exitosa"
            } catch (e: Exception) {
                _mensaje.value = "Error: ${e.message}"
            }
        }
    }
}