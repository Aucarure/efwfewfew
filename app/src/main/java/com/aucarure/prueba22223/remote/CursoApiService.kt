package com.aucarure.semana_13.data.remote

import com.aucarure.prueba22223.remote.Curso
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET

interface CursoApiService {
    @GET("tecsup") // Cambia esto - solo la última parte de la ruta
    suspend fun getCursos(): List<Curso>

    companion object {
        private const val BASE_URL = "https://6914b3ce3746c71fe04951f6.mockapi.io/tecsup/api/"

        fun create(): CursoApiService {
            return Retrofit.Builder()
                .baseUrl(BASE_URL)
                .addConverterFactory(GsonConverterFactory.create())
                .build()
                .create(CursoApiService::class.java)
        }
    }
}