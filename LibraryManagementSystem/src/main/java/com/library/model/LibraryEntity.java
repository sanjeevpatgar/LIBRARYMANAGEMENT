package com.library.model;

/**
 * Abstraction & Encapsulation: Base entity with encapsulated ID.
 */
public abstract class LibraryEntity implements Searchable {
    private final String id;

    protected LibraryEntity(String id) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("Entity ID cannot be empty.");
        }
        this.id = id.trim();
    }

    public String getId() {
        return id;
    }

    public abstract String getSummary();
}
