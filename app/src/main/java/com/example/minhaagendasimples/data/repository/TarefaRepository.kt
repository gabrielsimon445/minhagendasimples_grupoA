package com.example.minhaagendasimples.data.repository

import com.example.minhaagendasimples.data.model.Tarefa
import com.example.minhaagendasimples.data.remote.RetrofitClient

class TarefaRepository {
    suspend fun getTarefas(): List<Tarefa> {
        return RetrofitClient.instance.getTarefas()
    }
}