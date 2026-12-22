public class diagonalsum{
    public static void main(String[] args){
        int[][] arr={{1,2,3},{4,5,6},{7,8,9}};
        int sum=0;
        int A=arr.length;
        for(int i=0;i<A;i++){
            sum+=arr[i][i];
        }
        System.out.println(sum);
    }
}