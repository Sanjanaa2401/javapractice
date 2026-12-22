public class checking{
    public static void main(String[] args){
        String str="Hello";
        char ch='e';
        for(int i=0;i<str.length();i++){
            if(str.charAt(i)==ch){
                System.out.println("Found");
                return;
            }
        }
        System.out.print("Not found");
        }
    }