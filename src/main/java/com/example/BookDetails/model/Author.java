package com.example.BookDetails.model;

public record Author(
        String id,
        String firstName,
        String lastName
) {
    public static Author getById(String id) {
        if ("author-1".equals(id)) {
            return new Author("author-1", "Sabrine", "Kamkoum");
        } else if ("author-2".equals(id)) {
            return new Author("author-2", "Arij", "Souissi");
        } else if ("author-3".equals(id)) {
            return new Author("author-3", "Hiba", "Ben Aissa");
        } else if ("author-6".equals(id)) {
            return new Author("author-6", "Hadil", "Trabelsi");
        }
        return null;
    }

    public static void addAuthor(Author author) {
        System.out.println("Auteur ajouté: " + author);
    }
}