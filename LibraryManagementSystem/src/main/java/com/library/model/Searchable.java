package com.library.model;

/**
 * Abstraction: Defines search behavior across library entities.
 */
public interface Searchable {
    boolean matchesQuery(String query);
}
