public class inverse{
    public static void main(String[] args){
        int[][] arr={{1,2},{3,4}};
        int det=(arr[0][0]*arr[1][1])-(arr[0][1]*arr[1][0]);
        if(det==0){
            System.out.println("Inverse is not possible");
         }
         else{
            double[][] inv=new double[2][2];
            inv[0][0]=(double) arr[1][1]/det;
            inv[0][1]=(double) -arr[0][1]/det;
            inv[1][0]=(double) -arr[1][0]/det;
            inv[1][1]=(double) arr[0][0]/det;
            System.out.println("Inverse of the matrix is:");
            for(int i=0;i<2;i++){
                for(int j=0;j<2;j++){
                    System.out.print(inv[i][j]+" ");
                }
                System.out.println();
            }
         }
    }
}