public class prime{
    public static void main(String[] args){
        int[] numbers={1,2,3,4,5};
        for(int num:numbers){
            int count=0;
            for(int i=1;i<=num;i++){
                if(num%i==0){
                    count++;
                }
            }
            if(count==2){
                System.out.println("The sum of prime numbers is:"+num);
            }
        }
    }
}