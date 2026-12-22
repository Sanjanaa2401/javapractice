public class countalphanum{
    public static void main(String[] args){
        String str="Hello @123";
        int alpha=0;
        int number=0;
        int spl=0;
        for(int i=0;i<str.length();i++){
            char ch=str.charAt(i);
            if((ch>='A' && ch<='Z') || (ch>='a' && ch<='z')){
                alpha++;
            }
            else if(ch>='0' && ch<='9'){
                number++;
            }else if(ch!=' '){
                spl++;
            }
        }
        System.out.println("Alphabets:"+alpha);
        System.out.println("Numbers:"+number);
        System.out.println("Specials:"+spl);
    }
}