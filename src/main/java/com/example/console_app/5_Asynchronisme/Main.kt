package com.example.console_app.`5_Asynchronisme`

//Ouvre build.gradle (Module: app), Ajoute cette dépendance
//implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.10.2")
import kotlinx.coroutines.*

fun lancerTaches() = runBlocking {

    launch {
        delay(1000)
        println("Tâche A")
    }

    launch {
        delay(500)
        println("Tâche B")
    }

    println("Fin du main")
}

suspend fun recupererDonnees(): String {
    delay(2000)
    return "Données chargées"
}

suspend fun recupererStatus(): String {
    delay(5000)
    return "200 - OK"
}

fun main() = runBlocking {

    // Lancement des tâches sans retour
    lancerTaches()

    // Lancement des fonctions suspendues en parallèle
    val donneesDeferred = async { recupererDonnees() }
    val statusDeferred = async { recupererStatus() }

    println("Attente des résultats...")

    val donnees = donneesDeferred.await()
    val status = statusDeferred.await()

    println("Résultat 1 : $donnees")
    println("Résultat 2 : $status")
}
