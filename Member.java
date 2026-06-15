import java.util.ArrayList;
import java.util.List;

public class Member {
    private String memberId;
    private String name;
    private List<Loan> loans = new ArrayList<>();

    public Member(String memberId, String name) {
        this.memberId = memberId;
        this.name = name;
    }

    public String getMemberId() { return memberId; }
    public String getName() { return name; }

    public void addLoan(Loan loan) { loans.add(loan); }

    @Override
    public String toString() {
        return "Member[" + name + " (ID: " + memberId + "), Active Loans: " + loans.size() + "]";
    }
}