package com.library.model;

/**
 * Inheritance & Encapsulation: Base class for all circulatable items with configurable daily fine.
 */
public abstract class LibraryItem extends LibraryEntity {
    private String title;
    private String authorOrPublisher;
    private String category;
    private double dailyFineRate;
    private boolean available;
    private String borrowedByMemberId;

    protected LibraryItem(String id, String title, String authorOrPublisher, String category, double dailyFineRate) {
        super(id);
        setTitle(title);
        setAuthorOrPublisher(authorOrPublisher);
        setCategory(category);
        setDailyFineRate(dailyFineRate);
        this.available = true;
        this.borrowedByMemberId = null;
    }

    public String getTitle() { return title; }
    public void setTitle(String title) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Title is required.");
        }
        this.title = title.trim();
    }

    public String getAuthorOrPublisher() { return authorOrPublisher; }
    public void setAuthorOrPublisher(String authorOrPublisher) {
        if (authorOrPublisher == null || authorOrPublisher.trim().isEmpty()) {
            throw new IllegalArgumentException("Author/Publisher is required.");
        }
        this.authorOrPublisher = authorOrPublisher.trim();
    }

    public String getCategory() { return category; }
    public void setCategory(String category) {
        this.category = (category == null || category.trim().isEmpty()) ? "General" : category.trim();
    }

    public double getDailyFineRate() { return dailyFineRate; }
    public void setDailyFineRate(double dailyFineRate) {
        if (dailyFineRate < 0) {
            throw new IllegalArgumentException("Daily fine rate cannot be negative.");
        }
        this.dailyFineRate = dailyFineRate;
    }

    public boolean isAvailable() { return available; }
    public String getBorrowedByMemberId() { return borrowedByMemberId; }

    public void issueTo(String memberId) {
        if (!available) {
            throw new IllegalStateException("Item is currently checked out.");
        }
        this.available = false;
        this.borrowedByMemberId = memberId;
    }

    public void markReturned() {
        this.available = true;
        this.borrowedByMemberId = null;
    }

    public double calculateLateFee(int overdueDays) {
        return Math.max(0, overdueDays) * dailyFineRate;
    }

    @Override
    public boolean matchesQuery(String query) {
        if (query == null || query.isEmpty()) return true;
        String q = query.toLowerCase();
        return getId().toLowerCase().contains(q)
                || title.toLowerCase().contains(q)
                || authorOrPublisher.toLowerCase().contains(q)
                || category.toLowerCase().contains(q);
    }
}
