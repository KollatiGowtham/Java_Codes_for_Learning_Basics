import java.util.Scanner;
import pack.Compute;
public class Main2{
    public static void main(String[] args){
        int a,b,ch;
        Scanner sc=new Scanner(System.in); 
        System.out.println("Enter the values: ");
        System.out.println("A: ");
        a=sc.nextInt();
        System.out.println("B: ");
        b=sc.nextInt();
        System.out.println("Select an operation: ");
        System.out.println("1. Addition \n 2.Subtraction \n 3.Multiplication \n 4.Division");
        System.out.println("Enter your choice: ");
        ch=sc.nextInt();
        Compute cc=new Compute();
        switch (ch){
            case 1:
               cc.add(a,b);
               break;
            case 2:
               cc.sub(a,b);
               break;
            case 3:
               cc.mul(a,b);
               break;
            case 4:
               cc.div(a,b);
               break;
            default:
               System.out.println("No option is available");   
        }
        sc.close();
    }
}