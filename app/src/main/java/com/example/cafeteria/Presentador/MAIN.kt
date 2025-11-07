package com.example.cafeteria.Presentador
import com.example.cafeteria.Contratro.ContratoCadeteria
import com.example.cafeteria.Vista.MainActivity
import com.example.cafeteria.Modelo.ModeloCafe
import com.example.cafeteria.Modelo.VariedadDeCafe
class MAIN  (private val vista: ContratoCadeteria.Vista):  ContratoCadeteria.Presentador{
    private val modelo = ModeloCafe();
    private var listaCafes = emptyList<VariedadDeCafe>();
    override fun cargarCafes() {
        listaCafes = modelo.obtenerVariedadesDeCafe();
        val nombres = listaCafes.map {it.nombre};
        vista.showCafes(nombres);
    }

    override fun verDetallesSeleccionados(posicion: Int)
    {
        if(posicion in listaCafes.indices)
        {
            val cafeSeleccionado = listaCafes[posicion];
            vista.browseDetails(cafeSeleccionado.id);
        }
    }
}