package com.example.minhaagendasimples.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.minhaagendasimples.data.model.Tarefa
import com.example.minhaagendasimples.data.repository.TarefaRepository
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Locale

class TarefaViewModel : ViewModel() {

    private val repository = TarefaRepository()
    private val _tarefas = MutableLiveData<List<Tarefa>>()
    private val _tarefasPorData = MutableLiveData<List<Tarefa>>()
    val tarefasPorData: LiveData<List<Tarefa>> = _tarefasPorData
    private val _dataSelecionada = MutableLiveData<String>()
    private val _loading = MutableLiveData<Boolean>()
    val loading: LiveData<Boolean> = _loading
    private val _datasComTarefas = MutableLiveData<Set<String>>()
    val datasComTarefas: LiveData<Set<String>> = _datasComTarefas

    fun carregarTarefas() {
        viewModelScope.launch {
            _loading.value = true
            try {
                val resultado = repository.getTarefas()
                _tarefas.value = resultado
                // Extrair datas únicas com tarefas
                val datas = resultado.map { it.dataEntrega }.toSet()
                _datasComTarefas.value = datas
                android.util.Log.d("TAREFAS_API", "Tarefas recebidas: ${resultado.size}")
            } catch (e: Exception) {
                android.util.Log.e("TAREFAS_API", "Erro ao carregar tarefas", e)
            } finally {
                _loading.value = false
            }
        }
    }

    fun selecionarData(timestamp: Long) {
        val dataString = converterTimestampParaString(timestamp)
        _dataSelecionada.value = dataString
        filtrarTarefasPorData(dataString)
    }

    private fun converterTimestampParaString(timestamp: Long): String {
        val sdf = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
        return sdf.format(timestamp)
    }

    private fun filtrarTarefasPorData(dataString: String) {
        val todasAsTarefas = _tarefas.value ?: emptyList()

        _tarefasPorData.value = todasAsTarefas.filter { tarefa ->
            tarefa.dataEntrega == dataString
        }
    }
}