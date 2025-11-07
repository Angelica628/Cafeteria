package com.example.cafeteria.Vista

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.Spinner
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.cafeteria.Contratro.ContratoCadeteria
import com.example.cafeteria.Presentador.MAIN
import com.example.cafeteria.R

class MainActivity : AppCompatActivity() , ContratoCadeteria.Vista{
    private lateinit var spnCafes: Spinner;
    private lateinit var btnVerDetalles: Button;
    private lateinit var presentador: ContratoCadeteria.Presentador;
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        presentador = MAIN(this)
        presentador.cargarCafes()
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    override fun showCafes(nombres: List<String>) {
        val adaptador = ArrayAdapter(this, android.R.layout.simple_gallery_item, nombres);
        adaptador.setDropDownViewResource(android.R.layout.simple_gallery_item);
        spnCafes.adapter = adaptador;
    }

    override fun browseDetails(idCafeteria: Int) {
        val intent = Intent(this, DetallesViewActivity::class.java)
        intent.putExtra("idCafe", idCafeteria)
        startActivity(intent);
    }
}