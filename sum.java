import java.io.*;
import java.util.*;
class sum{
    public static void main(String[] args){
      Scanner scan=new Scanner(System.in);
System.out.print("Enter the number: ");
int n=scan.nextInt();
int r=0;
while(n!=0){
int digit=n%10;
r=r*10+digit;
n/=10;
}
System.out.print("Revered number:"+r);
 }
}