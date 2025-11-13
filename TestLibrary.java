
import java.time.LocalDate;

public class TestLibrary {
    public static void main(String[] args) {
        Isbn isbn = new Isbn("978-1234567890");
        Email email = new Email("test@example.com");

        Book book = new Book(isbn, "Le Petit Prince", "Antoine de Saint-Exupéry", 1943);
        Member member = new Member(1, "Ali El Amrani", email, LocalDate.now());

        Library lib = new Library();
        lib.addBook(book);
        lib.registerMember(member);

        Loan loan = new Loan(book, member, LocalDate.now(), LocalDate.now().plusDays(14));
        lib.loanBook(book, member, loan);

        System.out.println(loan);
        loan.updateStatus();
        System.out.println("En retard ? " + loan.isLate());
        System.out.println("Emprunts actifs : " + lib.getCurrentLoans());
    }
}
