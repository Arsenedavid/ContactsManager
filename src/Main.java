/**
 * Classe Main - Exercice 1 : Gestionnaire de Contacts
 *
 * Ce programme crée 5 contacts, les ajoute à un gestionnaire,
 * puis recherche l'un d'eux et affiche son numéro de téléphone.
 *
 * Objectifs pédagogiques :
 *  - Créer et utiliser des classes (Contact, ContactsManager)
 *  - Manipuler des objets et leurs attributs
 *  - Appeler des méthodes sur des objets
 */
public class Main {

    public static void main(String[] args) {

        System.out.println("=== Gestionnaire de Contacts ===\n");

        // -----------------------------------------------
        // ÉTAPE 1 : Créer le gestionnaire de contacts
        // -----------------------------------------------
        // On utilise le constructeur par défaut (friendsCount = 0)
        ContasManager myContactsManager = new ContasManager();

        // -----------------------------------------------
        // ÉTAPE 2 : Créer 5 contacts et les ajouter
        // -----------------------------------------------

        // Contact 1 : Création via le constructeur paramétré
        Contact ami1 = new Contact("Kofi Asante", "0701234567");
        myContactsManager.addContact(ami1);

        // Contact 2
        Contact ami2 = new Contact("Aminata Diallo", "0709876543");
        myContactsManager.addContact(ami2);

        // Contact 3 : On peut aussi définir les attributs après la création
        Contact ami3 = new Contact();
        ami3.name = "Moussa";
        ami3.phoneNumber = "0758471234";
        myContactsManager.addContact(ami3);

        // Contact 4
        Contact ami4 = new Contact("Fatou ", "0748563201");
        myContactsManager.addContact(ami4);

        // Contact 5
        Contact ami5 = new Contact("Jean-Pierre Bamba", "0727894561");
        myContactsManager.addContact(ami5);

        // -----------------------------------------------
        // ÉTAPE 3 : Afficher tous les contacts
        // -----------------------------------------------
        myContactsManager.displayAllContacts();

        // -----------------------------------------------
        // ÉTAPE 4 : Rechercher un contact par son nom
        // -----------------------------------------------
        System.out.println("\nRecherche du contact 'Jean-Pierre Bamba'...");

        // searchContact retourne un objet Contact ou null si introuvable
        Contact contactTrouve = myContactsManager.searchContact("Jean-Pierre Bamba");

        // Vérification : le contact existe-t-il ?
        if (contactTrouve != null) {
            System.out.println(" Contact trouvé !");
            System.out.println("   Nom       : " + contactTrouve.name);
            System.out.println("   Téléphone : " + contactTrouve.phoneNumber);
        } else {
            System.out.println("Contact introuvable.");
        }

        // -----------------------------------------------
        // ÉTAPE 5 : Tester la recherche d'un inconnu
        // -----------------------------------------------
       // System.out.println("\n Recherche du contact 'Inconnu'...");
        Contact introuvable = myContactsManager.searchContact("Inconnu");

        if (introuvable != null) {
            System.out.println("Trouvé : " + introuvable.phoneNumber);
        } else {
           // System.out.println(" Ce contact n'existe pas dans la liste.");
        }

        System.out.println("\n=== Fin du programme ===");
    }
}
