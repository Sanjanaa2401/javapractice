public class sparsematrix{
    public static void main(String[] args){
        int[][] arr={{0,3,0},{1,0,4},{0,0,0}};
        int count=0;
        int total=arr.length*arr[0].length;
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr[0].length;j++){
                if(arr[i][j]==0){
                    count++;
                }
            }
        }
        if(count>(total/2)){
            System.out.println("Sparese Matrix");
        }
        else{
            System.out.println("Not a Sparse Matrix");
        }
    }
}