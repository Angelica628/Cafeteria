package com.example.cafeteria.Contratro

interface ContratoCadeteria {
    interface Vista
    {
        fun showCafes(nombres: List<String>);
        fun browseDetails(idCafeteria: Int);
    }
    interface Presentador
    {
        fun cargarCafes();
        fun verDetallesSeleccionados(posicion: Int);
    }
}