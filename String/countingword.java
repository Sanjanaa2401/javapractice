public class countingword{
    public static void main(String[] args){
        String str="The quick brown fox jumps over the lazy dog";
        int count=0;
        boolean word=false;
        for(int i=0;i<str.length();i++){
            char ch=str.charAt(i);
            if(ch==' ' || ch=='\t' || ch=='\n'){
                word=false;
            }
            else if(!word){
                count+=1;
                word=true;
            }

        }
        System.out.println(count);
    }
}