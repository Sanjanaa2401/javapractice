import java.util.Scanner;
public class twodarrayprod{
    public static void main(String[] args){
        Scanner scn=new Scanner(System.in);
        int rows=scn.nextInt();
        int cols=scn.nextInt();
        int[][] arr=new int[rows][cols];
        for(int i=0;i<rows;i++){
            for(int j=0;j<cols;j++){
                arr[i][j]=scn.nextInt();

            }
        }
        int prod=1;
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr[0].length;j++){
                prod*=arr[i][j];
            }
        }
        System.out.print(prod);
    }
}