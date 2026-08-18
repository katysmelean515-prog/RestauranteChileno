package com.example.restaurantechileno.modelo

class CuentaMesa(val mesa: Int) {
    private val _items = mutableListOf<ItemMesa>()
    val items: List<ItemMesa> get() = _items
    var aceptaPropina: Boolean = true

    fun agregarItem(itemMenu: ItemMenu, cantidad: Int) {
        val itemExistente = _items.find { it.itemMenu.nombre == itemMenu.nombre }
        if (itemExistente != null) {
            itemExistente.cantidad = cantidad
        } else {
            if (cantidad > 0) {
                _items.add(ItemMesa(itemMenu, cantidad))
            }
        }
    }

    fun calcularTotalSinPropina(): Int {
        return _items.sumOf { it.calcularSubtotal() }
    }

    fun calcularPropina(): Int {
        return if (aceptaPropina) (calcularTotalSinPropina() * 0.10).toInt() else 0
    }

    fun calcularTotalConPropina(): Int {
        return calcularTotalSinPropina() + calcularPropina()
    }
}