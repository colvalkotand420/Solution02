package com.example.console_app.`4_Kotlin_moderne`

fun String.nettoyer(): String {
    return this
        .trim()
        .replace(Regex("\\s+"), " ") //Remplace espaces multiples (espaces, tabs, etc.) par un seul
}

fun String.estMessageValide(): Boolean {
    val nettoye = this.nettoyer()
    return nettoye.isNotEmpty() && nettoye.length >= 3
}

fun String.contientMotInterdit(mots: Set<String>): Boolean {
    val messageMinuscule = this.lowercase()
    return mots.any { mot ->
        messageMinuscule.contains(mot.lowercase())
    }
}

fun main() {

    val motsInterdits = setOf("spam", "arnaque", "pub")

    val messagesBruts = listOf(
        "   Bonjour   tout   le   monde   ",
        "  ",
        "ok",
        "Ceci est une PUB incroyable",
        "Message   valide   ici",
        "Attention à cette arnaque !!!",
        "   Salut   "
    )

    val messagesAcceptes = messagesBruts
        .map {msg -> msg.nettoyer() }
        .filter { msg -> msg.estMessageValide() }
        .filter { msg -> !msg.contientMotInterdit(motsInterdits) }

    println("Messages acceptés :")
    messagesAcceptes.forEach {msg -> println(msg) }
}
