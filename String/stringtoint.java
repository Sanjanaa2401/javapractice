public class stringtoint{
    public static void main(String[] args){
        String str="10,20,30,40";
        String[] s=str.split(",");
        int sum=0;
        for(int i=0;i<s.length;i++){
            sum+=Integer.parseInt(s[i]);

        }
        System.out.println(sum);
    }
}