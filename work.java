import java.util.Scanner;

class work {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        String str;
        System.out.println("Enter the string: ");
        str = s.nextLine();
        String sm = new StringBuilder(str).reverse().toString();
        System.out.println(sm);
    }
}