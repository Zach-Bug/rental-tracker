# Iteration 2

**Team:** Zachery Bugden (Project Lead), Chase Caines (Developer)

## Goal
Start development with a working prototype of the rental item listing screen, so the team has something running before adding bookings and saving data.

## Scope

| Backlog Item | User Story | Requirement | Status |
|--------------|-----------|-------------|--------|
| PB-01 Add and edit rental items | US-02 | FR-1.1 | Prototype: add item with duplicate/blank ID checks (edit and retire not done) |
| PB-02 View item list with status | US-03 | FR-1.3, FR-1.4, FR-1.5 | Prototype: table with status, type/status filters, and search |
| PB-03 Persist data between sessions | n/a | FR-6.1, NFR-2.1 | Planned (prototype uses in-memory storage) |

## Delivered in this iteration
- **`RentalItem` model** with item type (Kayak, Mountain Bike) and status (Available, Rented, Unavailable).
- **`InMemoryItemRepository`** stores items in memory and rejects duplicate IDs.
- **`ItemListFrame`** (Java Swing) shows:
  - a table of all items with ID, type, description, size, and status (status is shown as text)
  - filters for type and status, plus a search box for ID or description
  - an "Add rental item" form with validation messages (ID required, duplicate ID rejected)
  - a way to change the status of the selected item
- **`Main`** opens the screen with six sample items (kayaks and mountain bikes in different statuses).

Code follows the planned layers: `model`, `repository`, `ui` (NFR-4.1).

## How to run (no build tool needed, JDK 17 or later)

From the project folder in PowerShell:

```
mkdir out
javac -d out (Get-ChildItem -Recurse src\main\java -Filter *.java | ForEach-Object FullName)
java -cp out com.rentaltracker.Main
```

On macOS/Linux:

```
mkdir out
javac -d out $(find src/main/java -name '*.java')
java -cp out com.rentaltracker.Main
```

## Known limitations
- Data is lost when the program closes (in-memory only).
- Items cannot be edited or retired yet, and status changes are not linked to bookings.
- No login, renters, calendar, or accessories yet.
- No unit tests yet (JUnit planned for Iteration 3).

## Next steps
- Add Maven and JUnit 5, with unit tests for `RentalItem` and the repository.
- Save data to disk (PB-03).
- Add edit/retire item (finish PB-01), then renters (PB-04).
