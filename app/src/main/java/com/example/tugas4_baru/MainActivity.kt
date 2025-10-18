package com.example.tugas4_baru

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.content.Intent
import android.widget.ImageView
import android.widget.Toast
import com.google.android.material.floatingactionbutton.FloatingActionButton

class MainActivity : AppCompatActivity() {

    private fun displayToast(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show() // :contentReference[oaicite:8]{index=8}
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        findViewById<ImageView>(R.id.donut).setOnClickListener {
            displayToast(getString(R.string.donut_order_message))
        }
        findViewById<ImageView>(R.id.ice_cream).setOnClickListener {
            displayToast(getString(R.string.ice_cream_order_message))
        }
        findViewById<ImageView>(R.id.froyo).setOnClickListener {
            displayToast(getString(R.string.froyo_order_message))
        } // (klik gambar = Toast; ini inti Modul 1) :contentReference[oaicite:9]{index=9}

        findViewById<FloatingActionButton>(R.id.fab).setOnClickListener {
            startActivity(Intent(this, OrderActivity::class.java)) // FAB -> OrderActivity
        } // sesuai instruksi modul mengganti aksi default menjadi Intent. :contentReference[oaicite:10]{index=10}
    }
}