package com.example.console_app.`3_Heritage_polymorphisme_et_interfaces`

fun main() {
        val livraisons: List<Livraison> = listOf(
            LivraisonVelo("V001", 30.0),
            LivraisonVoiture("C001", 30.0),
            LivraisonDrone("D001", 30.0)
        )

        for (livraison in livraisons) {
            val facturable = livraison as Facturable

            println("Référence : ${livraison.reference}")
            println("Durée : ${"%.2f".format(livraison.calculerDuree())} h")
            println("Prix : ${"%.2f".format(facturable.calculerPrix())} $")
            println("-----")
        }

}