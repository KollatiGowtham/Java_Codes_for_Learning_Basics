import java.util.Scanner;
class student{
    String name;
    int age;
    String rollno;
    String department;
    double cgpa;
    void displaydetails(){
        System.out.println("Name: "+name);
        System.out.println("Age: "+age);
        System.out.println("Roll No.: "+rollno);
        System.out.println("Department: "+department);
        System.out.println("CGPA: "+cgpa);
    }
}
public class Main{
    public static void main(String[] args){
        Scanner scanner=new Scanner(System.in);
        System.out.println("Enter Student Name: ");
        System.out.println("Enter Student CGPA:" );
        System.out.println("\n Student's Details");
        scanner.close();
    }
}