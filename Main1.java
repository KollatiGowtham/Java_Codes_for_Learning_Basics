import java.util.Scanner; 
import pack.Compute;

public class Main1 {
    public static void main(String[] args) {
        int a, b, ch;
        Scanner s1 = new Scanner(System.in);

        System.out.println("Enter two numbers:");
        System.out.print("A: ");
        a = s1.nextInt();
        System.out.print("B: ");
        b = s1.nextInt();

        System.out.println("Select an operation:");
        System.out.println("1. Addition\n2. Subtraction");
        System.out.println("3. Multiplication\n4. Division");
        System.out.print("Enter your choice: ");
        ch = s1.nextInt();

        Compute c = new Compute();

        switch (ch) {
            case 1:
                c.add(a, b);
                break;
            case 2:
                c.sub(a, b);
                break;
            case 3:
                c.mul(a, b);
                break;
            case 4:
                c.div(a, b);
                break;
            default:
                System.out.println("Invalid choice. Please select a valid option.");
        }

        s1.close(); 
    }
}
