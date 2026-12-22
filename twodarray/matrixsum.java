public class matrixsum{
    public static void main(String[] args){
        int[][] A={{1,2},{3,4}};
        int[][] B={{5,6},{7,8}};
        int n=A.length;
        int m=B.length;
        int[][] sum=new int[n][m];
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                sum[i][j]=A[i][j]+B[i][j];
            }
        }
        System.out.println("Sum of two matrix:");
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                System.out.print(sum[i][j]+" ");
            }
            System.out.println();
        }

    }
}