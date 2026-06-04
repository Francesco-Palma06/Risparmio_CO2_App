package com.example.co_2

open class Veicolo(protected val marca: String,
                   protected val kmPercorsi: Float,
                   protected val emissioneMediaMacchinaPerKm: Float = 160.0f ) {

    init {
        require(kmPercorsi >= 0) { "I km non possono essere negativi" }
    }

    open fun info() = "marca: $marca   kmPercorsi: $kmPercorsi"

    open fun calcolaRisparmioCO2(): Float = 0.0f
}

class Bici_Elettrica(marca: String,
                     kmPercorsi: Float,
                     private val livelloAssistenza: Int): Veicolo(marca, kmPercorsi){
    init {
        require(livelloAssistenza in 0..3) { "Il livello di assistenza deve essere compreso tra 0 e 3" }
    }

    override fun info() = "${super.info()}     livello di assistenza: $livelloAssistenza"

    override fun calcolaRisparmioCO2(): Float {

        val emissioneBiciElettricaPerKm = when (livelloAssistenza) {
            //l'emissione CO2 è in percentuale
            0 -> 0.0f       // Livello 0: 0 grammi di CO2/km
            1 -> 1.5f    // Livello 1: 1.5 grammi di CO2/km
            2 -> 2.2f    // Livello 2: 2.2 grammi di CO2/km
            3 -> 3.0f    // Livello 3: 3.0 grammi di CO2/km
            else -> 0.0f
        }

        val emissioneBici = emissioneBiciElettricaPerKm * kmPercorsi
        val emissioneMacchina = emissioneMediaMacchinaPerKm * kmPercorsi
        val x = (emissioneBici * 100) / emissioneMacchina
        return 100 - x

    }
}

class Veicoli_Pesanti_Elettrici(marca: String,
                      kmPercorsi: Float,
                      private val potenza: Int): Veicolo(marca, kmPercorsi) {
    init {
        require(potenza > 0) { "La potenza del veicolo pesante deve essere positiva" }
    }

    override fun info() = "${super.info()}     potenza del veicolo pesante: $potenza"
    override fun calcolaRisparmioCO2(): Float {
        val emissioneVeicolo = (216.0f / potenza) * kmPercorsi

        val emissioneMacchina = emissioneMediaMacchinaPerKm * kmPercorsi
        val x = (emissioneVeicolo * 100.0f) / emissioneMacchina
        return 100 - x
    }
}