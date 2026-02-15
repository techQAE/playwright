package pom.enums;

public enum IncomeSource {
    SALARY("Salary"),
    SpouseIncome("Spouse Income"),
    RentalIncome("Rental Income"),
    Bonus("Bonus"),
    OTHER("Other");

    private final String uiText;

    IncomeSource(String uiText) {
        this.uiText = uiText;
    }

    public String getUiText() {
        return uiText;
    }
}
