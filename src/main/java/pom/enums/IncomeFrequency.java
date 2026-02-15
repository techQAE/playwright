package pom.enums;

public enum IncomeFrequency {
    MONTHLY("Monthly"),
    QUARTERLY("Quarterly"),
    Yearly("Yearly"),
    Half_yearly("Half-yearly"),
    One_Time("OneTime");

    private final String uiText;

    IncomeFrequency(String uiText) {
        this.uiText = uiText;
    }

    public String getUiText() {
        return uiText;
    }
}
