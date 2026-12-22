public class repeating{
    public static void main(String[] args){
        int[] arr={1,2,2,3,4,5,6,6};
        for(int i=0;i<arr.length;i++){
            int count=0;
            for(int j=0;j<arr.length;j++){
                if(arr[i]==arr[j]){
                    count++;
                }
            }
            boolean duplicate=false;
            for(int k=0;k<i;k++){
                if(arr[i]==arr[k]){
                    duplicate=true;
                    break;
                }
            }
            if(count>1 && duplicate){
                System.out.println("Repeating element:"+arr[i]);
            }
        }
    }
}