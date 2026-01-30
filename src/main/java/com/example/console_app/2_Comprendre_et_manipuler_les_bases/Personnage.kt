package com.example.console_app.`2_Comprendre_et_manipuler_les_bases`

class Personnage(val nom: String) {
    var niveau: Int = 1
    var actif: Boolean = true

    // Constructeur secondaire : nom + niveau
    constructor(nom: String, niveau: Int) : this(nom) {
        this.niveau = niveau
    }

    // Constructeur secondaire : nom + niveau + actif
    constructor(nom: String, niveau: Int, actif: Boolean) : this(nom, niveau) {
        this.actif = actif
    }

    // Fonction pour afficher les détails du personnage
    fun afficherDetails() {
        println("--- Détails du Personnage ---")
        println("Nom : $nom")
        println("Niveau : $niveau")
        println("Actif : $actif")
        println("-----------------------------")
    }
}

