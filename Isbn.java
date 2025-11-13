import java.util.Objects;
import java.util.regex.Pattern;

/**
 * Objet-valeur immuable représentant un ISBN.
 */
public final class Isbn {

    private static final Pattern ISBN_PATTERN = Pattern.compile("^(97(8|9))?\\d{9}(\\d|X)$");
    private final String value;

    public Isbn(String value) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("L'ISBN ne peut pas être nul ou vide.");
        }
        if (!ISBN_PATTERN.matcher(value.replaceAll("-", "")).matches()) {
            throw new IllegalArgumentException("Format ISBN invalide : " + value);
        }
        this.value = value.replaceAll("-", ""); // Normalisation
    }

    public String value() {
        return value;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Isbn isbn)) return false;
        return value.equals(isbn.value);
    }

    @Override
    public int hashCode() {
        return Objects.hash(value);
    }

    @Override
    public String toString() {
        return value;
    }
}
