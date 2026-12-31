public class proddigi{
    public static void main(String[] args){
        int num=123;
        int prod=1;
        while(num!=0){
            prod*=num%10;
            num=num/10;
            }
            System.out.println("The product of digit:"+prod);
    }
}