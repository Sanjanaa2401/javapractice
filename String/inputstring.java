import java.util.Scanner;
public class inputstring{
    public static void main(String[] args){
        Scanner scn=new Scanner(System.in);
        int size=scn.nextInt();
        String[] arr=new String[size];
        for(int i=0;i<size;i++){
            arr[i]=scn.next();
        }
        int sum=0;
        for(int i=0;i<arr.length;i++){
            sum+=Integer.parseInt(arr[i]);
        }
        System.out.println(sum);
    }
}