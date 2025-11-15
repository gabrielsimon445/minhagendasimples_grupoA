package com.example.minhaagendasimples.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.minhaagendasimples.data.model.Tarefa
import com.example.minhaagendasimples.databinding.ItemTaskBinding

class TaskAdapter(
    private val tarefas: List<Tarefa>,
    private val onClick: (Tarefa) -> Unit
) : RecyclerView.Adapter<TaskAdapter.ViewHolder>() {

    inner class ViewHolder(val binding: ItemTaskBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemTaskBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun getItemCount() = tarefas.size

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val tarefa = tarefas[position]
        with(holder.binding) {
            textDescricao.text = tarefa.descricao
            textData.text = "Entrega: ${tarefa.dataEntrega}"
            root.setOnClickListener { onClick(tarefa) }
        }
    }
}