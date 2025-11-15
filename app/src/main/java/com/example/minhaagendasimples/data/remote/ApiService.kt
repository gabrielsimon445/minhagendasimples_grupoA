package com.example.minhaagendasimples.data.remote

import com.example.minhaagendasimples.data.model.Tarefa
import retrofit2.http.GET

interface ApiService {
    @GET("api/minhas_tarefas")
    suspend fun getTarefas(): List<Tarefa>
}