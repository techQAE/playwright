package pom.enums;

public enum MaritalStatus {
    MARRIED("Married"),
    UNMARRIED("Unmarried");

    private final String uiText;

    MaritalStatus(String uiText) {
        this.uiText = uiText;
    }

    public String getUiText() {
        return uiText;
    }
}
