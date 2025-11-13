
import java.time.LocalDate;

public class Loan {
    private final Book book;
    private final Member member;
    private final LocalDate loanDate;
    private final LocalDate dueDate;
    private LoanStatus status;

    public Loan(Book book, Member member, LocalDate loanDate, LocalDate dueDate) {
        if (book == null || member == null || loanDate == null || dueDate == null)
            throw new IllegalArgumentException("Champs invalides");
        if (dueDate.isBefore(loanDate))
            throw new IllegalArgumentException("Date d’échéance avant la date d’emprunt !");
        this.book = book;
        this.member = member;
        this.loanDate = loanDate;
        this.dueDate = dueDate;
        this.status = LoanStatus.ONGOING;
    }

    public Book getBook() { return book; }
    public Member getMember() { return member; }
    public LoanStatus getStatus() { return status; }

    public boolean isLate() {
        return LocalDate.now().isAfter(dueDate) && status == LoanStatus.ONGOING;
    }

    public void updateStatus() {
        if (isLate()) status = LoanStatus.LATE;
    }

    public void changeStatus(LoanStatus next) {
        if (!status.canTransitionTo(next))
            throw new IllegalStateException("Transition non autorisée !");
        status = next;
    }

    @Override
    public String toString() {
        return "Emprunt de " + book.getTitle() + " par " + member.getFullName() + " (" + status + ")";
    }
}
