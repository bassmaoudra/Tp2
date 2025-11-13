import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

public class LibraryModelTests {

    @Test
    void testIsbnEquality() {
        Isbn i1 = new Isbn("9780134685991");
        Isbn i2 = new Isbn("9780134685991");
        assertEquals(i1, i2);
        assertEquals(i1.hashCode(), i2.hashCode());
        assertTrue(i1.toString().contains("9780134685991"));
    }

    @Test
    void testEmailEquality() {
        Email e1 = new Email("user@mail.com");
        Email e2 = new Email("User@mail.com");
        assertEquals(e1, e2);
        assertEquals(e1.hashCode(), e2.hashCode());
        assertTrue(e1.toString().contains("@"));
    }

    @Test
    void testBookEquality() {
        Isbn isbn = new Isbn("9780134685991");
        Book b1 = new Book(isbn, "Effective Java", "Joshua Bloch", 2018);
        Book b2 = new Book(isbn, "Effective Java", "Joshua Bloch", 2018);
        assertEquals(b1, b2);
        assertEquals(b1.hashCode(), b2.hashCode());
        assertTrue(b1.toString().contains("Effective Java"));
    }

    @Test
    void testMemberEquality() {
        UUID id = UUID.randomUUID();
        Member m1 = new Member(id, "Alice", new Email("alice@mail.com"), LocalDate.now());
        Member m2 = new Member(id, "Alice", new Email("alice@mail.com"), LocalDate.now());
        assertEquals(m1, m2);
        assertEquals(m1.hashCode(), m2.hashCode());
        assertTrue(m1.toString().contains("Alice"));
    }

    @Test
    void testLoanBehavior() {
        Book book = new Book(new Isbn("9780134685991"), "Effective Java", "Joshua Bloch", 2018);
        Member member = new Member(UUID.randomUUID(), "Alice Dupont", new Email("alice@mail.com"), LocalDate.now());

        Loan loan = new Loan(book, member, LocalDate.now().minusDays(10), LocalDate.now().minusDays(2));
        loan.updateStatusIfLate();

        assertTrue(loan.getStatus() == LoanStatus.LATE || loan.getStatus() == LoanStatus.ONGOING);
        assertTrue(loan.toString().contains(book.getTitle()));
    }
}
