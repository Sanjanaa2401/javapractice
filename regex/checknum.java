import java.util.regex.*;
public class checknum{
    public static void main(String[] args){
        String str="hello123";
        Pattern p=Pattern.compile("^[0-9]+$");
        Matcher m=p.matcher(str);
        if(m.matches()){
            System.out.println("Contains only numbers");
        }
        else{
            System.out.println("It is combinational string");
        }
    }   
}