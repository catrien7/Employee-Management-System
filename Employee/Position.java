package Employee;

public enum Position {
    Senior, Junior, Manager, HR;

    @Override
    public String toString() {
        if (this == Senior) {
            return "Senior";
        }
        if (this == Junior) {
            return "Junior";
        }
        if (this == Manager) {
            return "Manager";
        }
        if (this == HR) {
            return "HR";
        } else {
            return "Senior";
        }

    }

}
