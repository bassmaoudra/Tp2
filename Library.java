import java.time.LocalDate;
import java.util.*;

public class Library {
    private final String name;
    private final Map<Isbn, Book> books = new HashMap<>();
    private final Map<UUID, Member> members = new HashMap<>();
    private final List<Loan> loans = new ArrayList<>();

    public Library(String name) {
        if (name == null || name.isBlank())
            throw new IllegalArgumentException("Library name cannot be blank.");
        this.name = name;
    }

    public String getName() {
        return name;
    }

    // --- Gestion des livres ---
    public void addBook(Book book) {
        Objects.requireNonNull(book, "Book cannot be null.");
        if (books.containsKey(book.getIsbn())) {
            throw new IllegalArgumentException("Book already exists in the library: " + book.getIsbn());
        }
        books.put(book.getIsbn(), book);
    }

    public Optional<Book> findBookByIsbn(Isbn isbn) {
        return Optional.ofNullable(books.get(isbn));
    }

    // --- Gestion des membres ---
    public void registerMember(Member member) {
        Objects.requireNonNull(member, "Member cannot be null.");
        if (members.containsKey(member.getId())) {
            throw new IllegalArgumentException("Member already registered: " + member.getId());
        }
        members.put(member.getId(), member);
    }

    public Optional<Member> findMemberById(UUID memberId) {
        return Optional.ofNullable(members.get(memberId));
    }

    // --- Gestion des emprunts ---
    public Loan loanBook(Isbn isbn, UUID memberId, int daysDuration) {
        Book book = books.get(isbn);
        Member member = members.get(memberId);

        if (book == null) throw new IllegalArgumentException("Book not found: " + isbn);
        if (member == null) throw new IllegalArgumentException("Member not found: " + memberId);

        // Vérifie que le livre n’est pas déjà emprunté
        boolean alreadyLoaned = loans.stream()
                .anyMatch(loan -> loan.getBook().equals(book) && loan.getStatus().isActive());
        if (alreadyLoaned)
            throw new IllegalStateException("Book is already loaned: " + book.getTitle());

        LocalDate loanDate = LocalDate.now();
        LocalDate dueDate = loanDate.plusDays(daysDuration);

        Loan loan = new Loan(book, member, loanDate, dueDate);
        loans.add(loan);
        return loan;
    }

    public List<Loan> getCurrentLoans() {
        // vue non modifiable des emprunts actifs
        return Collections.unmodifiableList(
                loans.stream().filter(l -> l.getStatus().isActive()).toList()
        );
    }

    public List<Book> getAllBooks() {
        return Collections.unmodifiableList(new ArrayList<>(books.values()));
    }

    public List<Member> getAllMembers() {
        return Collections.unmodifiableList(new ArrayList<>(members.values()));
    }

    public List<Loan> getAllLoans() {
        return Collections.unmodifiableList(new ArrayList<>(loans));
    }

    public void updateLateLoans() {
        loans.forEach(Loan::updateStatusIfLate);
    }

    @Override
    public String toString() {
        return String.format("Library{name='%s', books=%d, members=%d, loans=%d}",
                name, books.size(), members.size(), loans.size());
    }
}

