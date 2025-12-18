package com.example.BookDetails.model;


public record Book(
        String id,
        String name,
        int pageCount,
        String authorId,
        String categoryId
) {
    public static Book getById(String id) {
        if ("book-1".equals(id)) {
            return new Book("book-1", "Le Petit Prince", 96, "author-1", "cat-1");
        } else if ("book-2".equals(id)) {
            return new Book("book-2", "1984", 328, "author-2", "cat-2");
        } else if ("book-3".equals(id)) {
            return new Book("book-3", "Harry Potter", 320, "author-3", "cat-1");
        }
        return null;
    }

    public static void addBook(Book book) {
        System.out.println("Livre ajouté: " + book);
    }
}
