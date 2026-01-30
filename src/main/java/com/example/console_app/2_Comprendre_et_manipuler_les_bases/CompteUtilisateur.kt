package com.example.console_app.`2_Comprendre_et_manipuler_les_bases`

class CompteUtilisateur(
    val nom: String, // Le nom est requis
    var actif: Boolean = true, // Initialisé à true par défaut
    var niveau: Int = 1 // Initialisé à 1 par défaut
) {
    // Propriété pour stocker le nom, accessible si valide
    val nomUtilisateur: String

    init {
        // Bloc d'initialisation pour la validation
        if (nom.isBlank()) { // Vérifie si le nom est vide ou ne contient que des espaces
            println("Erreur : Le nom d'utilisateur ne peut pas être vide ou blanc.")
            this.nomUtilisateur = "Utilisateur Inconnu" // Valeur par défaut si erreur
        } else {
            this.nomUtilisateur = nom // Assignation du nom si valide
        }
    }

    // Méthode pour afficher les infos du compte
    fun afficherInfos() {
        println("Nom : $nomUtilisateur, Actif : $actif, Niveau : $niveau")
    }
}