// Livre.kt
// Supprimez la classe externe et gardez seulement la définition correcte
class Livre(
    val titre: String,     // Propriété immuable (val)
    val auteur: String,    // Propriété immuable
    var nbPages: Int       // Propriété mutable (var)
) {
    // Constructeur secondaire
    constructor(titre: String, auteur: String) : this(titre, auteur, 100) {
        // Le 'this' fait référence au constructeur primaire
        // nbPages est initialisé à 100 par défaut
    }

    // Méthode description()
    fun description(): String {
        return "Le livre $titre écrit par $auteur contient $nbPages pages."
    }
}