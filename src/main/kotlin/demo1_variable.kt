
// Soustraction
fun soustraction(a: Int, b: Int): Int {
    println("Je soustrais $a et $b")
    return a - b
}

//Quelle Categorie
fun quelleCategorie(age: Int): String {
    return when (age) {
        in 3..6->"Baby"
        in 7..8 -> "Poussin"
        in 9..10 -> "Pupille"
        in 11..12 -> "Minime"
        in 13..Int.MAX_VALUE -> "Cadet"
        else -> "Âge non valide pour les catégories sportives"
    }
}

//Quelle heure
fun quelleHeure(heure: String): Unit{
    println("Il est $heure")

}

//nomcomplet
fun nomComplet(prenom: String, nom: String) {
    println("$prenom $nom")
}

fun compterLettreA(texte: String): Int {
    var compteur = 0
    for (caractere in texte) {
        if (caractere == 'a') {
            compteur++
        }
    }
    return compteur
}

fun main() {
    nomComplet("John", "Doe")
    println(soustraction(a = 2, b = 1))
    quelleHeure(heure = "12h30")
    val age = 10 // Vous pouvez changer l'âge ici pour tester
    val categorie = quelleCategorie(age)
    println("Pour un enfant de $age ans, la catégorie est : $categorie")
    println(compterLettreA("C'est le b-a ba")) // Affiche 2
    println(compterLettreA("mixer")) // Affiche 0
    println(compterLettreA("abracadabra")) // Affiche 5

    // 4. Création des objets
    val livre1 = Livre("1984", "George Orwell", 328)  // Constructeur primaire
    val livre2 = Livre("Dune", "Frank Herbert")       // Constructeur secondaire

    // Affichage des descriptions
    println(livre1.description())  // Affiche: Le livre 1984 écrit par George Orwell contient 328 pages.
    println(livre2.description())  // Affiche: Le livre Dune écrit par Frank Herbert contient 100 pages.
}