package com.example.inventoryapp

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class ListActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_list)

        val rv = findViewById<RecyclerView>(R.id.rvBarang)
        rv.layoutManager = LinearLayoutManager(this)

        val data = listOf(
            Barang(1, "Laptop", "Laptop ASUS untuk coding"),
            Barang(2, "Mouse", "Mouse wireless Logitech"),
            Barang(3, "Keyboard", "Keyboard mechanical RGB"),
            Barang(4, "Monitor", "Monitor 24 inch Full HD"),
            Barang(5, "Flashdisk", "Flashdisk 64GB")
        )

        val adapter = BarangAdapter(data)
        rv.adapter = adapter
    }
}