public class transpose{
    public static void main(String[] args){
        int[][] arr={{1,2},{3,4}};
        int A=arr.length;
        int transpose[][]=new int[A][A];
        for(int i=0;i<A;i++){
            for(int j=0;j<A;j++){
                transpose[i][j]=arr[j][i];
            }
        }
        System.out.println("Transpose of matrix:");
        for(int i=0;i<A;i++){
            for(int j=0;j<A;j++){
                System.out.print(transpose[i][j]+" ");
            }
            System.out.println();
        }
    }
}