package com.example.console_app.`2_Comprendre_et_manipuler_les_bases`

class Joueur(
    val pseudo: String, // Le pseudo ne change pas (immutable)
    var score: Int      // Le score peut changer (mutable)
) {
    // Fonction pour afficher les détails du joueur
    fun afficherDetails() {
        println("Joueur: $pseudo, Score: $score")
    }
}