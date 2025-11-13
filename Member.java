import java.time.LocalDate;
import java.util.Objects;
import java.util.UUID;

public class Member {
    private final UUID id;
    private final String fullName;
    private final Email email;
    private final LocalDate registrationDate;

    public Member(UUID id, String fullName, Email email, LocalDate registrationDate) {
        if (id == null) throw new IllegalArgumentException("Member ID cannot be null.");
        if (fullName == null || fullName.isBlank()) throw new IllegalArgumentException("Full name cannot be blank.");
        if (email == null) throw new IllegalArgumentException("Email cannot be null.");
        if (registrationDate == null) throw new IllegalArgumentException("Registration date cannot be null.");
        if (registrationDate.isAfter(LocalDate.now()))
            throw new IllegalArgumentException("Registration date cannot be in the future.");

        this.id = id;
        this.fullName = fullName;
        this.email = email;
        this.registrationDate = registrationDate;
    }

    public UUID getId() { return id; }
    public String getFullName() { return fullName; }
    public Email getEmail() { return email; }
    public LocalDate getRegistrationDate() { return registrationDate; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Member)) return false;
        Member member = (Member) o;
        return id.equals(member.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return String.format("Member{id=%s, name='%s', email=%s, registered=%s}",
                id, fullName, email, registrationDate);
    }
}
