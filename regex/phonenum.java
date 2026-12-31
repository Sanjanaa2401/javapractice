import java.util.regex.*;
public class phonenum{
    public static void main(String[] args){
        String str="0123456789";
        Pattern p=Pattern.compile("^[0-9]{10}$");
        Matcher m=p.matcher(str);
        if(m.matches()){
            System.out.println("Valid mobile number");
        }else{
            System.out.println("invalid mobile number");
        }
    }
}