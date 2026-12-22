public class prodrow{
    public static void main(String[] args){
        int[][] arr={{10,20,30},{40,50,60},{70,80,90}};
        for(int i=0;i<arr.length;i++){
            int prod=1;
            for(int j=0;j<arr[0].length;j++){
                prod*=arr[i][j];
            }
            System.out.println("Product of row"+(i+1)+": "+prod);
        }
    }
}