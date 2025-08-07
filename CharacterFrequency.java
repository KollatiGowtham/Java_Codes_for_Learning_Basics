import java.util.Scanner;
public class CharacterFrequency {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String inputString = scanner.nextLine();

        System.out.print("Enter the character to find its frequency: ");
        char targetChar = scanner.next().charAt(0);

        int frequency = 0;

        for (int i = 0; i < inputString.length(); i++) {
            if (inputString.charAt(i) == targetChar) {
                frequency++;

         frequency++;
            }
        }

        System.out.println("The frequency of '" + targetChar + "' in the string is: " + frequency);
}
}