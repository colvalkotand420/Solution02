package com.example.console_app.`3_Heritage_polymorphisme_et_interfaces`

interface Facturable {
    fun calculerPrix(): Double
}

open class Livraison(
    val reference: String,
    val distanceKm: Double
) {
    open fun calculerDuree(): Double {
        return 0.0
    }
}

class LivraisonVelo(
    reference: String,
    distanceKm: Double
) : Livraison(reference, distanceKm), Facturable {

    override fun calculerDuree(): Double {
        val vitesse = 15.0 // km/h
        return distanceKm / vitesse
    }

    override fun calculerPrix(): Double {
        return distanceKm * 1.0
    }
}

class LivraisonVoiture(
    reference: String,
    distanceKm: Double
) : Livraison(reference, distanceKm), Facturable {

    override fun calculerDuree(): Double {
        val vitesse = 50.0 // km/h
        return distanceKm / vitesse
    }

    override fun calculerPrix(): Double {
        return distanceKm * 2.0
    }
}

class LivraisonDrone(
    reference: String,
    distanceKm: Double
) : Livraison(reference, distanceKm), Facturable {

    override fun calculerDuree(): Double {
        val vitesse = 80.0 // km/h
        return distanceKm / vitesse
    }

    override fun calculerPrix(): Double {
        return distanceKm * 3.5
    }
}

