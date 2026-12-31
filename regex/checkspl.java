import java.util.regex.*;

public class specialchar {
    public static void main(String[] args) {
        String str = "hello@123";
        Pattern p = Pattern.compile("[^a-zA-Z0-9]");
        Matcher m = p.matcher(str);
        if (m.find()) {
            System.out.println("Contains special character");
        } else {
            System.out.println("Does not contain special character");
        }
    }
}