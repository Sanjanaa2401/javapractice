import java.util.Scanner;
public class ischar{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a char:");
        char ch=sc.next().charAt(0);
        String result=(ch >= 'A' && ch <= 'Z') || (ch >= 'a' && ch <= 'z')? "Alphabet" : "Not Alphabet";
        System.out.println("The char is "+result);
    }
}