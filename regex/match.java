import java.util.regex.*;
public class match{
    public static void main(String[] args){
        String t="9876543210";
        boolean b=t.matches("^[6-9]\\d{9}$");
        System.out.println(b);
    }
}