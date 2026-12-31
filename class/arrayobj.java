class Student{
    String name;
    int rollno;
    int age;
    Student(String name,int rollno,int age){
        this.name=name;
        this.rollno=rollno;
        this.age=age;

    }
    void display(){
        System.out.println(name+ " " +rollno+ " "+age);
    }
}
public class arrayobj{
    public static void main(String[] args){
        Student std1=new Student();
        Scanner scn=new Scanner(System.in);
        for(int i=0;i<3;i++){
            Std1[i]=new Student();
            String name=scn.next();
        }
    }
}