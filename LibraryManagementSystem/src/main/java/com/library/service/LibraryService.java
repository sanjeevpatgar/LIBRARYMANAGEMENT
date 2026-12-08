package com.library.service;

import com.library.model.*;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Service Layer managing catalog items, fine rates, deletions, and members.
 */
public class LibraryService {
    private final Map<String, LibraryItem> catalog = new LinkedHashMap<>();
    private final Map<String, Member> members = new LinkedHashMap<>();

    public void addItem(LibraryItem item) {
        catalog.put(item.getId(), item);
    }

    public void updateFineRate(String itemId, double newDailyFineRate) {
        LibraryItem item = catalog.get(itemId);
        if (item == null) {
            throw new IllegalArgumentException("Item not found.");
        }
        item.setDailyFineRate(newDailyFineRate);
    }

    public boolean deleteItem(String itemId) {
        LibraryItem item = catalog.get(itemId);
        if (item == null) {
            throw new IllegalArgumentException("Item not found.");
        }
        if (!item.isAvailable()) {
            throw new IllegalStateException("Cannot delete an item that is currently checked out.");
        }
        return catalog.remove(itemId) != null;
    }

    public void registerMember(Member member) {
        members.put(member.getId(), member);
    }

    public boolean deleteMember(String memberId) {
        Member member = members.get(memberId);
        if (member == null) {
            throw new IllegalArgumentException("Member not found.");
        }
        if (!member.getBorrowedItemIds().isEmpty()) {
            throw new IllegalStateException("Cannot delete a member who still has borrowed items.");
        }
        return members.remove(memberId) != null;
    }

    public List<LibraryItem> searchCatalog(String query) {
        return catalog.values().stream()
                .filter(item -> item.matchesQuery(query))
                .collect(Collectors.toList());
    }

    public void issueItem(String itemId, String memberId) {
        LibraryItem item = catalog.get(itemId);
        Member member = members.get(memberId);
        if (item == null || member == null) {
            throw new IllegalArgumentException("Invalid item or member ID.");
        }
        member.borrowItem(itemId);
        item.issueTo(memberId);
    }

    public double returnItem(String itemId, int overdueDays) {
        LibraryItem item = catalog.get(itemId);
        if (item == null || item.isAvailable()) {
            throw new IllegalArgumentException("Item is not currently borrowed.");
        }
        Member member = members.get(item.getBorrowedByMemberId());
        if (member != null) {
            member.returnItem(itemId);
        }
        double fee = item.calculateLateFee(overdueDays);
        item.markReturned();
        return fee;
    }

    public Collection<LibraryItem> getAllItems() { return catalog.values(); }
    public Collection<Member> getAllMembers() { return members.values(); }
}
