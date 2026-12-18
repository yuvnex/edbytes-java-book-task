/**
 * EdBytes practice pack: your first Java class and objects.
 * Compile: javac book.java book_app.java
 * Run:     java BookApp
 */
class BookApp {
    public static void main(String[] args) {
        System.out.println("Book practice. Every book, author and number here is invented.");

        // TODO 1: Create an array of three Book objects
        Book[] books = {
            new Book("The Quiet Harbour", "A. Sample", 240),
            new Book("Practice Patterns", "B. Example", 412),
            new Book("Notes From Sample Town", "C. Writer", 318)
        };

        int totalPages = 0;
        int count = 0;

        for (Book book : books) {
            // TODO 2: Print each book summary
            System.out.println(book.summary());

            // TODO 3: Calculate total pages and count
            totalPages += book.getPages();

            if (book.getPages() > 300) {
                count++;
            }
        }

        // TODO 4: Print the results
        System.out.println("Total pages: " + totalPages);
        System.out.println("Books with more than 300 pages: " + count);
    }
}