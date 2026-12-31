public class subfun{
    public static void main(String[] args){
        int[] arr={1,2,3,4,5};
        change(arr);
        print(arr);
        System.out.println(change(arr));
    }
    private static void print(int[] arr){
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
    }
    static void change(int[] arr){
        arr[4]=10;
    }
  }

