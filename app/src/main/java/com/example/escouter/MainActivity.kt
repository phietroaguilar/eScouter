package com.example.escouter

import android.os.Bundle
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.Spinner
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        //adicionar items do arquivo array para o spinner de estado

        val spinnerEstado = findViewById<Spinner>(R.id.spinnerEstado)
        val adapter = ArrayAdapter.createFromResource(
            this, R.array.estados_brasil,
            R.layout.item_spinner_selecionado
        )
        adapter.setDropDownViewResource(R.layout.item_spinner_dropdown)
        spinnerEstado.adapter = adapter

        //fazer com que o "Selecionar um estado não seja uma opção selecionavel"

        val estadosArray = resources.getStringArray(R.array.estados_brasil)
        val listaComHint = mutableListOf("Selecione um estado")
        listaComHint.addAll(estadosArray)

        val adapter2 = object : ArrayAdapter<String>(
            this, R.layout.item_spinner_selecionado, listaComHint
        ){
            override fun isEnabled(position: Int): Boolean {
                return position!=0
            }

            override fun getDropDownView(
                position: Int,
                convertView: View?,
                parent: ViewGroup
            ):  View {
                val view = super.getDropDownView(position, convertView, parent)
                as android.widget.TextView
                view.setTextColor(if (position==0) android.graphics.Color.GRAY
                else android.graphics.Color.BLACK)
                return view
            }
        }
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_item)
        spinnerEstado.adapter = adapter2


        //mesmas coisas com spinner de seleção de usuário

        val spinnerUsuario = findViewById<Spinner>(R.id.spinnerTipoUsuario)
        val adapterUsuario = ArrayAdapter.createFromResource(
            this, R.array.tipo_de_usuario,
            android.R.layout.simple_spinner_item
        )
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerUsuario.adapter = adapterUsuario

        val usuarioArray = resources.getStringArray(R.array.tipo_de_usuario)
        val listaComHint2 = mutableListOf("Selecione um Tipo de Usuário")
        listaComHint2.addAll(usuarioArray)

        val adapterUsuario2 = object : ArrayAdapter<String>(
            this, R.layout.item_spinner_selecionado, listaComHint2
        ){
            override fun isEnabled(position: Int): Boolean {
                return position!=0
            }

            override fun getDropDownView(
                position: Int,
                convertView: View?,
                parent: ViewGroup
            ):  View {
                val view = super.getDropDownView(position, convertView, parent)
                        as android.widget.TextView
                view.setTextColor(if (position==0) android.graphics.Color.GRAY
                else android.graphics.Color.BLACK)
                return view
            }
        }
        adapter.setDropDownViewResource(R.layout.item_spinner_dropdown)
        spinnerUsuario.adapter = adapterUsuario2


    }
}