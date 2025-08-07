import java.util.Scanner;
class InvalidAgeException extends Exception{
    InvalidAgeException(String s){
        super(s);
    }
}
class User_defined{
    static void validate(int age) throws InvalidAgeException{
        if(age<18){
            throw new InvalidAgeException("Not eligible to vote!!...");
        }
        else{
            System.out.println("Eligible to vote.....");
        }
        }
        public static void main(String[] args){
            int a;
            Scanner s=new Scanner(System.in);
            System.out.println("Enter your Age: ");
            a=s.nextInt();
            try{
                validate(a);
            }
            catch(Exception m){
                System.out.println("Exception Occured: "+m);
            }
        }
    }

