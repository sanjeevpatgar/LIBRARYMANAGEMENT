package com.library.model;

/**
 * Inheritance & Polymorphism: Magazine specialization of LibraryItem.
 */
public class Magazine extends LibraryItem {
    private int issueNumber;
    private String publicationMonth;

    public Magazine(String id, String title, String publisher, String category, int issueNumber, String publicationMonth, double dailyFineRate) {
        super(id, title, publisher, category, dailyFineRate);
        this.issueNumber = Math.max(1, issueNumber);
        this.publicationMonth = publicationMonth;
    }

    public int getIssueNumber() { return issueNumber; }
    public String getPublicationMonth() { return publicationMonth; }

    @Override
    public String getSummary() {
        return String.format("[Magazine] %s - Issue #%d (%s, Fine: $%.2f/day)", getTitle(), issueNumber, publicationMonth, getDailyFineRate());
    }
}
