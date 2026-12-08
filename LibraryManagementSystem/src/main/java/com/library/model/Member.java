package com.library.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Encapsulation: Protects member state and enforces borrowing limits.
 */
public class Member extends LibraryEntity {
    private String fullName;
    private String email;
    private String membershipTier;
    private final List<String> borrowedItemIds = new ArrayList<>();
    private static final int MAX_BORROW_LIMIT = 5;

    public Member(String id, String fullName, String email, String membershipTier) {
        super(id);
        setFullName(fullName);
        setEmail(email);
        setMembershipTier(membershipTier);
    }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) {
        if (fullName == null || fullName.trim().isEmpty()) {
            throw new IllegalArgumentException("Member name cannot be empty.");
        }
        this.fullName = fullName.trim();
    }

    public String getEmail() { return email; }
    public void setEmail(String email) {
        if (email == null || !email.contains("@")) {
            throw new IllegalArgumentException("Valid email address is required.");
        }
        this.email = email.trim();
    }

    public String getMembershipTier() { return membershipTier; }
    public void setMembershipTier(String membershipTier) {
        this.membershipTier = (membershipTier == null || membershipTier.isEmpty()) ? "Standard" : membershipTier;
    }

    public List<String> getBorrowedItemIds() {
        return Collections.unmodifiableList(borrowedItemIds);
    }

    public void borrowItem(String itemId) {
        if (borrowedItemIds.size() >= MAX_BORROW_LIMIT) {
            throw new IllegalStateException("Borrow limit reached (" + MAX_BORROW_LIMIT + " items max).");
        }
        borrowedItemIds.add(itemId);
    }

    public void returnItem(String itemId) {
        borrowedItemIds.remove(itemId);
    }

    @Override
    public boolean matchesQuery(String query) {
        if (query == null || query.isEmpty()) return true;
        String q = query.toLowerCase();
        return getId().toLowerCase().contains(q)
                || fullName.toLowerCase().contains(q)
                || email.toLowerCase().contains(q);
    }

    @Override
    public String getSummary() {
        return String.format("%s (%s) - %s Tier", fullName, getId(), membershipTier);
    }
}
