import java.util.Scanner;
public class FindValue {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of the array: ");
        int size = sc.nextInt();
        int[] arr = new int[size];
        Scanner sc1 = new Scanner(System.in);
        System.out.print("Enter the value to find: ");
        int search=sc1.nextInt();
        System.out.println("Enter the elements of the array:");
        for(int i = 0; i < size; i++) {
            arr[i] = sc.nextInt();
        }
        for(int i = 0; i < size; i++) {
            if(arr[i] == search) {
                System.out.println("Value found at index: " + i);
                return;
            }
        }
        System.out.println("Value not found in the array.");
    }
}