public class printing{
    public static void main(String[] args){
        String str=new String("Java");
        System.out.println(str.toUpperCase());
        System.out.println(str);
        System.out.println(str.toLowerCase());
        String str1=" Hello world ";
        System.out.println(str1.trim());
        System.out.println(str1.replace("o",'x'));
        System.out.println(str1.replaceAll("o","y"));
        System.out.println(str1.replaceFirst("o","y"));
        String str2=str1.split(" ");
        System.out.println(Arrays.toString(str2));
        String bool=String.valueOf(10.4);
        System.out.println(bool);
        float f=Float.parseFloat(bool);
        System.out.println(f+10.5);