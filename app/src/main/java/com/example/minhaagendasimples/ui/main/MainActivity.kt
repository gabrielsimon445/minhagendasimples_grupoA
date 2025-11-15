package com.example.minhaagendasimples.ui.main

import android.content.Intent
import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.minhaagendasimples.adapter.TaskAdapter
import com.example.minhaagendasimples.databinding.ActivityMainBinding
import com.example.minhaagendasimples.ui.detail.DetailActivity
import com.example.minhaagendasimples.viewmodel.TarefaViewModel
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val viewModel: TarefaViewModel by viewModels()
    private var datasComTarefas: Set<String> = emptySet()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.recyclerViewTarefas.layoutManager = LinearLayoutManager(this)

        binding.calendarView.setOnDateChangeListener { _, year, month, dayOfMonth ->
            val calendar = Calendar.getInstance()
            calendar.set(year, month, dayOfMonth, 0, 0, 0)
            val timestamp = calendar.timeInMillis
            viewModel.selecionarData(timestamp)
        }

        val hoje = Calendar.getInstance().timeInMillis
        viewModel.selecionarData(hoje)

        viewModel.carregarTarefas()

        viewModel.datasComTarefas.observe(this) { datas ->
            datasComTarefas = datas
            atualizarLegenda(datas)
        }

        viewModel.tarefasPorData.observe(this) { tarefas ->
            binding.recyclerViewTarefas.adapter = TaskAdapter(tarefas) { tarefa ->
                val intent = Intent(this, DetailActivity::class.java)
                intent.putExtra("tarefa", tarefa.descricao)
                intent.putExtra("data", tarefa.dataEntrega)
                intent.putExtra("status", tarefa.concluida)
                startActivity(intent)
            }
            val quantidade = tarefas.size
            binding.textViewTarefasDodia.text = "Tarefas do dia ($quantidade)"
        }

        viewModel.loading.observe(this) { isLoading ->
            binding.progressBar.visibility = if (isLoading) android.view.View.VISIBLE else android.view.View.GONE
        }
    }

    private fun atualizarLegenda(datas: Set<String>) {
        val diasOrdenados = datas.sorted().joinToString(", ") { data ->
            data.substring(5)
        }
        binding.textViewLegenda.text = if (diasOrdenados.isEmpty()) {
            "Sem tarefas marcadas"
        } else {
            "Dias com tarefas: $diasOrdenados"
        }
    }
}