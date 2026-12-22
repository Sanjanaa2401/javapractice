public class reverse{
    public static void main(String[] args){
        Scanner scn=new Scanner(System.in);
        String s1=sc.nextLine();
        for(int i=s1-length()-1;i>=0;i--){
            System.out.println(s1.charAt(i));
        }
    }
}
