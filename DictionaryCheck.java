import java.io.*;
import java.util.*;

public class DictionaryCheck {

    private static Set<String> commonPasswords = new HashSet<>();

    static {
        try {
            BufferedReader reader = new BufferedReader(new FileReader("resources/common_passwords.txt"));
            String line;
            while ((line = reader.readLine()) != null) {
                commonPasswords.add(line.trim());
            }
            reader.close();
        } catch (IOException e) {
            System.out.println("Error reading common passwords file.");
        }
    }

    public static boolean isCommonPassword(String password) {
        return commonPasswords.contains(password);
    }
}
