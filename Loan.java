import java.time.LocalDate;
import java.util.Objects;

public class Loan {
    private final Book book;
    private final Member member;
    private final LocalDate loanDate;
    private final LocalDate dueDate;
    private LoanStatus status;

    public Loan(Book book, Member member, LocalDate loanDate, LocalDate dueDate) {
        if (book == null) throw new IllegalArgumentException("Book cannot be null.");
        if (member == null) throw new IllegalArgumentException("Member cannot be null.");
        if (loanDate == null || dueDate == null)
            throw new IllegalArgumentException("Loan and due dates cannot be null.");
        if (dueDate.isBefore(loanDate))
            throw new IllegalArgumentException("Due date must be after loan date.");
        if (loanDate.isAfter(LocalDate.now()))
            throw new IllegalArgumentException("Loan date cannot be in the future.");

        this.book = book;
        this.member = member;
        this.loanDate = loanDate;
        this.dueDate = dueDate;
        this.status = LoanStatus.ONGOING;
    }

   
    public Book getBook() { return book; }
    public Member getMember() { return member; }
    public LocalDate getLoanDate() { return loanDate; }
    public LocalDate getDueDate() { return dueDate; }
    public LoanStatus getStatus() { return status; }

    public boolean isLate() {
        return status.isActive() && LocalDate.now().isAfter(dueDate);
    }


    public void updateStatusIfLate() {
        if (isLate() && status.canTransitionTo(LoanStatus.LATE)) {
            status = LoanStatus.LATE;
        }
    }

    
    public void markAsReturned() {
        if (status.canTransitionTo(LoanStatus.RETURNED)) {
            status = LoanStatus.RETURNED;
        } else {
            throw new IllegalStateException("Cannot return a loan that is already returned.");
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Loan)) return false;
        Loan loan = (Loan) o;
        return Objects.equals(book, loan.book) &&
               Objects.equals(member, loan.member) &&
               Objects.equals(loanDate, loan.loanDate);
    }

    @Override
    public int hashCode() {
        return Objects.hash(book, member, loanDate);
    }

    @Override
    public String toString() {
        return String.format("Loan[%s to %s, status=%s, due=%s]",
                book.getTitle(), member.getFullName(), status, dueDate);
    }
}
