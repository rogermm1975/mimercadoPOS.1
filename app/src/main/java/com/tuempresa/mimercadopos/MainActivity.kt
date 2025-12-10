package com.tuempresa.mimercadopos

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.widget.Toast
import com.tuempresa.mimercadopos.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnAddProduct.setOnClickListener {
            Toast.makeText(this, "Agregar producto - aún no implementado", Toast.LENGTH_SHORT).show()
        }

        binding.btnSales.setOnClickListener {
            Toast.makeText(this, "Ventas - aún no implementado", Toast.LENGTH_SHORT).show()
        }
    }
}
