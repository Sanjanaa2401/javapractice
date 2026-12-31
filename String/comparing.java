public class comparing{
    public static void main(String[] args){
        String s="Java";
        String s1="Java";
        System.out.println(s==s1);
        String str=new String("Java");
        System.out.println(s==str);
        System.out.println(s.equals(str));
        System.out.println(s.equalsIgnoreCase(str));
    }
}