public class twodsearch{
    public static void main(String[] args){
        int[][] arr={{10,20,30},{40,50,60},{70,80,90}};
        int target=50;
        boolean found=false;
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr[0].length;j++){
                found=true;
                break;
            }
                
        }
        if(found){
            System.out.println("found");
        }
        else{
            System.out.println("not found");
        }
    }
}