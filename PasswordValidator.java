import java.util.regex.*;

public class PasswordValidator {

    // Check password strength
    public static String checkStrength(String password) {
        int score = 0;

        if(password.length() >= 8) score++;                       // Length check
        if(password.matches(".*[a-z].*")) score++;               // Lowercase
        if(password.matches(".*[A-Z].*")) score++;               // Uppercase
        if(password.matches(".*\\d.*")) score++;                 // Digit
        if(password.matches(".*[!@#$%^&*()].*")) score++;        // Special character

        if(DictionaryCheck.isCommonPassword(password)) score = 0; // Penalty if common password

        if(score <= 2) return "Weak";
        else if(score <= 4) return "Medium";
        else return "Strong";
    }
}
