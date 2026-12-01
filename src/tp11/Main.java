package tp11;

public class Main {

    public static void main(String[] args) {

        Library lib = new Library();

        // Créer un livre
        Book b1 = new Book(
                "978-2123456803",
                "Java Avancé",
                "Auteur A"
        );

        // Ajouter le livre
        lib.addBookIndexed(b1);

        // Ajouter une catégorie
        lib.addCategory("Informatique");

        // Rechercher le livre
        System.out.println("Livre trouvé par ISBN : "
                + lib.findByIsbn("978-2123456803"));

        // Emprunter le livre
        boolean result = lib.borrowBook(b1, "Alice");

        System.out.println("Emprunt réussi ? " + result);

        // Essayer de l'emprunter une deuxième fois
        boolean result2 = lib.borrowBook(b1, "Ahmed");

        System.out.println("Deuxième emprunt ? " + result2);

        // Retourner le livre
        lib.returnBook(b1);

        System.out.println("Livre retourné !");

        // Nouvel emprunt
        boolean result3 = lib.borrowBook(b1, "Ahmed");

        System.out.println("Nouvel emprunt ? " + result3);
    }
}
