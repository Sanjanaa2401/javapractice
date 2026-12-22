public class substring{
    public static void main(String[] args){
        String str="Java program is easy programming language to programme";
        String sub="programm";
            if(str.contains(sub)){
                System.out.println("Substring found");
            }
            else{
                System.out.println("Not found");
            }
    }
}