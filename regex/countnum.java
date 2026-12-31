import java.util.regex.*;
public class countnum{
    public static void main(String[] args){
        String str="hello123";
        Pattern p=Pattern.compile("[0-9]");
        Matcher m=p.matcher(str);
        int count=0;
        while(m.find()){
            count++;
        }
        System.out.println(count);
    }   
}