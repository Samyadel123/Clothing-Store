# Java CLI Inventory & Sales Ledger

A project-based core-Java build, modeled on a multi-shop clothing retail setup. Goal: rehearse every pre-Spring Java pillar through one coherent build instead of isolated exercises.

## Working Method

- One milestone at a time — no skipping ahead.
- Design and write each milestone yourself first.
- Review happens by pasting code for interrogation (why this class, what breaks if X), not rewriting.
- A milestone isn't "done" until it survives that questioning.

## Milestones

1. **Domain model** — Item, Shop, Transaction classes (no persistence)
2. **In-memory CRUD** — add/update/remove/search across shops
3. **Exceptions & validation** — custom exceptions, negative-stock guards, bad input handling
4. **File persistence** — save/load to CSV
5. **Generic repository refactor** — `Repository<T>` interface, implemented per entity
6. **Streams-based reporting** — revenue, best-sellers, low-stock alerts
7. **Concurrency trap** — simulate concurrent stock updates, reproduce a race condition, then fix it

## Feature List

### Core Domain (OOP fundamentals)
- Item: SKU, name, category, price, quantity, size/variant
- Shop: id, name, location, own inventory
- Transaction: sale or restock, item, quantity, timestamp, shop reference
- Customer *(optional, later)*: name, purchase history

### Inventory Management (collections + validation)
- Add / update / remove items per shop
- Adjust stock on sale or restock — block negative stock
- Search/filter by name, category, price range
- Low-stock alert threshold per item

### Sales Operations (exceptions + interfaces)
- Record a sale, auto-decrementing stock
- Return/refund flow, reversing a transaction
- Discount rules as an interface: `PercentageDiscount`, `FlatDiscount`, `NoDiscount` (strategy pattern)
- Custom exceptions: `InsufficientStockException`, `InvalidPriceException`, `ItemNotFoundException`

### Persistence (file I/O + generics)
- Save/load inventory and transactions to CSV
- Generic `Repository<T>` interface, implemented separately per entity
- Validation on load — malformed rows shouldn't crash the app

### Reporting (streams + aggregation)
- Revenue by shop, by category, by date range
- Best-selling items
- Current stock value across all shops
- Items below reorder threshold

### Concurrency (deliberate trap — last milestone)
- Simulate two shops selling the same shared item concurrently
- Reproduce a race condition on stock count
- Fix it (`synchronized`, `AtomicInteger`, or locks)

### CLI Shell (ties it together)
- Menu-driven navigation: shop → inventory → sales → reports
- Input validation loop — no crashing on garbage input

## Explicitly Out of Scope (for now)
- No database
- No networking
- No GUI

These belong to Phase 2+ of the Java roadmap. Pulling them in early is scope creep, not progress.

## Review Log

*(Fill in as milestones are completed — one line per miss/correction, per the study method.)*

| Milestone | Date | What I got wrong | Fix |
|-----------|---|---|---|
|        | | | |