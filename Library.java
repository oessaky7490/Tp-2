
import java.util.*;
import java.util.stream.Collectors;

public class Library {
    private final List<Book> books = new ArrayList<>();
    private final List<Member> members = new ArrayList<>();
    private final List<Loan> loans = new ArrayList<>();

    public void addBook(Book book) {
        if (book == null || books.contains(book))
            throw new IllegalArgumentException("Livre invalide ou déjà existant");
        books.add(book);
    }

    public void registerMember(Member member) {
        if (member == null || members.contains(member))
            throw new IllegalArgumentException("Membre invalide ou déjà inscrit");
        members.add(member);
    }

    public void loanBook(Book book, Member member, Loan loan) {
        if (!books.contains(book) || !members.contains(member))
            throw new IllegalArgumentException("Livre ou membre inexistant");
        loans.add(loan);
    }

    public List<Loan> getCurrentLoans() {
        return Collections.unmodifiableList(
            loans.stream()
                .filter(l -> l.getStatus().isActive())
                .collect(Collectors.toList())
        );
    }

    public List<Book> getBooks() {
        return Collections.unmodifiableList(books);
    }

    public List<Member> getMembers() {
        return Collections.unmodifiableList(members);
    }
}
