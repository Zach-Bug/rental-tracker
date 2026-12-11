# Iteration 2

**Team:** Zachery Bugden (Project Lead), Chase Caines (Developer)

## Goal
Start development by building the core data model for rental items, so Iteration 3 can add the item list and saving data.

## Scope

| Backlog Item | User Story | Requirement | Status |
|--------------|-----------|-------------|--------|
| PB-01 Add and edit rental items | US-02 | FR-1.1, FR-1.2 | In progress: `RentalItem` model class added |
| PB-02 View item list with status | US-03 | FR-1.3 | Planned |
| PB-03 Persist data between sessions | n/a | FR-6.1, NFR-2.1 | Planned |

## Delivered in this iteration
- `RentalItem` class with item type (kayak or mountain bike) and status (Available, Rented, Unavailable).
- This iteration plan.

## Next steps
- Decide on the UI framework (Swing or JavaFX) and storage approach.
- Add Maven and JUnit 5, then unit tests for `RentalItem`.
- Build the item list view (PB-02).
