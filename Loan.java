import java.time.LocalDate;

public class Loan {
    private Member member;
    private Book book;
    private LocalDate borrowDate;

    public Loan(Member member, Book book) {
        this.member = member;
        this.book = book;
        this.borrowDate = LocalDate.now();
    }

    @Override
    public String toString() {
        return "Loan[Book: " + book.getIsbn() + ", Member: " + member.toString() + "]";
    }
}