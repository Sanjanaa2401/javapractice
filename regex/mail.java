import java.util.regex.*;

public class email {
    public static void main(String[] args) {

        String str = "sanjana@gmail.com";
        Pattern p = Pattern.compile(
            "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$"
        );
        Matcher m = p.matcher(str);
        if (m.matches()) {
            System.out.println("Valid email address");
        } else {
            System.out.println("Invalid email address");
        }
    }
}