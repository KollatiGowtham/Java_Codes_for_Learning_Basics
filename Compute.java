package pack;

class Compute {
    public void add(int a, int b) {
        System.out.println("The result of addition is: " + (a + b));
    }

    public void sub(int a, int b) {
        System.out.println("The result of subtraction is: " + (a - b));
    }

    public void mul(int a, int b) {
        System.out.println("The result of multiplication is: " + (a * b));
    }

    public void div(int a, int b) {
        if (b == 0) {
            System.out.println("Error: Division by zero is not allowed.");
        } else {
            System.out.println("The result of division is: " + (a / b));
        }
    }
}
