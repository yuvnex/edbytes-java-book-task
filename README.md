# EdBytes Task 2 — Book Class and Objects

## Files
- `book.java` — Book class with private fields, constructor, getters, and `summary()`
- `book_app.java` — creates three fictional books, prints summaries, total pages, and count of books with more than 300 pages

## Compile and run
```bash
javac book.java book_app.java
java BookApp
```

## Program output

```text
Book practice. Every book, author and number here is invented.
The Quiet Harbour by A. Sample (240 pages)
Practice Patterns by B. Example (412 pages)
Notes From Sample Town by C. Writer (318 pages)
Total pages: 970
Books with more than 300 pages: 2
```

## Tests
- Ordinary case: the three fictional books in `book_app.java` (240, 412, and 318 pages).
- Boundary case: Temporarily changed the first book to exactly 300 pages and ran the program again. Output showed Total pages: 1030 and Books with more than 300 pages: 2, so a book with exactly 300 pages is not counted, as expected for the `> 300` condition.

## What I changed and learned
- What I changed: Completed the `Book` class in `book.java` and replaced the TODOs in `book_app.java` with an array of three books, a loop printing each summary, and calculations for total pages and books with more than 300 pages.
- One thing I learned: I learned how private fields, constructors and getters work together.
