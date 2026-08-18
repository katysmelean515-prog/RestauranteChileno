package com.example.restaurantechileno

import android.os.Bundle
import android.widget.EditText
import android.widget.Switch
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.widget.doAfterTextChanged
import com.example.restaurantechileno.modelo.CuentaMesa
import com.example.restaurantechileno.modelo.ItemMenu
import java.text.NumberFormat
import java.util.Locale

class MainActivity : AppCompatActivity() {

    private val pastelChoclo = ItemMenu("Pastel de Choclo", 12000)
    private val cazuela = ItemMenu("Cazuela", 10000)
    private val cuentaMesa = CuentaMesa(1)

    // Usamos Locale para Chile de forma compatible
    private val formatoMoneda = NumberFormat.getCurrencyInstance(Locale("es", "CL"))

    private lateinit var etCantidadPastel: EditText
    private lateinit var etCantidadCazuela: EditText
    private lateinit var tvSubtotalPastel: TextView
    private lateinit var tvSubtotalCazuela: TextView
    private lateinit var tvComidaValor: TextView
    private lateinit var switchPropina: Switch
    private lateinit var tvPropinaValor: TextView
    private lateinit var tvTotalValor: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        etCantidadPastel = findViewById(R.id.etCantidadPastel)
        etCantidadCazuela = findViewById(R.id.etCantidadCazuela)
        tvSubtotalPastel = findViewById(R.id.tvSubtotalPastel)
        tvSubtotalCazuela = findViewById(R.id.tvSubtotalCazuela)
        tvComidaValor = findViewById(R.id.tvComidaValor)
        switchPropina = findViewById(R.id.switchPropina)
        tvPropinaValor = findViewById(R.id.tvPropinaValor)
        tvTotalValor = findViewById(R.id.tvTotalValor)

        cuentaMesa.aceptaPropina = switchPropina.isChecked

        etCantidadPastel.doAfterTextChanged {
            calcularYMostrarTotales()
        }

        etCantidadCazuela.doAfterTextChanged {
            calcularYMostrarTotales()
        }

        switchPropina.setOnCheckedChangeListener { _, isChecked ->
            cuentaMesa.aceptaPropina = isChecked
            calcularYMostrarTotales()
        }

        calcularYMostrarTotales()
    }

    private fun calcularYMostrarTotales() {
        val cantPastel = etCantidadPastel.text.toString().toIntOrNull() ?: 0
        val cantCazuela = etCantidadCazuela.text.toString().toIntOrNull() ?: 0

        cuentaMesa.agregarItem(pastelChoclo, cantPastel)
        cuentaMesa.agregarItem(cazuela, cantCazuela)

        val subtotalPastel = pastelChoclo.precio * cantPastel
        val subtotalCazuela = cazuela.precio * cantCazuela

        tvSubtotalPastel.text = formatoMoneda.format(subtotalPastel)
        tvSubtotalCazuela.text = formatoMoneda.format(subtotalCazuela)

        val totalComida = cuentaMesa.calcularTotalSinPropina()
        val propina = cuentaMesa.calcularPropina()
        val totalFinal = cuentaMesa.calcularTotalConPropina()

        tvComidaValor.text = formatoMoneda.format(totalComida)
        tvPropinaValor.text = formatoMoneda.format(propina)
        tvTotalValor.text = formatoMoneda.format(totalFinal)
    }
}