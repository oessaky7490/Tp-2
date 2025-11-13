// ===== LoanStatus.java =====
public enum LoanStatus {
    ONGOING,
    RETURNED,
    LATE;

    public boolean isActive() {
        return this == ONGOING || this == LATE;
    }

    public boolean canTransitionTo(LoanStatus next) {
        if (this == ONGOING && (next == RETURNED || next == LATE)) return true;
        if (this == LATE && next == RETURNED) return true;
        return false;
    }
}
