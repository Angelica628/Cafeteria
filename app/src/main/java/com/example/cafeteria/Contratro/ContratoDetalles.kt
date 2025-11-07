package com.example.cafeteria.Contratro

import com.example.cafeteria.Modelo.VariedadDeCafe
//contrato
interface ContratoDetalles {
    interface Vista
    {
        fun showDetalles(cafe: VariedadDeCafe);
        fun showTotal(total: String);
        fun showError(mensaje: String);
        fun closError();
    }
    interface Presentador
    {
        fun cargarCafe(id: Int);
        fun calcularTotal(cantidad: Int );
    }
}