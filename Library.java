import java.util.ArrayList;
import java.util.List;

public class Library {
    private List<Book> books = new ArrayList<>();
    private List<Member> members = new ArrayList<>();

    public void addBook(Book b) { books.add(b); }
    public void registerMember(Member m) { members.add(m); }

    // --- Helper Methods ---
    private Book findBookByIsbn(String isbn) {
        for (Book b : books) {
            if (b.getIsbn().equals(isbn)) return b;
        }
        return null;
    }

    private Member findMemberById(String id) {
        for (Member m : members) {
            if (m.getMemberId().equals(id)) return m;
        }
        return null;
    }

    // --- Lend and Return Methods ---
    public boolean lendBook(String memberId, String isbn) {
        Book book = findBookByIsbn(isbn);
        Member member = findMemberById(memberId);

        if (book != null && book.isAvailable()) {
            book.setAvailable(false);
            member.addLoan(new Loan(member, book));
            System.out.println("Success: " + book.getTitle() + " lent to " + member.getName());
            return true;
        }
        System.out.println("Rejected: Book unavailable or not found.");
        return false;
    }

    public boolean returnBook(String isbn) {
        Book book = findBookByIsbn(isbn);
        if (book != null && !book.isAvailable()) {
            book.setAvailable(true);
            System.out.println("Success: " + book.getTitle() + " returned.");
            return true;
        }
        return false;
    }
}