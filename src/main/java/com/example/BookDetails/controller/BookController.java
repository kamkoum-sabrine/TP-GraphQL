package com.example.BookDetails.controller;

import com.example.BookDetails.model.Author;
import com.example.BookDetails.model.Book;
import com.example.BookDetails.model.Category;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.graphql.data.method.annotation.SchemaMapping;
import org.springframework.stereotype.Controller;

@Controller
public class BookController {

    @QueryMapping
    public Book bookById(@Argument String id) {
        return Book.getById(id);
    }

    @QueryMapping
    public Author authorById(@Argument String id) {
        return Author.getById(id);
    }

    @QueryMapping
    public Category categoryById(@Argument String id) {
        return Category.getById(id);
    }

    @SchemaMapping
    public Author author(Book book) {
        return Author.getById(book.authorId());
    }

    @SchemaMapping
    public Category category(Book book) {
        return Category.getById(book.categoryId());
    }

    @MutationMapping
    public Book addBook(
            @Argument String id,
            @Argument String name,
            @Argument int pageCount,
            @Argument String authorId,
            @Argument String categoryId) {

        Book newBook = new Book(id, name, pageCount, authorId, categoryId);
        Book.addBook(newBook);
        return newBook;
    }

    @MutationMapping
    public Author addAuthor(
            @Argument String id,
            @Argument String firstName,
            @Argument String lastName) {

        Author newAuthor = new Author(id, firstName, lastName);
        Author.addAuthor(newAuthor);
        return newAuthor;
    }

    @MutationMapping
    public Category addCategory(
            @Argument String id,
            @Argument String type,
            @Argument String description) {

        Category newCategory = new Category(id, type, description);
        Category.addCategory(newCategory);
        return newCategory;
    }
}