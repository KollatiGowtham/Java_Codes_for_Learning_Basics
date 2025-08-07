package pack;
public class computer{
    public void add(int a, int b){
        System.out.println("Addition of two values: "+ (a+b));
    }
    public void sub(int a, int b){
        System.out.println("Subtraction of two values: "+ (a-b));
    }
    public void mul(int a, int b){
        System.out.println("Multiplication of two values: "+ (a*b));
    }
    public void div(int a, int b){
        if (a==0){
            System.out.println("Error");}
            else{
                System.out.println("Division of two values: "+(a/b));
            }
        }
    }
