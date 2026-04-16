package Despues;

import java.util.Objects;

public final class Email {
    private final String value;

    public Email(String value) {
        if (value == null || value.isBlank() || !value.contains("@")) {
            throw new IllegalArgumentException("Invalid email: " + value);
        }
        this.value = value.trim();
    }

    public String value() {
        return value;
    }

    public String domain() {
        int at = value.lastIndexOf('@');
        return value.substring(at + 1);
    }

    public boolean isCorporate() {
        return "empresa.com".equalsIgnoreCase(domain());
    }

    @Override
    public String toString() {
        return value;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Email other)) return false;
        return value.equalsIgnoreCase(other.value);
    }

    @Override
    public int hashCode() {
        return Objects.hash(value.toLowerCase());
    }
}
