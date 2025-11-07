package com.example.micafeteria.Presenter

import com.example.cafeteria.Contratro.ContratoDetalles
import com.example.cafeteria.Modelo.ModeloCafe
import com.example.cafeteria.Modelo.VariedadDeCafe

class presenterDetalles (private val vista: ContratoDetalles.Vista): ContratoDetalles.Presentador {
    private val modelo = ModeloCafe();
    private var cafe: VariedadDeCafe? = null;

    override fun cargarCafe(id: Int)
    {
        cafe = modelo.obtenerCafeId(id);
        cafe?.let{
            vista.showDetalles(it);
        }
    }

    override fun calcularTotal(cantidad: Int) {
        cafe?.let{
            if(cantidad > it.stock)
            {
                vista.showError("Stock insuficiente. Máximo: ${it.stock}");
                vista.showTotal("$0.00");
            }
            else
            {
                vista.closError();
                val total = it.precio * cantidad;
                vista.showTotal(String.format("$%.2f",total));
            }
        }
    }
}