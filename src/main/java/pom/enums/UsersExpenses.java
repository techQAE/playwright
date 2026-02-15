package pom.enums;

public enum UsersExpenses {
    Household("Household"),
    Dependent("Dependent"),
    Other("Other"),
    Donation("Donation"),
    School_Fee("School Fee / Tution Fee / Any Fees"),
    Transport_Expenses("Transport Expenses"),
    House_Rent("House Rent"),
    LifeStyle("Lifestyle");

    private final String uiText;

    UsersExpenses(String uiText) {
        this.uiText = uiText;
    }

    public String getUiText() {
        return uiText;
    }
}
