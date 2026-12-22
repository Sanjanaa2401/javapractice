public class equal{
    public static void main(String[] args){
        int[][] arr1={{1,2},{3,4}};
        int[][] arr2={{1,2},{3,4}};
        boolean equal=true;
        for(int i=0;i<arr1.length;i++){
            for(int j=0;j<arr2.length;j++){
                if(arr1[i][j]!=arr2[i][j]){
                    equal=false;
                    break;
                }
            }
        }
        if(equal){
                System.out.println("The two matrix are equal");
  }
            else{
                System.out.println("The two matrix are not equal");
            }
    }
}