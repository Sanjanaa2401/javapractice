class Student{
    String name;
    int rollno;
    String department;
    int[] marks;
    double average(){
        int sum=0;
        for(int i=0;i<marks.length;i++){
            sum+=marks[i];
        }
        double average=(double) sum/marks.length;
        return average;
    }
    void display() {
        System.out.println("Name: " + name);
        System.out.println("Roll No: " + rollno);
        System.out.println("Department: " + department);
        System.out.println("Marks: ");
        for(int i = 0; i < marks.length; i++) {
            System.out.print(marks[i] + " ");
        }
        System.out.println("\nAverage: " + average());
    }
}
public class demo{
    public static void main(String[] args){
        //classname objname=new classname();

        Student std1=new Student();
        std1.name="Sanjanaa";
        std1.rollno=45;
        std1.department="CSBS";
        std1.marks=new int[] {90,80,75,99};
        std1.display();
        std1.average();

        Student std2=new Student();
        std2.name="Sanjanaa";
        std2.rollno=45;
        std2.department="CSBS";
        std2.marks=new int[] {90,10,40,20};
        std2.display();
        std2.average();


    }
}