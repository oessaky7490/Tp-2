public final class Isbn {
    private final String value;

    public Isbn(String value) {
        if (value == null || !value.matches("\\d{3}-\\d{10}"))
            throw new IllegalArgumentException("ISBN invalide (ex: 978-1234567890)");
        this.value = value;
    }

    public String value() { return value; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Isbn)) return false;
        return value.equals(((Isbn) o).value);
    }

    @Override
    public int hashCode() { return value.hashCode(); }

    @Override
    public String toString() { return value; }
}
