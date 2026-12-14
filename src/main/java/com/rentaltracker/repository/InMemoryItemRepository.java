package com.rentaltracker.repository;

import com.rentaltracker.model.RentalItem;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Temporary in-memory storage for rental items (Iteration 2 prototype).
 * Data is lost when the program closes; saving to disk is planned for PB-03.
 */
public class InMemoryItemRepository {

    private final Map<String, RentalItem> items = new LinkedHashMap<>();

    /** Adds an item. Returns false if an item with the same ID already exists. */
    public boolean add(RentalItem item) {
        if (items.containsKey(item.getId())) {
            return false;
        }
        items.put(item.getId(), item);
        return true;
    }

    public RentalItem findById(String id) {
        return items.get(id);
    }

    public List<RentalItem> findAll() {
        return new ArrayList<>(items.values());
    }
}
