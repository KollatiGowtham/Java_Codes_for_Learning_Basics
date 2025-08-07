import java.util.*;
public class exception_multiple_cash {
    public static void main(String[] args){
        int array[]=new int[3];
        int result,n,d;
        Scanner s=new Scanner(System.in);
        System.out.println("\n \t Division....!");
        System.out.println("Enter the no. of dividends: ");
        n=s.nextInt();
        System.out.println("Enter the dividends: ");
        for(int i=0;i<n;i++){
            array[i]=s.nextInt();}
            System.out.println("Enter the divisor: ");
            d=s.nextInt();
            try{
                for(int i=0;i<n;i++){
                    result=array[i]/d;
                    System.out.println("The result of dividing: "+array[i]+" is "+result);
                }
            }
            catch(ArithmeticException e){
                System.out.println("Can't divide by Zero"+e);
        }
        catch(Exception e){
            System.out.println("Exception caught");

        }
    }
    }