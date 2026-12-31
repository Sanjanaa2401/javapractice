public class oddeven{
    public static void main(String[] args){
        int[] number={1,2,3,4,5,6};
        int odd=0;
        int even=0;
        for(int num:number){
            if(num%2==0){
                even+=1;
            }
            else{
                odd+=1;
            }
        }
        System.out.println("The number of odd numbers is:"+odd);
        System.out.println("The number of even numbers is:"+even);
    }
}