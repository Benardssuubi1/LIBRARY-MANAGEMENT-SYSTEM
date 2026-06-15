public class LibraryDemo {
    public static void main(String[] args) {
        Library lib = new Library();

        // 1. Setup Data
        lib.addBook(new Book("101", "Java Basics"));
        lib.addBook(new Book("102", "OOP Theory"));
        lib.addBook(new Book("103", "Data Structures"));
        lib.registerMember(new Member("M01", "Halima Nalweyiso"));
        lib.registerMember(new Member("M02", "Benard Ssuubi Buyungo"));

        // 2. Print initial state
        System.out.println("--- Initial State ---");

        // 3. Sequence of Operations
        lib.lendBook("M01", "101"); // Success
        lib.lendBook("M02", "101"); // Expected REJECTION (already on loan)
        lib.lendBook("M02", "102"); // Success

        // 4. Return and try again
        lib.returnBook("101");
        lib.lendBook("M02", "101"); // Should succeed now

        System.out.println("--- Final State ---");
    }
}