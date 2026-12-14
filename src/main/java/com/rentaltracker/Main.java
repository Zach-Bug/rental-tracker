package com.rentaltracker;

import com.rentaltracker.model.RentalItem;
import com.rentaltracker.model.RentalItem.ItemType;
import com.rentaltracker.model.RentalItem.Status;
import com.rentaltracker.repository.InMemoryItemRepository;
import com.rentaltracker.ui.ItemListFrame;

import javax.swing.SwingUtilities;

/** Entry point for the Iteration 2 prototype. Loads sample data and opens the item list. */
public class Main {

    public static void main(String[] args) {
        InMemoryItemRepository repo = new InMemoryItemRepository();
        seed(repo);
        SwingUtilities.invokeLater(() -> new ItemListFrame(repo).setVisible(true));
    }

    private static void seed(InMemoryItemRepository repo) {
        repo.add(new RentalItem("K-001", ItemType.KAYAK, "Single sea kayak, red", "M"));
        repo.add(new RentalItem("K-002", ItemType.KAYAK, "Tandem kayak", "L"));
        RentalItem maintenance = new RentalItem("K-003", ItemType.KAYAK, "Single river kayak (repair)", "S");
        maintenance.setStatus(Status.UNAVAILABLE);
        repo.add(maintenance);
        repo.add(new RentalItem("B-001", ItemType.MOUNTAIN_BIKE, "Hardtail 29er", "L"));
        RentalItem rented = new RentalItem("B-002", ItemType.MOUNTAIN_BIKE, "Full-suspension trail bike", "M");
        rented.setStatus(Status.RENTED);
        repo.add(rented);
        repo.add(new RentalItem("B-003", ItemType.MOUNTAIN_BIKE, "Youth mountain bike", "S"));
    }
}
