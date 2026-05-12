package it.unical.gestore.model;

public class Book {
    private final String isbn;
    private final String title;
    private final String author;
    private final String publisher;
    private final String year;

    public Book(String isbn, String title, String author, String publisher, String year) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.publisher = publisher;
        this.year = year;
    }

    public String getIsbn() {
        return isbn;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public String getPublisher() {
        return publisher;
    }

    public String getYear() {
        return year;
    }
}
