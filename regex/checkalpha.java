import java.util.regex.*;
public class checkalpha{
    public static void main(String[] args){
        String str="Hello";
        Pattern p=Pattern.compile("^[a-zA-Z]+$");
        Matcher m=p.matcher(str);
        if(m.matches()){
            System.out.println("Full alphabet str");
        }else{
            System.out.println("no alpha str");
        }
    }
}