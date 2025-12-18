package com.example.BookDetails.model;

public record Category(
        String id,
        String type,
        String description
) {
    // Méthode statique pour simuler une base de données
    public static Category getById(String id) {
        // Simulation de données pour les tests
        if ("cat-1".equals(id)) {
            return new Category("cat-1", "Fiction", "Livres de fiction");
        } else if ("cat-2".equals(id)) {
            return new Category("cat-2", "Dystopie", "Livres dystopiques");
        } else if ("cat-3".equals(id)) {
            return new Category("cat-3", "Science", "Livres scientifiques");
        }
        return null;
    }

    // Méthode pour ajouter une catégorie (simulation)
    public static void addCategory(Category category) {
        System.out.println("Catégorie ajoutée: " + category);
        // Dans une application réelle, on sauvegarderait dans une base de données
    }
}