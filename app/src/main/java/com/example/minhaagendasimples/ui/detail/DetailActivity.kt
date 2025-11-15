package com.example.minhaagendasimples.ui.detail

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.minhaagendasimples.databinding.ActivityDetailBinding

class DetailActivity : AppCompatActivity() {
    private lateinit var binding: ActivityDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val descricao = intent.getStringExtra("tarefa")
        val data = intent.getStringExtra("data")
        val status = intent.getBooleanExtra("status", false)

        binding.textDescricaoDetalhe.text = descricao
        binding.textDataDetalhe.text = "Data de entrega: $data"
        binding.textStatusDetalhe.text = if (status) "Status: Concluída ✅" else "Status: Pendente ⏳"
    }
}