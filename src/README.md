# Source Code

Java source lives under `src/main/java/com/rentaltracker/` and tests under `src/test/java/com/rentaltracker/`.

Planned package layout (see NFR-4.1):

- `model`: domain classes (RentalItem, Renter, Rental, Accessory)
- `service`: business logic (booking, conflict detection, overdue checks)
- `repository`: data persistence
- `ui`: user interface

The Iteration 2 prototype (item listing screen) is in place. See [docs/Iteration2.md](../docs/Iteration2.md) for how to run it and what is still missing, and the [Product Backlog](../docs/ProductBacklog.md) for upcoming work.
