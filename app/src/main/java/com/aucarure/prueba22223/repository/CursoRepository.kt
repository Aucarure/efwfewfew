package com.aucarure.prueba22223.repository

import com.aucarure.prueba22223.data.local.CursoDao
import com.aucarure.prueba22223.data.local.CursoEntity
import com.aucarure.semana_13.data.remote.CursoApiService

class CursoRepository(
    private val dao: CursoDao,
    private val api: CursoApiService
) {
    suspend fun getCursosLocal(): List<CursoEntity> {
        return dao.getAll()
    }

    suspend fun sincronizarCursos() {
        dao.deleteAll()
        val cursos = api.getCursos()
        val entities = cursos.map {
            CursoEntity(
                id = it.id,
                nombre = it.nombre,
                docente = it.docente,
                creditos = it.creditos,
                ciclo = it.ciclo
            )
        }
        dao.insertAll(entities)
    }
}