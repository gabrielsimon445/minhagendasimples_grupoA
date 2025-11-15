package com.example.minhaagendasimples.data.model

data class Tarefa(
    val id: Int,
    val descricao: String,
    val dataEntrega: String,
    val concluida: Boolean
) {
    fun getDataFormatada(): String {
        return try {
            val partes = dataEntrega.split("-")
            if (partes.size == 3) {
                "${partes[2]}/${partes[1]}/${partes[0]}"  // dd/MM/yyyy
            } else {
                dataEntrega
            }
        } catch (e: Exception) {
            dataEntrega
        }
    }
}