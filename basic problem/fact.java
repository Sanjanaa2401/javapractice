public class fact{
    public static void main(String[] args){
        int num=145;
        int sum=0;
        while(num!=0){
            int digit=num%10;
            int fact=1;
            for(int i=1;i<=digit;i++){
                fact=fact*i;
            }
            sum+=fact;
            num=num/10;
        }
        System.out.println("Fact is:"+sum);
    }
}