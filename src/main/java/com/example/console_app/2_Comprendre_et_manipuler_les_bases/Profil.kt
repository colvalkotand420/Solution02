package com.example.console_app.`2_Comprendre_et_manipuler_les_bases`

class Profil(val nom: String, var age: Int) { // nom est val (immuable), age est var (modifiable)

    // Fonction pour afficher les informations du profil
    fun afficher() {
        println("--- Profil ---")
        println("Nom : $nom")
        println("Âge : $age ans")
        println("--------------")
    }
}