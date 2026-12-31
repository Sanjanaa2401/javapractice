class Student{
    String name;
    int rollno;
    String department;
    int age;
    Student(){
        name="Sanju";
        rollno=45;
        department="CSBS";
        age=18;
    }
    void display(){
        System.out.println("Name: "+name);
        System.out.println("RollNo: "+rollno);
        System.out.println("Department:"+department);
        System.out.println("Age: "+age);
    }
}
public class constructor{
    public static void main(String[] args){
        Student std1=new Student();
        std1.display();
    }
}