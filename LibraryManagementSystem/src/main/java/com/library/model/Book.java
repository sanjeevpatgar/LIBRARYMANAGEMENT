package com.library.model;

/**
 * Inheritance & Polymorphism: Book specialization of LibraryItem.
 */
public class Book extends LibraryItem {
    private String isbn;
    private int pages;

    public Book(String id, String title, String author, String category, String isbn, int pages, double dailyFineRate) {
        super(id, title, author, category, dailyFineRate);
        this.isbn = isbn;
        this.pages = Math.max(1, pages);
    }

    public String getIsbn() { return isbn; }
    public int getPages() { return pages; }

    @Override
    public String getSummary() {
        return String.format("[Book] %s by %s (ISBN: %s, Fine: $%.2f/day)", getTitle(), getAuthorOrPublisher(), isbn, getDailyFineRate());
    }
}
