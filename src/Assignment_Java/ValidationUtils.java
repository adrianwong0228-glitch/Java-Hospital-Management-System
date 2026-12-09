package Assignment_Java;

/**
 * Common validation rules used by the Admin screens.
 * Keeping the rules here avoids using different validation rules in different
 * forms and makes the project easier to maintain.
 */
public final class ValidationUtils {

    private ValidationUtils() {
        // Utility class - do not create objects.
    }

    public static boolean isSafeText(String value) {
        return value != null
                && !value.trim().isEmpty()
                && !value.contains("|")
                && !value.contains("\n")
                && !value.contains("\r");
    }

    public static boolean isValidName(String value) {
        return value != null
                && value.matches("[A-Za-z][A-Za-z .'-]*");
    }

    public static boolean isValidProviderName(String value) {
        return value != null
                && value.matches("[A-Za-z][A-Za-z &'().-]*");
    }

    public static boolean isValidAssetName(String value) {
        return value != null
                && value.matches("[A-Za-z0-9][A-Za-z0-9 &()./#'-]*");
    }

    public static boolean isValidUsername(String value) {
        return value != null
                && value.matches("[A-Za-z0-9_]{4,20}");
    }

    public static boolean isValidPassword(String value) {
        return value != null
                && value.length() >= 8
                && value.matches(".*[A-Z].*")
                && value.matches(".*[a-z].*")
                && value.matches(".*[0-9].*")
                && isSafeText(value);
    }

    public static boolean isValidIC(String value) {
        return value != null && value.matches("[0-9]{12}");
    }

    public static boolean isValidPhone(String value) {
        return value != null && value.matches("[0-9]{10,11}");
    }

    public static boolean isValidId(String value, String prefix) {
        return value != null && value.matches(prefix + "[0-9]{3}");
    }

    public static boolean isValidUserId(String value) {
        // User IDs are shared across all roles so that the existing group
        // modules can use the same U001, U002, ... format.
        return value != null && value.matches("U[0-9]{3}");
    }

    public static boolean isValidRateId(String value) {
        return value != null && value.matches("RT[0-9]{2,3}");
    }

    public static boolean isValidInsuranceId(String value) {
        return value != null && value.matches("INS[0-9]{2,3}");
    }

    public static boolean isValidAssetId(String value) {
        return isValidId(value, "AS");
    }

    public static boolean isValidAssignmentId(String value) {
        return isValidId(value, "DA");
    }

    public static boolean isValidBillingId(String value) {
        return isValidId(value, "B");
    }

    public static boolean isValidPositiveNumber(String value) {
        try {
            double number = Double.parseDouble(value);
            return Double.isFinite(number) && number > 0;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    public static boolean isValidCoverage(String value) {
        try {
            double coverage = Double.parseDouble(value);
            return Double.isFinite(coverage) && coverage >= 0 && coverage <= 100;
        } catch (NumberFormatException e) {
            return false;
        }
    }
}
