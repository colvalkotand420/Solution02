package com.example.console_app.`2_Comprendre_et_manipuler_les_bases`

fun main(){
    //1. Création de plusieurs joueurs
    val joueur1 = Joueur("Alice", 100)
    val joueur2 = Joueur("Bob", 50)
    val joueur3 = Joueur("Charlie", 0)

    println("--- Joueurs ---")
    joueur1.afficherDetails()
    joueur2.afficherDetails()
    joueur3.afficherDetails()

    //2. Création 2 objets (instance de la classe Profil)
    val profil1 = Profil("Alice", 30)
    val profil2 = Profil("Bob", 25)

    println("Affichage des profils :")
    profil1.afficher()
    profil2.afficher()

    //3.  Création des comptes
    println("Informations des comptes")
    val compte1 = CompteUtilisateur("Alice")
    compte1.afficherInfos()

    val compte2 = CompteUtilisateur("") // Nom vide ou blanc
    compte2.afficherInfos()

    val compte3 = CompteUtilisateur("Bob", actif = false, niveau = 5)
    compte3.afficherInfos()

    //4. Tester les trois constructeurs de Personnage
    println("Personnages")
    val p1 = Personnage("Arthur")
    p1.afficherDetails()
    val p2 = Personnage("Lancelot", 5)
    p2.afficherDetails()
    val p3 = Personnage("Merlin", 10, false)
    p3.afficherDetails()
}