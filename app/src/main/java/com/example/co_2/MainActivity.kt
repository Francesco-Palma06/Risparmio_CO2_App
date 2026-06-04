package com.example.co_2

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.TextView
import android.widget.Spinner
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.AdapterView
import android.view.View
import android.widget.EditText
import android.widget.Button
class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val MenuTendina = findViewById <Spinner> (R.id.spinnerVeicoli)
        val titolo3: TextView = findViewById(R.id.titolo3)
        val valore3: EditText = findViewById(R.id.valore3)
        val opzioneVeicoli = listOf("Bici Elettrica", "Veicoli Pesanti")
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, opzioneVeicoli)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        MenuTendina.adapter = adapter
        MenuTendina.onItemSelectedListener=object: AdapterView.OnItemSelectedListener
        {
            override fun onItemSelected(parent: AdapterView<*>, view: View?, position: Int, id: Long)
            {
                val TipoVeicolo = parent.getItemAtPosition(position).toString()

                val editMarca = findViewById<EditText>(R.id.editText)
                val editKm = findViewById<EditText>(R.id.editTextNumberDecimal)
                val invio = findViewById<Button>(R.id.bottoneInvio)
                val risultatoCO2 = findViewById<TextView>(R.id.CO2_Risparmiata)
                when (TipoVeicolo){
                    "Bici Elettrica" -> {
                        titolo3.setText("Livello Assitenza (0-3)")
                        valore3.hint = "0-3"
                        invio.setOnClickListener {
                            val marca = editMarca.text.toString()
                            val kmStr = editKm.text.toString()
                            val assistenzaStr = valore3.text.toString()
                            if(marca.isNotEmpty() && kmStr.isNotEmpty() && assistenzaStr.isNotEmpty()){
                                val km = kmStr.toFloat()
                                val assistenza = assistenzaStr.toInt()

                                val bici = Bici_Elettrica(marca, km, assistenza)

                                val risultato = bici.calcolaRisparmioCO2()
                                risultatoCO2.text = "C02 risparmiata: $risultato %"
                            }else
                                risultatoCO2.text = "Compila tutti i campi"
                        }
                    }
                    "Veicoli Pesanti" -> {
                        titolo3.setText("Potenza (kW)")
                        valore3.hint = "kW"
                        invio.setOnClickListener {
                            val marca = editMarca.text.toString()
                            val kmStr = editKm.text.toString()
                            val potenzaStr = valore3.text.toString()
                            if(marca.isNotEmpty() && kmStr.isNotEmpty() && potenzaStr.isNotEmpty()){
                                val km = kmStr.toFloat()
                                val potenza = potenzaStr.toInt()

                                val veicoli_pesanti = Veicoli_Pesanti_Elettrici(marca, km, potenza)

                                val risultato = veicoli_pesanti.calcolaRisparmioCO2()
                                risultatoCO2.text = "C02 risparmiata: $risultato %"
                            }else
                                risultatoCO2.text = "Compila tutti i campi"
                        }
                    }
                }
            }
            override fun onNothingSelected(p0: AdapterView<*>?){}
        }

    }

}