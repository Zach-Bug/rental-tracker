package com.rentaltracker.model;

/**
 * A kayak or mountain bike that can be rented (FR-1.1).
 */
public class RentalItem {

    /** The kind of equipment. */
    public enum ItemType {
        KAYAK("Kayak"), MOUNTAIN_BIKE("Mountain Bike");

        private final String label;
        ItemType(String label) { this.label = label; }
        @Override public String toString() { return label; }
    }

    /** Current availability of the item (FR-1.3). */
    public enum Status {
        AVAILABLE("Available"), RENTED("Rented"), UNAVAILABLE("Unavailable");

        private final String label;
        Status(String label) { this.label = label; }
        @Override public String toString() { return label; }
    }

    private final String id;
    private ItemType type;
    private String description;
    private String size;
    private Status status = Status.AVAILABLE;

    public RentalItem(String id, ItemType type, String description, String size) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("Item ID is required");
        }
        this.id = id;
        this.type = type;
        this.description = description;
        this.size = size;
    }

    public String getId() { return id; }
    public ItemType getType() { return type; }
    public String getDescription() { return description; }
    public String getSize() { return size; }
    public Status getStatus() { return status; }

    public void setDescription(String description) { this.description = description; }
    public void setSize(String size) { this.size = size; }
    public void setStatus(Status status) { this.status = status; }

    @Override
    public String toString() {
        return id + " (" + type + ", " + status + ")";
    }
}
