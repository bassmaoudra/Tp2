public enum LoanStatus {
    ONGOING,
    RETURNED,
    LATE;

    
    public boolean isActive() {
        return this == ONGOING || this == LATE;
    }

    public boolean canTransitionTo(LoanStatus next) {
        if (next == null) return false;

        switch (this) {
            case ONGOING:
                return next == LATE || next == RETURNED;
            case LATE:
                return next == RETURNED;
            case RETURNED:
                return false;
            default:
                return false;
        }
    }
}

