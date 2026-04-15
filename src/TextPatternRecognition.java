import java.util.regex.*;
public class TextPatternRecognition {
    public static void main(String[] args) {
// Sample text (can be log, email, etc.)
        String text = "ERROR at 2026-04-10 from IP 192.168.1.1 email test@gmail.com";
// Patterns
        String errorPattern = "ERROR.*";
        String datePattern = "\\d{4}-\\d{2}-\\d{2}";
        String ipPattern = "(\\d{1,3}\\.){3}\\d{1,3}";
        String emailPattern = "[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zAZ]{2,}";

// Check ERROR
        if (Pattern.compile(errorPattern).matcher(text).find()) {
            System.out.println("Error pattern detected");
        }
// Check Date
        Matcher dateMatcher = Pattern.compile(datePattern).matcher(text);
        if (dateMatcher.find()) {
            System.out.println("Date found: " + dateMatcher.group());
        }
// Check IP Address
        Matcher ipMatcher = Pattern.compile(ipPattern).matcher(text);
        if (ipMatcher.find()) {
            System.out.println("IP found: " + ipMatcher.group());
        }
// Check Email
        Matcher emailMatcher = Pattern.compile(emailPattern).matcher(text);
        if (emailMatcher.find()) {
            System.out.println("Email found: " + emailMatcher.group());
        }
    }
}
