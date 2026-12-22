public class matrixmult{
    public static void main(String[] args){
        int[][] A={{1,2},{3,4}};
        int[][] B={{5,6,7},{8,9,10}};
        int n=A.length;
        int m=B[0].length;
        int[][] result=new int[n][m];
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                for(int k=0;k<n;k++){
                    result[i][j]+=A[i][k]*B[k][j];
                }
            }
        }
        System.out.println("Multiplication of two matrix:");
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                System.out.print(result[i][j]+" ");
            }
            System.out.println();
        }
    }
}