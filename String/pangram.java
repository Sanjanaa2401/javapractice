public class pangram{
    public static void main(String[] args){
        String str="The quick brown fox jumps over the lazy dog";
        str=str.toLowerCase();
        boolean[] visited=new boolean[26];
        int count=0;

        for(int i=0;i<str.length();i++){
            char ch=str.charAt(i);

            if(ch>='a' && ch<='z'){
                if(visited[ch-'a']==false){
                    visited[ch-'a']=true;
                    count++;
                }
            }
        }

        if(count==26){
            System.out.println("Pangram");
        }
        else{
            System.out.println("Not Pangram");
        }
    }
}