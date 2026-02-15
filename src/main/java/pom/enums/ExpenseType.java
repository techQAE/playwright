package pom.enums;

public enum ExpenseType {
    Fixed("Fixed"),
    Household("Household"),
    Dependent("Dependent"),
    Other("Other"),
    Donation("Donation"),
    School_Fee("School Fee / Tution Fee / Any Fees"),
    Transport_Expenses("Transport Expenses"),
    House_Rent("House Rent"),
    LifeStyle("Lifestyle");


    private final String uiText;

    ExpenseType(String uiText) {
        this.uiText = uiText;
    }
    public String uiText() {
        return uiText;
    }


}
